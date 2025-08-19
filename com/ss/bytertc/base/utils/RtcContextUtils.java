package com.ss.bytertc.base.utils;

import android.content.Context;
import com.bytedance.codecx.base.CodecXContextUtils;
import com.bytedance.realx.base.ContextUtils;

/* loaded from: classes3.dex */
public class RtcContextUtils {
    public static Context applicationContext;

    public static String getAppExternalPath() {
        return ContextUtils.getAppPath();
    }

    public static Context getApplicationContext() {
        return ContextUtils.getApplicationContext();
    }

    public static void initialize(Context context) {
        if (context != null) {
            ContextUtils.initialize(context.getApplicationContext());
            CodecXContextUtils.initialize(context.getApplicationContext());
            return;
        }
        throw new IllegalArgumentException("Application context cannot be null for ContextUtils.initialize.");
    }
}
