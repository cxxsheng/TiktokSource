package com.ss.android.ugc.aweme.experiment;

import X.C19929112rW;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

@ABKey("adaptive_disable_dex2oat_exp")
/* loaded from: classes47.dex */
public final class AdaptiveDisableDex2oatExp {

    @Group("不开启优化")
    public static final Dex2oatOptConfig LIZ = new Dex2oatOptConfig(0, 0, 0.0f, 0, 0, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(84));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(315));

    public static Dex2oatOptConfig LIZIZ() {
        return (Dex2oatOptConfig) LIZIZ.getValue();
    }

    public static boolean LIZJ() {
        if (!((Boolean) LIZJ.getValue()).booleanValue() && !((Boolean) ConsecutiveFailDisableExp.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    public static void LIZLLL() {
        boolean z;
        if (!ProcessUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext())) {
            return;
        }
        ABManager aBManager = ABManager.getInstance();
        Dex2oatOptConfig config = LIZ;
        Dex2oatOptConfig dex2oatOptConfig = (Dex2oatOptConfig) aBManager.getValueSafely(true, "adaptive_disable_dex2oat_exp", 31744, Dex2oatOptConfig.class, config);
        Keva repo = Keva.getRepo("adaptive_disable_dex2oat_exp");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        if (dex2oatOptConfig != null) {
            config = dex2oatOptConfig;
        }
        Intrinsics.checkNotNullParameter(config, "config");
        repo.storeInt("enable", config.getEnable());
        repo.storeInt("installCount", config.getInstallCount());
        repo.storeFloat("failureRate", config.getFailureRate());
        repo.storeInt("loadDexTime", config.getLoadDexTime());
        repo.storeInt("failureCount", config.getFailureCount());
        String strategyConfig = config.getStrategyConfig();
        if (strategyConfig != null && strategyConfig.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            repo.erase("strategyConfig");
        } else {
            repo.storeString("strategyConfig", config.getStrategyConfig());
        }
        Lazy lazy = Dex2oatPortraitConfig.LIZ;
        if (LIZIZ().getEnable() > 0) {
            PortraitCenterService.LJIIJ.getClass();
            PortraitCenterService portraitCenterServiceLIZ = C19929112rW.LIZ();
            Lazy lazy2 = Dex2oatPortraitConfig.LIZIZ;
            String str = (String) ArraysKt___ArraysKt.getOrNull((Object[]) lazy2.getValue(), 1);
            if (str == null) {
                str = "dex2oat_failure_count_40d";
            }
            Dex2oatPortraitConfig.LIZ(portraitCenterServiceLIZ, str);
            String str2 = (String) ArraysKt___ArraysKt.getOrNull((Object[]) lazy2.getValue(), 2);
            if (str2 == null) {
                str2 = "dex2oat_failure_duration_40d";
            }
            Dex2oatPortraitConfig.LIZ(portraitCenterServiceLIZ, str2);
            String str3 = (String) ArraysKt___ArraysKt.getOrNull((Object[]) lazy2.getValue(), 3);
            if (str3 == null) {
                str3 = "dex2oat_install_version_count_40d";
            }
            Dex2oatPortraitConfig.LIZ(portraitCenterServiceLIZ, str3);
            return;
        }
        ((Keva) Dex2oatPortraitConfig.LIZ.getValue()).clear();
    }

    public static void LIZ(List list, int i, Function1 function1) {
        if (i > 0) {
            boolean zBooleanValue = ((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue();
            ((ArrayList) list).add(Boolean.valueOf(zBooleanValue));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("config: ");
            sb.append(i);
            sb.append(" condition ");
            sb.append(zBooleanValue);
            StringBuilderCache.release(sb);
        }
    }
}
