package com.huawei.hms.framework.common;

import android.util.Base64;
import com.GlobalProxyLancet;
import com.huawei.secure.android.common.util.SafeBase64;

/* loaded from: classes3.dex */
public class SecurityBase64Utils {
    public static volatile boolean IS_AEGIS_BASE64_LIBRARY_LOADED;

    public static boolean checkCompatible(String str) {
        ClassLoader classLoader = SecurityBase64Utils.class.getClassLoader();
        if (classLoader == null) {
            return false;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, str);
            synchronized (SecurityBase64Utils.class) {
                IS_AEGIS_BASE64_LIBRARY_LOADED = true;
            }
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static byte[] decode(String str, int i) {
        if (!IS_AEGIS_BASE64_LIBRARY_LOADED && !checkCompatible("com.huawei.secure.android.common.util.SafeBase64")) {
            try {
                return Base64.decode(str, i);
            } catch (Exception unused) {
                return new byte[0];
            }
        }
        return SafeBase64.decode(str, i);
    }

    public static String encodeToString(byte[] bArr, int i) {
        if (!IS_AEGIS_BASE64_LIBRARY_LOADED && !checkCompatible("com.huawei.secure.android.common.util.SafeBase64")) {
            try {
                return Base64.encodeToString(bArr, i);
            } catch (Exception unused) {
                return null;
            }
        }
        return SafeBase64.encodeToString(bArr, i);
    }
}
