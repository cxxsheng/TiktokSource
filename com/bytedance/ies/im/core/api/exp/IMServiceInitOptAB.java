package com.bytedance.ies.im.core.api.exp;

import X.C1760580vo5;
import X.C20463414vV;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.exp.OptConfig;
import com.bytedance.im.core.exp.PortraitStrategyConfig;
import com.bytedance.im.core.exp.StrategyConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.stream.JsonWriter;
import com.im.platform.PlatformAbility;
import java.io.StringWriter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_service_init_opt_ab")
/* loaded from: classes37.dex */
public final class IMServiceInitOptAB {

    @Group(isDefault = true, value = "不开启")
    public static final OptConfig LIZ = C20463414vV.LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(35));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(36));

    @JvmStatic
    public static final boolean LIZ() {
        return LIZIZ().LJ();
    }

    public static final OptConfig LIZIZ() {
        return (OptConfig) LIZIZ.getValue();
    }

    public static final StrategyConfig LJ() {
        return (StrategyConfig) LIZJ.getValue();
    }

    @JvmStatic
    public static final boolean LJFF() {
        return LIZIZ().LIZIZ();
    }

    @JvmStatic
    public static final boolean LJI() {
        return LIZIZ().LJIIIZ();
    }

    @JvmStatic
    public static final void LJII() {
        try {
            ABManager aBManager = ABManager.getInstance();
            OptConfig optConfig = LIZ;
            OptConfig optConfig2 = (OptConfig) aBManager.getValueSafely(true, "im_service_init_opt_ab", 31744, OptConfig.class, optConfig);
            if (optConfig2 == null) {
                optConfig2 = optConfig;
            }
            if (optConfig == optConfig2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("im_service_init_opt_repo", 0).erase("config");
                return;
            }
            StringWriter stringWriter = new StringWriter();
            OptConfigTypeAdapter optConfigTypeAdapter = OptConfigTypeAdapter.LIZ;
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            optConfigTypeAdapter.getClass();
            OptConfigTypeAdapter.LIZIZ(jsonWriter, optConfig2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("im_service_init_opt_repo", 0).storeString("config", stringWriter.toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.api.exp1.IMServiceInitOptAB", "u", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @JvmStatic
    public static final StrategyConfig LIZJ(OptConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Map<Integer, StrategyConfig> mapLJIIJ = config.LJIIJ();
        if (mapLJIIJ == null) {
            return null;
        }
        return mapLJIIJ.get(Integer.valueOf(LIZLLL(config.LJII())));
    }

    @JvmStatic
    public static final int LIZLLL(PortraitStrategyConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LIZIZ()) {
            try {
                C1760580vo5 c1760580vo5LJIILLIIL = PlatformAbility.LIZIZ.getPerfOpt().LJIILLIIL(config.LIZLLL(), config.LIZJ());
                if (c1760580vo5LJIILLIIL != null) {
                    return c1760580vo5LJIILLIIL.LIZ(0);
                }
                return config.LIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.i.co.api.exp1.IMServiceInitOptAB", "getUserPortraitValue", "java/lang/Throwable", ProfileManager.VERSION);
                return config.LIZ();
            }
        }
        return config.LIZ();
    }
}
