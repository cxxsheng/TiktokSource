package com.huawei.secure.android.common.util;

import android.os.Looper;
import com.GlobalProxyLancet;

/* loaded from: classes13.dex */
public class b {
    public static boolean a() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }
}
