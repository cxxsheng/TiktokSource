package com.bytedance.android.livesdk.utils;

import X.C442650HHg;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes34.dex */
public class SPHelper {
    public static SharedPreferences LIZ;

    public static SharedPreferences.Editor getEditor() {
        return getSp().edit();
    }

    public static SharedPreferences getSp() {
        if (LIZ == null) {
            LIZ = KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "xi_gua_live_sp", 0);
        }
        return LIZ;
    }
}
