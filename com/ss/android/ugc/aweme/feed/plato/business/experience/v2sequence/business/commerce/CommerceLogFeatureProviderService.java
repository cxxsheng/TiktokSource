package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.commerce;

import X.AbstractC8318036r;
import X.C804802yR;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes12.dex */
public final class CommerceLogFeatureProviderService implements LogLogicFeatures {
    public static volatile CommerceLogFeatureProviderService LIZJ;
    public final List<AbstractC8318036r> LIZIZ;

    public static CommerceLogFeatureProviderService LIZIZ() {
        if (LIZJ == null) {
            synchronized (CommerceLogFeatureProviderService.class) {
                if (LIZJ == null) {
                    LIZJ = new CommerceLogFeatureProviderService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures
    public final List<AbstractC8318036r> LIZ() {
        return this.LIZIZ;
    }

    public CommerceLogFeatureProviderService() {
        ArrayList arrayList = new ArrayList();
        Set<String> set = C804802yR.LIZ;
        arrayList.addAll(C804802yR.LIZIZ);
        this.LIZIZ = arrayList;
    }
}
