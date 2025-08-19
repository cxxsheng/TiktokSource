package com.ss.android.ugc.aweme.framework.services.plugin;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TypeCastException;

/* loaded from: classes12.dex */
public final class PluginInstaller {
    public static final PluginInstaller INSTANCE = new PluginInstaller();

    public final void onPluginInstall(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".SpiPluginBinder");
        Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb)).newInstance();
        if (objNewInstance != null) {
            ((IPluginBinder) objNewInstance).bindPluginSpi();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.ss.android.ugc.aweme.framework.services.plugin.IPluginBinder");
    }
}
