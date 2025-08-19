package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class l implements PluginLoadFailCallback {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ PluginInstallCallback LIZIZ;
    public final /* synthetic */ boolean LIZJ;

    public l(String str, PluginInstallCallback pluginInstallCallback, boolean z) {
        this.LIZ = str;
        this.LIZIZ = pluginInstallCallback;
        this.LIZJ = z;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
    public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
        PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
    public final void onFail(String str, int i) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Plugin ");
        sb.append(this.LIZ);
        sb.append(" install failed: ");
        sb.append(i);
        BdpLogger.i("PluginSoUtils", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pluginName", this.LIZ);
        if (i == -3) {
            PluginInstallCallback pluginInstallCallback = this.LIZIZ;
            if (pluginInstallCallback != null) {
                pluginInstallCallback.onCancel(this.LIZ, this.LIZJ, i);
            }
            BdpAppMonitor.event(null, "mp_plugin_install_cancel", jSONObject, null, null);
            return;
        }
        PluginInstallCallback pluginInstallCallback2 = this.LIZIZ;
        if (pluginInstallCallback2 != null) {
            pluginInstallCallback2.onFailed(this.LIZ, this.LIZJ, i);
        }
        BdpAppMonitor.event(null, "mp_plugin_install_failed", jSONObject, null, null);
    }
}
