package com.ss.texturerender;

import android.text.TextUtils;
import com.GlobalProxyLancet;

/* loaded from: classes4.dex */
public class TextureRenderHelper {
    public static Class<?> getClzUsingPluginLoader(int i, String str) {
        if (i >= 0 && !TextUtils.isEmpty(str)) {
            ClassLoader classLoader = TextureRenderConfig.getClassLoader(i);
            if (classLoader == null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, true, classLoader);
        }
        throw new Exception("pluginName or/and className is empty");
    }
}
