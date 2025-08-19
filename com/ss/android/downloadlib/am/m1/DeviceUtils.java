package com.ss.android.downloadlib.am.m1;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;

/* loaded from: classes3.dex */
public class DeviceUtils {
    public static String getDeviceId() {
        return getDeviceId(GlobalInfo.getContext());
    }

    public static String toHexReadable(byte[] bArr) {
        return BinStr.byte2str(bArr);
    }

    public static String getDeviceId(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getContentResolver(), "android_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.am.m1.dev30", "gdevid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String getImeiMd5(Context context) {
        try {
            return toHexReadable(DigestUtils.get(getDeviceId(), "MD5"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.am.m1.dev30", "getImeiMd5", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
