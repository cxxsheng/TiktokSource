package com.sina.deviceidjnisdk;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class DeviceIdFactory {
    public static native String calculateM(Context context, String str, String str2);

    public static native String getIValueNative(Context context, String str);

    public static native IDeviceId getInstanceNative(Context context, int i);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("weibosdkcore");
    }
}
