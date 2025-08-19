package com.sina.weibo.wcfc.sobusiness;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class UtilitySo {
    public static UtilitySo sInstance;

    public native String calculateS(Context context, String str);

    public native String generateCheckToken(Context context, String str, String str2);

    public native String getDecryptionString(Context context, String str);

    public native String getIValue(Context context, String str);

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("utility");
        } catch (UnsatisfiedLinkError e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static synchronized UtilitySo getInstance() {
        if (sInstance == null) {
            sInstance = new UtilitySo();
        }
        return sInstance;
    }
}
