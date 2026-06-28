package com.example.lh55;

import android.os.Bundle;
import android.os.Handler; // 导入 Handler
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main); // 设置布局文件

        // 处理窗口插入
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 获取按钮
        Button normalDialogButton = findViewById(R.id.normalDialogButton);
        Button listDialogButton = findViewById(R.id.listDialogButton);
        Button radioButtonDialogButton = findViewById(R.id.buttonDialogButton); // 更改 ID 以便于理解
        Button checkboxDialogButton = findViewById(R.id.checkboxDialogButton);

        // 设置按钮点击事件
        normalDialogButton.setOnClickListener(v -> showNormalDialog());
        listDialogButton.setOnClickListener(v -> showListDialog());
        radioButtonDialogButton.setOnClickListener(v -> showRadioButtonDialog()); // 更新为单选对话框
        checkboxDialogButton.setOnClickListener(v -> showCheckboxDialog());
    }

    // 普通对话框
    private void showNormalDialog() {
        new AlertDialog.Builder(this)
                .setTitle("普通对话框")
                .setMessage("这是一个普通对话框。")
                .setPositiveButton("确定", (dialog, which) ->
                        showToastWithDelay("确定被点击", 500)) // 自定义 Toast 延迟
                .setNegativeButton("取消", null)
                .show();
    }

    // 列表对话框
    private void showListDialog() {
        String[] items = {"篮球", "足球", "排球"};
        new AlertDialog.Builder(this)
                .setTitle("列表对话框")
                .setItems(items, (dialog, which) ->
                        showToastWithDelay("你选择了: " + items[which], 500)) // 自定义 Toast 延迟
                .show();
    }

    // 单选按钮对话框
    private void showRadioButtonDialog() {
        String[] items = {"米饭", "鸡公煲", "黄焖鸡"};
        int[] selectedItem = {0}; // 保存选中的项

        new AlertDialog.Builder(this)
                .setTitle("单选按钮对话框")
                .setSingleChoiceItems(items, selectedItem[0], (dialog, which) -> selectedItem[0] = which)
                .setPositiveButton("确定", (dialog, which) ->
                        showToastWithDelay("你选择了: " + items[selectedItem[0]], 500)) // 自定义 Toast 延迟
                .setNegativeButton("取消", null)
                .show();
    }

    // 复选对话框
    private void showCheckboxDialog() {
        String[] items = {"黄磊", "何炅", "栀子花"};
        boolean[] checkedItems = new boolean[items.length];

        new AlertDialog.Builder(this)
                .setTitle("复选对话框")
                .setMultiChoiceItems(items, checkedItems, (dialog, which, isChecked) -> {
                    if (isChecked) {
                        showToastWithDelay(items[which] + " 选中", 500); // 自定义 Toast 延迟
                    } else {
                        showToastWithDelay(items[which] + " 取消选中", 500); // 自定义 Toast 延迟
                    }
                })
                .setPositiveButton("确定", (dialog, which) ->
                        showToastWithDelay("复选状态已更新", 500)) // 自定义 Toast 延迟
                .setNegativeButton("取消", null)
                .show();
    }

    // 自定义 Toast 显示方法
    private void showToastWithDelay(String message, int delay) {
        Toast toast = Toast.makeText(this, message, Toast.LENGTH_SHORT);
        toast.show();

        // 通过 Handler 延迟关闭 Toast
        new Handler().postDelayed(toast::cancel, delay);
    }
}
