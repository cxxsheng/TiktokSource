package com.bytedance.ies.ugc.aweme.plugin.monitor;

import com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PluginMonitorEntrance {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(91));

    @JvmStatic
    public static final void LIZ(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        IPluginTriggerMonitor iPluginTriggerMonitor = (IPluginTriggerMonitor) LIZ.getValue();
        if (iPluginTriggerMonitor != null) {
            iPluginTriggerMonitor.LIZJ(pluginName);
        }
    }

    @JvmStatic
    public static final <T> void LIZIZ(Class<T> clazz, String from) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(from, "from");
        IPluginTriggerMonitor iPluginTriggerMonitor = (IPluginTriggerMonitor) LIZ.getValue();
        if (iPluginTriggerMonitor != null) {
            iPluginTriggerMonitor.LIZIZ(clazz, from);
        }
    }
}
