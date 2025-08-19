package com.bytedance.ies.xbridge.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* loaded from: classes26.dex */
public final class XBridgeMethodHelper {
    public static final XBridgeMethodHelper INSTANCE = new XBridgeMethodHelper();

    public final Context getActContext(Context context) {
        return LIZ(context);
    }

    public static Activity LIZ(Context context) {
        while (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                return null;
            }
        }
        return null;
    }
}
