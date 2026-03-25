package hmcute.edu.spendingmanagement.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputEditText;

import hmcute.edu.spendingmanagement.R;
import hmcute.edu.spendingmanagement.data.model.Transaction;
import hmcute.edu.spendingmanagement.ui.viewmodel.TransactionViewModel;

public class AddNewFragment extends Fragment {

    private TransactionViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_new, container, false);

        viewModel = new ViewModelProvider(requireActivity()).get(TransactionViewModel.class);

        // Nút Back
        ImageView btnBack = view.findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> requireActivity().getSupportFragmentManager().popBackStack());

        // Loại giao dịch
        AutoCompleteTextView typeDropdown = view.findViewById(R.id.typeDropdown);
        String[] types = {"Expense", "Income"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_dropdown_item_1line, types);
        typeDropdown.setAdapter(adapter);

        TextInputEditText etCategory = view.findViewById(R.id.etCategory);
        TextInputEditText etAmount = view.findViewById(R.id.etAmount);
        TextInputEditText etDescription = view.findViewById(R.id.etDescription);

        // Bottom sheet logic
        LinearLayout bottomSheet = view.findViewById(R.id.bottomSheetCategory);
        BottomSheetBehavior<LinearLayout> bottomSheetBehavior = BottomSheetBehavior.from(bottomSheet);
        bottomSheetBehavior.setState(BottomSheetBehavior.STATE_HIDDEN);

        etCategory.setOnClickListener(v -> {
            bottomSheetBehavior.setState(BottomSheetBehavior.STATE_EXPANDED);
        });

        // Thiết lập sự kiện gán nhanh Category từ Bottom Sheet
        setCategoryClick(view, R.id.llGrocery, "Grocery", etCategory, bottomSheetBehavior);
        setCategoryClick(view, R.id.llGifts, "Gifts", etCategory, bottomSheetBehavior);
        setCategoryClick(view, R.id.llCafe, "Bar & Cafe", etCategory, bottomSheetBehavior);
        setCategoryClick(view, R.id.llHealth, "Health", etCategory, bottomSheetBehavior);
        setCategoryClick(view, R.id.llCommute, "Commute", etCategory, bottomSheetBehavior);
        setCategoryClick(view, R.id.llElectronics, "Electronics", etCategory, bottomSheetBehavior);
        setCategoryClick(view, R.id.llLaundry, "Laundry", etCategory, bottomSheetBehavior);
        setCategoryClick(view, R.id.llLiquor, "Liquor", etCategory, bottomSheetBehavior);
        setCategoryClick(view, R.id.llRestaurant, "Restaurant", etCategory, bottomSheetBehavior);

        // Nút Lưu giao dịch
        Button btnSave = view.findViewById(R.id.btnSave);
        btnSave.setOnClickListener(v -> {
            String type = typeDropdown.getText().toString();
            String category = etCategory.getText().toString();
            String amountStr = etAmount.getText().toString();
            String desc = etDescription.getText().toString();

            if (type.isEmpty() || category.isEmpty() || amountStr.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double amount = Double.parseDouble(amountStr);
                Transaction t = new Transaction(type, category, amount, desc, System.currentTimeMillis());
                viewModel.insert(t);
                Toast.makeText(requireContext(), "Transaction saved successfully", Toast.LENGTH_SHORT).show();
                requireActivity().getSupportFragmentManager().popBackStack();
            } catch (NumberFormatException e) {
                Toast.makeText(requireContext(), "Invalid amount", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    // Helper gán category khi click item trong bottom sheet
    private void setCategoryClick(View parent, int id, String name, TextInputEditText etCategory, BottomSheetBehavior behavior) {
        View layout = parent.findViewById(id);
        if (layout != null) {
            layout.setOnClickListener(v -> {
                etCategory.setText(name);
                behavior.setState(BottomSheetBehavior.STATE_HIDDEN);
            });
        }
    }
}
