package com.ss.android.ugc.aweme.o.oplayer.util;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.ResolutionSelectExperiment;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.session.SessionManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class OVideoResolutionUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(712));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(714));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(713));
    public static ManualResolution LIZLLL;

    public static void LIZ() {
        if (!ResolutionSelectExperiment.LIZJ()) {
            return;
        }
        SessionManager.LJJIIZ.LJJIZ(ManualResolution.Manual_Auto);
    }

    public static ManualResolution LIZIZ() {
        ManualResolution manualResolutionFromStr;
        if (!ResolutionSelectExperiment.LIZJ()) {
            return null;
        }
        ManualResolution manualResolution = LIZLLL;
        if (manualResolution != null) {
            return manualResolution;
        }
        if (ResolutionSelectExperiment.LIZ().LJ() <= 0) {
            return LIZLLL;
        }
        LIZLLL = ManualResolution.Manual_Auto;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("last_manual_resolution_repo", 1);
        String string = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString("last_manual_resolution", "");
        if (string == null || string.length() == 0 || ManualResolution.Manual_Undefine == (manualResolutionFromStr = ManualResolution.fromStr(string))) {
            return null;
        }
        if (System.currentTimeMillis() - kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("last_manual_resolution_time", 0L) > ResolutionSelectExperiment.LIZ().LJ() * 86400000) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.erase("last_manual_resolution");
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.erase("last_manual_resolution_time");
            return null;
        }
        LIZLLL = manualResolutionFromStr;
        return manualResolutionFromStr;
    }

    public static int LIZLLL(ManualResolution resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        Integer num = (Integer) ((Map) LIZJ.getValue()).get(resolution);
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public static String LIZJ(ManualResolution resolution) {
        Map map;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        if (!ResolutionSelectExperiment.LIZJ()) {
            return "智能";
        }
        if (ResolutionSelectExperiment.LIZ().LJFF()) {
            map = (Map) LIZ.getValue();
        } else {
            map = (Map) LIZIZ.getValue();
        }
        String str = (String) map.get(resolution);
        if (str == null) {
            return "智能";
        }
        return str;
    }

    public static void LJ(ManualResolution manualResolution) {
        String string;
        if (ResolutionSelectExperiment.LIZJ() && manualResolution != null && (string = manualResolution.toString()) != null && string.length() != 0) {
            LIZLLL = manualResolution;
            SessionManager.LJJIIZ.LJJIZ(LIZLLL);
            if (ResolutionSelectExperiment.LIZ().LJ() <= 0) {
                return;
            }
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("last_manual_resolution_repo", 1);
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("last_manual_resolution", string);
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("last_manual_resolution_time", System.currentTimeMillis());
        }
    }

    public static void LJFF(String str, boolean z) {
        if (!ResolutionSelectExperiment.LIZJ()) {
            return;
        }
        if (z) {
            if (!ResolutionSelectExperiment.LIZLLL(str)) {
                return;
            }
        } else if (!ResolutionSelectExperiment.LJ(str)) {
            return;
        }
        SessionManager.LJJIIZ.LJJIZ(LIZIZ());
    }
}
