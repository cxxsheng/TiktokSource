package com.ss.android.ugc.aweme.res;

import X.C1528750pmA;
import X.C1532120prb;
import X.C1532150pre;
import com.bytedance.forest.Forest;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ForestConfigSeriveImpl implements IForestConfigService {
    public static volatile ForestConfigSeriveImpl LIZ;

    public static ForestConfigSeriveImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (ForestConfigSeriveImpl.class) {
                if (LIZ == null) {
                    LIZ = new ForestConfigSeriveImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.res.IForestConfigService
    public final Forest LIZIZ() {
        return C1528750pmA.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.res.IForestConfigService
    public final void getGeckoHost() {
        C1532150pre.LJ.getClass();
        String str = C1532120prb.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.res.IForestConfigService
    public final String getGeckoAccessKey() {
        String strLIZ = C1532150pre.LJ.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
        return strLIZ;
    }

    public static IForestConfigService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IForestConfigService.class, false);
        if (serviceFromMap != null) {
            return (IForestConfigService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.res.IForestConfigService
    public final String LIZ() {
        if (C1532150pre.LJII()) {
            if (Intrinsics.areEqual("boe", GeckoUtils.getGeckoXDeployment())) {
                return "https://tosv-boe.byted.org/obj/gecko-internal/";
            }
            return "https://tosv.byted.org/obj/gecko-internal/";
        }
        return "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/";
    }
}
