package com.bytedance.ies.ugc.aweme.plugin.v2;

import X.C2320431FlW;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;

/* loaded from: classes47.dex */
public interface SPILoadTask<T> extends PluginLoadTask {
    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    C2320431FlW LIZ();

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    C2320431FlW LIZIZ(boolean z);

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask
    C2320431FlW addOnFail(PluginLoadFailCallback pluginLoadFailCallback);

    SPILoadTask<T> addOnSuccess(ServiceLoadSuccessCallback<T> serviceLoadSuccessCallback);

    C2320431FlW ui();
}
