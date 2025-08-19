package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback;

/* loaded from: classes47.dex */
public final class k implements PluginLoadSuccessCallback {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ PluginInstallCallback LIZIZ;
    public final /* synthetic */ boolean LIZJ;

    public k(String str, PluginInstallCallback pluginInstallCallback, boolean z) {
        this.LIZ = str;
        this.LIZIZ = pluginInstallCallback;
        this.LIZJ = z;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
    public final void onSuccess(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Plugin ");
        sb.append(this.LIZ);
        sb.append(" install success");
        BdpLogger.i("PluginSoUtils", StringBuilderCache.release(sb));
        PluginInstallCallback pluginInstallCallback = this.LIZIZ;
        if (pluginInstallCallback != null) {
            pluginInstallCallback.onSuccess(this.LIZ, this.LIZJ);
        }
    }
}
