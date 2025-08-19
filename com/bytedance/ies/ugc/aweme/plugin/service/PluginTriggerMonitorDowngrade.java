package com.bytedance.ies.ugc.aweme.plugin.service;

import X.C0WG0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PluginTriggerMonitorDowngrade implements IPluginTriggerMonitor {
    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor
    public final void LIZ(String pluginName, C0WG0 c0wg0) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor
    public final <T> void LIZIZ(Class<T> clazz, String from) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor
    public final void LIZJ(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor
    public final void LIZLLL(String soName) {
        Intrinsics.checkNotNullParameter(soName, "soName");
    }
}
