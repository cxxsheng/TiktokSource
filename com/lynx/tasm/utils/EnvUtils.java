package com.lynx.tasm.utils;

import android.content.Context;
import com.GlobalProxyLancet;
import com.lynx.tasm.LynxEnv;

/* loaded from: classes30.dex */
public class EnvUtils {
    public static String getCacheDir() {
        Context appContext = LynxEnv.inst().getAppContext();
        if (appContext != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(appContext).getAbsolutePath();
        }
        return "";
    }
}
