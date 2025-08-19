package com.cmic.sso.sdk.e;

import android.content.Context;

/* loaded from: classes3.dex */
public class g {
    public static boolean a(Context context, String str) {
        if (context.getPackageManager().checkPermission(str, context.getPackageName()) == 0) {
            return true;
        }
        return false;
    }
}
