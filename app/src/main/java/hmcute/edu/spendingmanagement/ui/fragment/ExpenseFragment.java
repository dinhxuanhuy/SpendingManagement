package hmcute.edu.spendingmanagement.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import hmcute.edu.spendingmanagement.R;
import hmcute.edu.spendingmanagement.ui.adapter.TransactionAdapter;
import hmcute.edu.spendingmanagement.ui.viewmodel.TransactionViewModel;

public class ExpenseFragment extends Fragment {

    private TransactionViewModel viewModel;
    private TransactionAdapter adapter;
    private TextView tvExpenseAmount, tvBalanceAmount, tvIncomeAmount;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_expense, container, false);

        tvExpenseAmount = view.findViewById(R.id.tvExpenseAmount);
        tvBalanceAmount = view.findViewById(R.id.tvBalanceAmount);
        tvIncomeAmount = view.findViewById(R.id.tvIncomeAmount);

        RecyclerView rvExpenses = view.findViewById(R.id.rvExpenses);
        rvExpenses.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new TransactionAdapter();
        rvExpenses.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(TransactionViewModel.class);

        // Lấy danh sách giao dịch
        viewModel.getAllTransactions().observe(getViewLifecycleOwner(), transactions -> {
            adapter.setTransactions(transactions);
        });

        // Theo dõi Tổng thu/chi và đối chiếu
        viewModel.getTotalIncome().observe(getViewLifecycleOwner(), income -> {
            double totalIn = income != null ? income : 0.0;
            tvIncomeAmount.setText("₹" + totalIn);
            updateBalance();
        });

        viewModel.getTotalExpense().observe(getViewLifecycleOwner(), expense -> {
            double totalEx = expense != null ? expense : 0.0;
            tvExpenseAmount.setText("-₹" + totalEx);
            updateBalance();
        });

        // Chuyển tới màn hình Thêm giao dịch (Add New)
        Button fabAdd = view.findViewById(R.id.fabAdd);
        fabAdd.setOnClickListener(v -> {
            requireActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new AddNewFragment())
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }

    private void updateBalance() {
        if(viewModel.getTotalIncome().getValue() != null || viewModel.getTotalExpense().getValue() != null) {
            double income = viewModel.getTotalIncome().getValue() != null ? viewModel.getTotalIncome().getValue() : 0;
            double expense = viewModel.getTotalExpense().getValue() != null ? viewModel.getTotalExpense().getValue() : 0;
            double balance = income - expense;
            tvBalanceAmount.setText("₹" + balance);
        }
    }
}
