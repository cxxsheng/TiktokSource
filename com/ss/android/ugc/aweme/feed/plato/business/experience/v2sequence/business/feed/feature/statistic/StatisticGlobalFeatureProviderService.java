package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.statistic;

import X.AbstractC8145030a;
import X.C03PU;
import X.C03PV;
import X.C03PW;
import X.C880103Pg;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes12.dex */
public final class StatisticGlobalFeatureProviderService implements GlobalFeatureProviderService {
    public static volatile StatisticGlobalFeatureProviderService LIZIZ;

    public static StatisticGlobalFeatureProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (StatisticGlobalFeatureProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new StatisticGlobalFeatureProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService
    public final Map<String, AbstractC8145030a> LIZ() {
        C880103Pg c880103Pg = C880103Pg.c;
        c880103Pg.getClass();
        C03PU c03pu = C03PU.c;
        c03pu.getClass();
        C03PV c03pv = C03PV.c;
        c03pv.getClass();
        C03PW c03pw = C03PW.c;
        c03pw.getClass();
        return MapsKt__MapsKt.mapOf(TuplesKt.to(C880103Pg.g, c880103Pg), TuplesKt.to(C03PU.d, c03pu), TuplesKt.to(C03PV.d, c03pv), TuplesKt.to(C03PW.d, c03pw));
    }
}
