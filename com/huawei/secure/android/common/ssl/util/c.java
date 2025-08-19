package com.huawei.secure.android.common.ssl.util;

import android.content.Context;

/* loaded from: classes3.dex */
public class c {
    public static Context a;

    public static Context a() {
        return a;
    }

    public static void a(Context context) {
        if (context != null && a == null) {
            a = context.getApplicationContext();
        }
    }
}
