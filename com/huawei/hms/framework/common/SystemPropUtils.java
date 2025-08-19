package com.huawei.hms.framework.common;

import android.text.TextUtils;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class SystemPropUtils {
    public static final String TAG = "SystemPropUtils";

    public static String getProperty(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str3);
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(str, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str2, str4});
            } catch (Exception e) {
                Logger.e(TAG, "getProperty catch exception: ", e);
                return str4;
            }
        }
        Logger.w(TAG, "reflect class for method has exception.");
        return str4;
    }
}
