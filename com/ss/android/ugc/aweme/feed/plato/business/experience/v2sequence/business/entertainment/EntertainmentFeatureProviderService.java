package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.entertainment;

import X.AbstractC8318036r;
import X.C03NP;
import X.C03NQ;
import X.C03NS;
import X.C03NW;
import X.C874303Na;
import X.C874703Ne;
import X.C875103Ni;
import X.C876403Nv;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class EntertainmentFeatureProviderService implements LogLogicFeatures {
    public static volatile EntertainmentFeatureProviderService LIZIZ;

    public static EntertainmentFeatureProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (EntertainmentFeatureProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new EntertainmentFeatureProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures
    public final List<AbstractC8318036r> LIZ() {
        C875103Ni c875103Ni = C875103Ni.e;
        C876403Nv c876403Nv = C876403Nv.e;
        C03NS c03ns = C03NS.d;
        C874703Ne c874703Ne = C874703Ne.e;
        C03NP c03np = C03NP.e;
        C03NW c03nw = C03NW.e;
        C874303Na c874303Na = C874303Na.e;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C03NQ[]{C875103Ni.e, C876403Nv.e, C03NS.d, C874703Ne.e, C03NP.e, C03NW.e, C874303Na.e});
    }
}
