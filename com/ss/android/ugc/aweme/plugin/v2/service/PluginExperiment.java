package com.ss.android.ugc.aweme.plugin.v2.service;

import X.C01R4;
import X.C385001Uv;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment;
import com.bytedance.ies.ugc.aweme.plugin.service.LiveSpiAnrOpt;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.plugin.v2.service.PluginDownloadConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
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
public final class PluginExperiment implements IPluginExperiment {
    public static volatile PluginExperiment LJIIIIZZ;
    public final String LIZIZ = "plugin_experiment_download_opt";
    public final String LIZJ = "download_opt_all_close_key";
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.plugin.v2.service.PluginExperiment$isCloseAllDownloadOpt$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(this.this$0.LIZIZ, 1).getBoolean(this.this$0.LIZJ, false));
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((PluginExperiment$pluginDownloadClientExperiment$2) new Function0<PluginClientExperiment>() { // from class: com.ss.android.ugc.aweme.plugin.v2.service.PluginExperiment$pluginDownloadClientExperiment$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ PluginClientExperiment invoke() {
            Map group2groupsRatio = MapsKt__MapsKt.mapOf(TuplesKt.to(0, 1000), TuplesKt.to(1, 0), TuplesKt.to(2, 0));
            Intrinsics.checkNotNullParameter(group2groupsRatio, "group2groupsRatio");
            return new PluginClientExperiment("PluginDownloadOpt_Client_Online_v1", group2groupsRatio);
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.plugin.v2.service.PluginExperiment$currentGroupId$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(((PluginClientExperiment) this.this$0.LJ.getValue()).LIZ());
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<PluginDownloadConfig.ExperimentValue>() { // from class: com.ss.android.ugc.aweme.plugin.v2.service.PluginExperiment$experimentValue$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ PluginDownloadConfig.ExperimentValue invoke() {
            int iIntValue = ((Number) this.this$0.LJFF.getValue()).intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        return PluginDownloadConfig.ExperimentValue.COMPARE_GROUP;
                    }
                    return PluginDownloadConfig.ExperimentValue.EXPERIMENT_GROUP_2;
                }
                return PluginDownloadConfig.ExperimentValue.EXPERIMENT_GROUP_1;
            }
            return PluginDownloadConfig.ExperimentValue.COMPARE_GROUP;
        }
    });
    public boolean LJII;

    public static PluginExperiment LJIIL() {
        if (LJIIIIZZ == null) {
            synchronized (PluginExperiment.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new PluginExperiment();
                }
            }
        }
        return LJIIIIZZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment
    public final void LIZJ() {
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment
    public final void LJI() {
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment
    public final void LJII() {
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment
    public final void LJIIJ() {
    }

    public static IPluginExperiment LJIIJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginExperiment.class, false);
        if (serviceFromMap != null) {
            return (IPluginExperiment) serviceFromMap;
        }
        return LJIIL();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment
    public final void LJIIIIZZ() {
        if (!this.LJII) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(this.LIZIZ, 1).storeBoolean(this.LIZJ, true);
            this.LJII = true;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment
    public final LiveSpiAnrOpt LIZIZ() {
        int iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "plugin_live_anr_optimize", "com/ss/android/ugc/aweme/plugin/experiment/PluginLiveAnrOptimizeOpt", "default");
        if (iLIZJ != 1) {
            if (iLIZJ != 2) {
                return LiveSpiAnrOpt.DISABLE;
            }
            return LiveSpiAnrOpt.STATIC_REGISTER;
        }
        return LiveSpiAnrOpt.DYNAMIC_REGISTER;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment
    public final boolean LIZLLL() {
        if (((Boolean) this.LIZLLL.getValue()).booleanValue()) {
            return false;
        }
        if (C01R4.LIZ() == 0) {
            return ((PluginDownloadConfig.ExperimentValue) this.LJI.getValue()).isEnableDownloaderOpt();
        }
        if (C01R4.LIZ() != 2) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment
    public final int LJ() {
        if (C01R4.LIZ() == 0) {
            return ((PluginDownloadConfig.ExperimentValue) this.LJI.getValue()).getThreadCount();
        }
        return ABManager.getInstance().getIntValue(true, "plugin_download_thread_count", 31744, 0);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment
    public final int LJFF() {
        if (C01R4.LIZ() == 0) {
            return ((PluginDownloadConfig.ExperimentValue) this.LJI.getValue()).getDownloadTimeoutForDegrade();
        }
        return ABManager.getInstance().getIntValue(true, "plugin_download_timeout_for_degrade", 31744, 0);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment
    public final boolean LJIIIZ() {
        if (((Boolean) this.LIZLLL.getValue()).booleanValue()) {
            return false;
        }
        if (C01R4.LIZ() == 0) {
            return ((PluginDownloadConfig.ExperimentValue) this.LJI.getValue()).isEnableMiraOpt();
        }
        if (C01R4.LIZ() != 2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment
    public final void LIZ() {
        if (C01R4.LIZ() != 1) {
            int iIntValue = ((Number) this.LJFF.getValue()).intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope.getCallResult();
                        return;
                    }
                    return;
                }
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    callScope2.getCallResult().value = Unit.INSTANCE;
                }
                callScope2.getCallResult();
                return;
            }
            CallScope callScope3 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope3.getHasMatched()) {
                callScope3.getCallResult().value = Unit.INSTANCE;
            }
            callScope3.getCallResult();
        }
    }
}
