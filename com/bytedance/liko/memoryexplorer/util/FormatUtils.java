package com.bytedance.liko.memoryexplorer.util;

import java.text.DecimalFormat;

/* loaded from: classes52.dex */
public class FormatUtils {
    public static DecimalFormat decimalFormat = new DecimalFormat("#0.000");

    public static double getUsedHeapSizeKB(int i) {
        return Double.parseDouble(decimalFormat.format(i / 1024.0d));
    }
}
