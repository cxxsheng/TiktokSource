package com.oplus.ocs.base.utils;

import android.os.Looper;
import com.GlobalProxyLancet;

/* loaded from: classes13.dex */
public final class b {
    public static boolean a() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }
}
