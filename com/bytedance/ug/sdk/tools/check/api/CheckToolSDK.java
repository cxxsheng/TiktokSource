package com.bytedance.ug.sdk.tools.check.api;

import X.C0H2T;
import android.content.Context;
import com.bytedance.ug.sdk.tools.check.api.model.CheckItem;
import com.bytedance.ug.sdk.tools.check.api.model.CheckItemResult;
import java.util.List;

/* loaded from: classes50.dex */
public class CheckToolSDK {
    public static List<CheckItemResult> getCheckItemResultListByKey(String str) {
        ICheckToolAPI iCheckToolAPILIZ = C0H2T.LIZ();
        if (iCheckToolAPILIZ != null) {
            return iCheckToolAPILIZ.getCheckItemResultListByKey(str);
        }
        return null;
    }

    public static void openPage(Context context) {
        ICheckToolAPI iCheckToolAPILIZ = C0H2T.LIZ();
        if (iCheckToolAPILIZ != null) {
            iCheckToolAPILIZ.openPage(context);
        }
    }

    public static void addCheckItem(String str, List<CheckItem> list) {
        ICheckToolAPI iCheckToolAPILIZ = C0H2T.LIZ();
        if (iCheckToolAPILIZ != null) {
            iCheckToolAPILIZ.addCheckItem(str, list);
        }
    }

    public static void checkSuccess(String str, String str2) {
        ICheckToolAPI iCheckToolAPILIZ = C0H2T.LIZ();
        if (iCheckToolAPILIZ != null) {
            iCheckToolAPILIZ.checkSuccess(str, str2);
        }
    }

    public static void openPage(Context context, String str) {
        ICheckToolAPI iCheckToolAPILIZ = C0H2T.LIZ();
        if (iCheckToolAPILIZ != null) {
            iCheckToolAPILIZ.openPage(context, str);
        }
    }

    public static void checkSuccess(String str, String str2, String str3) {
        ICheckToolAPI iCheckToolAPILIZ = C0H2T.LIZ();
        if (iCheckToolAPILIZ != null) {
            iCheckToolAPILIZ.checkSuccess(str, str2, str3);
        }
    }

    public static void checkFailed(String str, String str2, int i, String str3) {
        ICheckToolAPI iCheckToolAPILIZ = C0H2T.LIZ();
        if (iCheckToolAPILIZ != null) {
            iCheckToolAPILIZ.checkFailed(str, str2, i, str3);
        }
    }
}
