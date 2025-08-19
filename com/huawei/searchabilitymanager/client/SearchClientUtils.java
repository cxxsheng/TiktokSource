package com.huawei.searchabilitymanager.client;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.huawei.android.os.BuildEx;
import com.huawei.android.os.SystemPropertiesEx;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public class SearchClientUtils {
    public static boolean isHmOS2Above() {
        String roValue = getRoValue("hw_sc.build.platform.version");
        if (!TextUtils.isEmpty(roValue) && roValue.compareTo("2.0.0") > 0) {
            return true;
        }
        return false;
    }

    public static int getApiVersionCode(Context context) {
        try {
            if (BuildEx.VERSION.EMUI_SDK_INT < 23) {
                return 0;
            }
            return SearchServiceAbility.getApiVersion();
        } catch (IncompatibleClassChangeError | RuntimeException unused) {
            return 0;
        }
    }

    public static boolean isSupportHwSearchService(Context context) {
        if (SystemPropertiesEx.getBoolean("ro.config.hw_globalSearch", true) && context != null && isHmOS2Above()) {
            return true;
        }
        return false;
    }

    public static String getRoValue(String str) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str});
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | LinkageError | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
            return "";
        }
    }
}
