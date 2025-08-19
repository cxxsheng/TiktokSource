package com.bytedance.bdp.appbase.util;

import android.content.SharedPreferences;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.tt.miniapp.mmkv.KVUtil;

/* loaded from: classes4.dex */
public final class SpUtils {
    public static SharedPreferences getVConsoleConfig() {
        return KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), "vconsole_config");
    }

    public static boolean LIZ() {
        return KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), SwitchManager.VCONSOLE_FORCE_OPEN_SP_NAME).getBoolean("force_open", false);
    }

    public static boolean getDebugConsoleStatus(String str) {
        SharedPreferences processSafeSp = BdpAppKVUtil.getInstance().getProcessSafeSp(BdpBaseApp.getApplication(), "debugConsoleStatus");
        if (!processSafeSp.contains(str) || !processSafeSp.getBoolean(str, false)) {
            return false;
        }
        return true;
    }

    public static boolean getVConsoleConfig(String str) {
        return KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), "vconsole_config").getBoolean(str, false);
    }

    public static void setVConsoleConfig(String str, boolean z) {
        KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), "vconsole_config").edit().putBoolean(str, z).apply();
    }
}
