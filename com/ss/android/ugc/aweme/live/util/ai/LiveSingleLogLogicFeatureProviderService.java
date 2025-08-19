package com.ss.android.ugc.aweme.live.util.ai;

import X.AbstractC8318036r;
import X.C880403Pj;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class LiveSingleLogLogicFeatureProviderService implements LogLogicFeatures {
    public static volatile LiveSingleLogLogicFeatureProviderService LIZJ;
    public final List<AbstractC8318036r> LIZIZ;

    public static LiveSingleLogLogicFeatureProviderService LIZIZ() {
        if (LIZJ == null) {
            synchronized (LiveSingleLogLogicFeatureProviderService.class) {
                if (LIZJ == null) {
                    LIZJ = new LiveSingleLogLogicFeatureProviderService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures
    public final List<AbstractC8318036r> LIZ() {
        return this.LIZIZ;
    }

    public LiveSingleLogLogicFeatureProviderService() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C880403Pj.c);
        this.LIZIZ = arrayList;
    }
}
