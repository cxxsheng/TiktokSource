package com.ss.android.ugc.aweme.plugin.experiment;

import X.C01RR;
import X.C01SE;
import X.C377001Rt;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginInstallLoadExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class PluginInstallLoadExperiment implements IPluginInstallLoadExperiment {
    public static volatile PluginInstallLoadExperiment LJFF;
    public final int LIZIZ = 99000;
    public volatile boolean LIZJ = true;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.plugin.experiment.PluginInstallLoadExperiment$baseVid$2
        {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Integer] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            PluginInstallLoadExperiment pluginInstallLoadExperiment = this.this$0;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            pluginInstallLoadExperiment.LIZJ = false;
            callResult.value = Integer.valueOf(pluginInstallLoadExperiment.LIZIZ);
            callScope.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult2 = callScope.getCallResult();
                pluginInstallLoadExperiment.LIZJ = false;
                callResult2.value = -10000;
            }
            return (Integer) callScope.getCallResult().value;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new Function0<C377001Rt<C01RR>>() { // from class: com.ss.android.ugc.aweme.plugin.experiment.PluginInstallLoadExperiment$clientGroupInfo$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C377001Rt<C01RR> invoke() {
            int iLIZ = C01SE.LIZIZ(8, "plugin_install_load_opt_v5").LIZ();
            PluginInstallLoadExperiment pluginInstallLoadExperiment = this.this$0;
            pluginInstallLoadExperiment.getClass();
            switch (iLIZ) {
                case 0:
                case 1:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('v');
                    sb.append(iLIZ);
                    return new C377001Rt<>(125, PluginInstallLoadOpt.LIZIZ, StringBuilderCache.release(sb), String.valueOf(pluginInstallLoadExperiment.LJFF() + iLIZ));
                case 2:
                case 3:
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('v');
                    sb2.append(iLIZ);
                    return new C377001Rt<>(125, PluginInstallLoadOpt.LIZJ, StringBuilderCache.release(sb2), String.valueOf(pluginInstallLoadExperiment.LJFF() + iLIZ));
                case 4:
                case 5:
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('v');
                    sb3.append(iLIZ);
                    return new C377001Rt<>(125, PluginInstallLoadOpt.LIZLLL, StringBuilderCache.release(sb3), String.valueOf(pluginInstallLoadExperiment.LJFF() + iLIZ));
                case 6:
                case 7:
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('v');
                    sb4.append(iLIZ);
                    return new C377001Rt<>(125, PluginInstallLoadOpt.LJ, StringBuilderCache.release(sb4), String.valueOf(pluginInstallLoadExperiment.LJFF() + iLIZ));
                default:
                    return new C377001Rt<>(125, PluginInstallLoadOpt.LIZIZ, "v-1", String.valueOf(pluginInstallLoadExperiment.LJFF() + iLIZ));
            }
        }
    });

    public static PluginInstallLoadExperiment LJ() {
        if (LJFF == null) {
            synchronized (PluginInstallLoadExperiment.class) {
                if (LJFF == null) {
                    LJFF = new PluginInstallLoadExperiment();
                }
            }
        }
        return LJFF;
    }

    public final int LJFF() {
        return ((Number) this.LIZLLL.getValue()).intValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginInstallLoadExperiment
    public final void LIZ() {
        if (this.LIZJ && PluginInstallLoadOpt.LIZ().LIZIZ() == 0 && PluginInstallLoadOpt.LIZ().LIZ() == 0 && PluginInstallLoadOpt.LIZ().LIZJ() == 0) {
            C01SE.LIZ(((C377001Rt) this.LJ.getValue()).LIZLLL, "plugin_install_load_opt_v5", "com.ss.android.ugc.aweme.plugin.experiment.PluginInstallLoadOpt");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginInstallLoadExperiment
    public final boolean LIZIZ() {
        if (PluginInstallLoadOpt.LIZ().LIZ() != 0) {
            if (PluginInstallLoadOpt.LIZ().LIZ() == 2) {
                return true;
            }
            return false;
        }
        if (((C01RR) ((C377001Rt) this.LJ.getValue()).LIZJ).LIZ() == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginInstallLoadExperiment
    public final boolean LIZJ() {
        if (PluginInstallLoadOpt.LIZ().LIZJ() != 0) {
            if (PluginInstallLoadOpt.LIZ().LIZJ() == 2) {
                return true;
            }
            return false;
        }
        if (((C01RR) ((C377001Rt) this.LJ.getValue()).LIZJ).LIZJ() == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginInstallLoadExperiment
    public final boolean LIZLLL() {
        if (PluginInstallLoadOpt.LIZ().LIZIZ() != 0) {
            if (PluginInstallLoadOpt.LIZ().LIZIZ() == 2) {
                return true;
            }
            return false;
        }
        if (((C01RR) ((C377001Rt) this.LJ.getValue()).LIZJ).LIZIZ() == 2) {
            return true;
        }
        return false;
    }
}
