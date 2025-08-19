package com.ss.android.ugc.aweme.plugin.v2.service;

import X.C01R2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginSoLoadExperiment;
import com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PluginSoLoadExperiment implements IPluginSoLoadExperiment {
    public static volatile PluginSoLoadExperiment LJ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PluginSoLoadExperiment$pluginSoLoadClientExperiment$2) new Function0<PluginClientExperiment>() { // from class: com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadExperiment$pluginSoLoadClientExperiment$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ PluginClientExperiment invoke() {
            Map group2groupsRatio = MapsKt__MapsKt.mapOf(TuplesKt.to(0, 250), TuplesKt.to(1, 250), TuplesKt.to(2, 250), TuplesKt.to(3, 250));
            Intrinsics.checkNotNullParameter(group2groupsRatio, "group2groupsRatio");
            return new PluginClientExperiment("PluginSoLoadOpt_Client", group2groupsRatio);
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadExperiment$currentGroupId$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(((PluginClientExperiment) this.this$0.LIZIZ.getValue()).LIZ());
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<PluginSoLoadConfig.ExperimentValue>() { // from class: com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadExperiment$experimentValue$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ PluginSoLoadConfig.ExperimentValue invoke() {
            int iIntValue = ((Number) this.this$0.LIZJ.getValue()).intValue();
            if (iIntValue != 0 && iIntValue != 1) {
                if (iIntValue != 2 && iIntValue != 3) {
                    return PluginSoLoadConfig.ExperimentValue.COMPARE_GROUP;
                }
                return PluginSoLoadConfig.ExperimentValue.EXPERIMENT_GROUP;
            }
            return PluginSoLoadConfig.ExperimentValue.COMPARE_GROUP;
        }
    });

    public static PluginSoLoadExperiment LIZJ() {
        if (LJ == null) {
            synchronized (PluginSoLoadExperiment.class) {
                if (LJ == null) {
                    LJ = new PluginSoLoadExperiment();
                }
            }
        }
        return LJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginSoLoadExperiment
    public final boolean LIZIZ() {
        if (C01R2.LIZ() == 0) {
            return ((PluginSoLoadConfig.ExperimentValue) this.LIZLLL.getValue()).isEnableSoLoadOpt();
        }
        if (C01R2.LIZ() == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginSoLoadExperiment
    public final void LIZ() {
        if (C01R2.LIZ() != 1) {
            int iIntValue = ((Number) this.LIZJ.getValue()).intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue == 3) {
                            CallScope callScope = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            CallResult callResult = callScope.getCallResult();
                            ABManager.getInstance().getBooleanValue(true, "plugin_so_load_opt_douyin_v3", ClientExpManager.plugin_so_load_opt_douyin_v3());
                            ?? r1 = Unit.INSTANCE;
                            callResult.value = r1;
                            callScope.setHasMatched(true);
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope.getHasMatched()) {
                                callScope.getCallResult().value = r1;
                            }
                            callScope.getCallResult();
                            return;
                        }
                        return;
                    }
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    CallResult callResult2 = callScope2.getCallResult();
                    ABManager.getInstance().getBooleanValue(true, "plugin_so_load_opt_douyin_v2", ClientExpManager.plugin_so_load_opt_douyin_v2());
                    ?? r12 = Unit.INSTANCE;
                    callResult2.value = r12;
                    callScope2.setHasMatched(true);
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        callScope2.getCallResult().value = r12;
                    }
                    callScope2.getCallResult();
                    return;
                }
                CallScope callScope3 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                CallResult callResult3 = callScope3.getCallResult();
                ABManager.getInstance().getBooleanValue(true, "plugin_so_load_opt_douyin_v1", ClientExpManager.plugin_so_load_opt_douyin_v1());
                ?? r13 = Unit.INSTANCE;
                callResult3.value = r13;
                callScope3.setHasMatched(true);
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope3.getHasMatched()) {
                    callScope3.getCallResult().value = r13;
                }
                callScope3.getCallResult();
                return;
            }
            CallScope callScope4 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult4 = callScope4.getCallResult();
            ABManager.getInstance().getBooleanValue(true, "plugin_so_load_opt_douyin_v0", ClientExpManager.plugin_so_load_opt_douyin_v0());
            ?? r14 = Unit.INSTANCE;
            callResult4.value = r14;
            callScope4.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope4.getHasMatched()) {
                callScope4.getCallResult().value = r14;
            }
            callScope4.getCallResult();
        }
    }
}
