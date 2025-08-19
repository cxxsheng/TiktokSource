package com.ss.android.ugc.aweme.plugin.experiment;

import X.C01SE;
import X.C377001Rt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginInternalExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class PluginInternalExperiment implements IPluginInternalExperiment {
    public static volatile PluginInternalExperiment LJFF;
    public final int LIZIZ = 99000;
    public volatile boolean LIZJ = true;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.plugin.experiment.PluginInternalExperiment$baseVid$2
        {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Integer] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            PluginInternalExperiment pluginInternalExperiment = this.this$0;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            pluginInternalExperiment.LIZJ = false;
            callResult.value = Integer.valueOf(pluginInternalExperiment.LIZIZ);
            callScope.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult2 = callScope.getCallResult();
                pluginInternalExperiment.LIZJ = false;
                callResult2.value = -10000;
            }
            return (Integer) callScope.getCallResult().value;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new Function0<C377001Rt<Boolean>>() { // from class: com.ss.android.ugc.aweme.plugin.experiment.PluginInternalExperiment$clientGroupInfo$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C377001Rt<Boolean> invoke() {
            int iLIZ = C01SE.LIZIZ(4, "plugin_internal_exp_server").LIZ();
            PluginInternalExperiment pluginInternalExperiment = this.this$0;
            pluginInternalExperiment.getClass();
            if (iLIZ != 0 && iLIZ != 1) {
                if (iLIZ != 2 && iLIZ != 3) {
                    return new C377001Rt<>(0, Boolean.FALSE, "v-1", GeckoXAdapter.INVALID_BUCKET_ID);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append('v');
                sb.append(iLIZ);
                return new C377001Rt<>(250, Boolean.TRUE, StringBuilderCache.release(sb), String.valueOf(((Number) pluginInternalExperiment.LIZLLL.getValue()).intValue() + iLIZ));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('v');
            sb2.append(iLIZ);
            return new C377001Rt<>(250, Boolean.FALSE, StringBuilderCache.release(sb2), String.valueOf(((Number) pluginInternalExperiment.LIZLLL.getValue()).intValue() + iLIZ));
        }
    });

    public static PluginInternalExperiment LIZLLL() {
        if (LJFF == null) {
            synchronized (PluginInternalExperiment.class) {
                if (LJFF == null) {
                    LJFF = new PluginInternalExperiment();
                }
            }
        }
        return LJFF;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginInternalExperiment
    public final void LIZJ() {
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginInternalExperiment
    public final void LIZ() {
        if (this.LIZJ && ((Number) PluginInternalExperimentServer.LIZ.getValue()).intValue() == 0) {
            C01SE.LIZ(((C377001Rt) this.LJ.getValue()).LIZLLL, "plugin_internal_exp_server", "com.ss.android.ugc.aweme.plugin.experiment.PluginInternalExperimentServer");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginInternalExperiment
    public final boolean LIZIZ() {
        Lazy lazy = PluginInternalExperimentServer.LIZ;
        if (((Number) lazy.getValue()).intValue() != 0) {
            if (((Number) lazy.getValue()).intValue() == 2) {
                return true;
            }
            return false;
        }
        return ((Boolean) ((C377001Rt) this.LJ.getValue()).LIZJ).booleanValue();
    }
}
