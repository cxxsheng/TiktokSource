package com.ss.android.ugc.effectmanager.common.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class ValueConvertUtil {
    public static long ConvertStringToLong(String str, long j) {
        if (str != null && !str.isEmpty()) {
            try {
                j = Long.valueOf(str).longValue();
                return j;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.ValueConvertUtil", "ConvertStringToLong", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return j;
    }
}
