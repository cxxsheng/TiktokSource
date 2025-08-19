package com.huawei.updatesdk.service.otaupdate;

import android.content.Context;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;

/* loaded from: classes3.dex */
public class i {
    public static int a(long j, long j2) {
        if (j2 <= 0) {
            return 0;
        }
        int iRound = (int) Math.round((j / j2) * 100.0d);
        if (iRound > 100) {
            return 100;
        }
        return iRound;
    }

    public static String a(int i) {
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        percentInstance.setMinimumFractionDigits(0);
        return percentInstance.format(i / 100.0d);
    }

    public static String a(Context context, long j) {
        DecimalFormat decimalFormat;
        if (j == 0) {
            return context.getString(g.b(context, "upsdk_storage_utils"), "0");
        }
        if (j > 104857) {
            decimalFormat = new DecimalFormat("###.#");
        } else {
            if (j <= 10485) {
                return context.getString(g.b(context, "upsdk_storage_utils"), "0.01");
            }
            decimalFormat = new DecimalFormat("###.##");
        }
        return context.getString(g.b(context, "upsdk_storage_utils"), decimalFormat.format(j / 1048576.0d));
    }

    public static boolean a(List list) {
        return list == null || list.size() <= 0;
    }
}
