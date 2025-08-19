package com.umeng.ut.device;

import android.content.Context;
import com.umeng.ut.b.b.c;

/* loaded from: classes3.dex */
public class UTDevice {
    public static void removeTid(Context context) {
        c.d(context);
    }

    public static String getTid(Context context) {
        return c.b(context);
    }

    public static String getUtdid(Context context) {
        return c.a(context);
    }

    public static boolean isNewDid(Context context) {
        return c.c(context);
    }
}
