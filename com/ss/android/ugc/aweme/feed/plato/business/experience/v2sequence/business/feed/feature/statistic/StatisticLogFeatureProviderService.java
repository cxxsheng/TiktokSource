package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.statistic;

import X.AbstractC8318036r;
import X.C03PZ;
import X.C880003Pf;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class StatisticLogFeatureProviderService implements LogLogicFeatures {
    public static volatile StatisticLogFeatureProviderService LIZJ;
    public final List<AbstractC8318036r> LIZIZ;

    public static StatisticLogFeatureProviderService LIZIZ() {
        if (LIZJ == null) {
            synchronized (StatisticLogFeatureProviderService.class) {
                if (LIZJ == null) {
                    LIZJ = new StatisticLogFeatureProviderService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures
    public final List<AbstractC8318036r> LIZ() {
        return this.LIZIZ;
    }

    public StatisticLogFeatureProviderService() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C880003Pf.c);
        List<String> list = C03PZ.LIZ;
        arrayList.addAll(C03PZ.LIZJ);
        this.LIZIZ = arrayList;
    }
}
