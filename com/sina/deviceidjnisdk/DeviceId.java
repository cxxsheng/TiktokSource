package com.sina.deviceidjnisdk;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class DeviceId implements IDeviceId {
    private native String getDeviceIdNative(Context context, String str, String str2, String str3);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("weibosdkcore");
    }
}
