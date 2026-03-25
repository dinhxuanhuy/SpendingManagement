package hmcute.edu.spendingmanagement.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import hmcute.edu.spendingmanagement.R;
import hmcute.edu.spendingmanagement.data.model.Transaction;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {

    private List<Transaction> transactions = new ArrayList<>();

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_expense, parent, false);
        return new TransactionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        Transaction t = transactions.get(position);

        String title = (t.getDescription() == null || t.getDescription().isEmpty()) ? t.getCategory() : t.getDescription();
        holder.textTitle.setText(title);
        holder.textCategory.setText(t.getCategory());

        String prefix = t.getType().equals("Expense") ? "- ₹" : "+ ₹";
        holder.textAmount.setText(prefix + String.valueOf(t.getAmount()));

        if (t.getType().equals("Expense")) {
            holder.textAmount.setTextColor(0xFFE53935); // Re-use Error/600 red color
        } else {
            holder.textAmount.setTextColor(0xFF00897B); // Re-use Green/600 color
        }
    }

    @Override
    public int getItemCount() {
        return transactions != null ? transactions.size() : 0;
    }

    class TransactionViewHolder extends RecyclerView.ViewHolder {
        TextView textTitle, textCategory, textAmount;
        ImageView iconCategory;

        public TransactionViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitle = itemView.findViewById(R.id.textTitle);
            textCategory = itemView.findViewById(R.id.textCategory);
            textAmount = itemView.findViewById(R.id.textAmount);
            iconCategory = itemView.findViewById(R.id.iconCategory);
        }
    }
}
