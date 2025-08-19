package com.bytedance.ttnet.debug;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes23.dex */
public class DebugSetting {
    public static void x86Support(Context context, boolean z) {
        String strValueOf = String.valueOf(z);
        if (context != null) {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "ttnet_debug_setting", 0).edit();
            editorEdit.putString("x86_support", strValueOf);
            editorEdit.apply();
        }
    }
}
