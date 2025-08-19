package com.bytedance.ies.ugc.aweme.plugin.v2;

import X.InterfaceC1301460jrZ;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import java.util.concurrent.Executor;

/* loaded from: classes47.dex */
public interface PluginLoadTask {
    PluginLoadTask LIZ();

    PluginLoadTask LIZIZ(boolean z);

    void LIZJ();

    PluginLoadTask LIZLLL(Executor executor);

    PluginLoadTask LJ(String str);

    PluginLoadTask LJFF(InterfaceC1301460jrZ interfaceC1301460jrZ);

    PluginLoadTask addOnFail(PluginLoadFailCallback pluginLoadFailCallback);

    PluginLoadTask addOnSuccess(PluginLoadSuccessCallback pluginLoadSuccessCallback);

    void justPrepare(String str);

    void requireByUser(String str);
}
