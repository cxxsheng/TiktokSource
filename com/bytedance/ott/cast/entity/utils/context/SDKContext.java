package com.bytedance.ott.cast.entity.utils.context;

import android.content.Context;

/* loaded from: classes44.dex */
public final class SDKContext {
    public static final SDKContext INSTANCE = new SDKContext();
    public static Context LIZ;
    public static boolean LIZIZ;

    public final boolean debugMode() {
        return LIZIZ;
    }

    public final Context getContext() {
        return LIZ;
    }

    public final void init(Context context, boolean z) {
        Context applicationContext;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        LIZ = applicationContext;
        LIZIZ = z;
    }
}
