package com.bytedance.bdinstall.nativeManager;

import com.GlobalProxyLancet;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class NativeLogManager {
    public static native String getDA0Result(String str);

    public static native int[] getDI0Result(String[] strArr);

    public static native String getDM0Result(String str);

    public static native String getDSSL0Result();

    public static native byte[] getMMMapResult(Map<String, JSONObject> map, int i, int i2, String str);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("nativelog");
    }
}
