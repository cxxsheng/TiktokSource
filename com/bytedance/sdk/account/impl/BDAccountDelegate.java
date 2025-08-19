package com.bytedance.sdk.account.impl;

import X.C0V0H;
import X.C0V0J;
import X.C0VK7;
import X.C801230VOk;
import X.C810020VjJ;
import android.content.Context;
import com.bytedance.sdk.account.api.IBDAccount;
import com.bytedance.sdk.account.api.ICommonRequestApi;

/* loaded from: classes13.dex */
public class BDAccountDelegate {
    public static ICommonRequestApi getCommonRequestProxy() {
        return C801230VOk.LJIIIIZZ();
    }

    public static C0VK7 LIZ() {
        if (C0VK7.c == null) {
            synchronized (C0VK7.class) {
                if (C0VK7.c == null) {
                    C0VK7.c = new C0VK7();
                }
            }
        }
        return C0VK7.c;
    }

    public static C0V0J createBDAccountApi(Context context) {
        return new C0V0H();
    }

    public static IBDAccount instance(Context context) {
        return C810020VjJ.LJIILJJIL(context);
    }
}
