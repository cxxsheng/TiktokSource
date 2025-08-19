package com.ss.android.ugc.aweme.c2page.impl.service;

import X.C03QV;
import X.C03R9;
import X.C879303Oy;
import com.ss.android.ugc.aweme.c2page.api.IC2SearchMiddlePageTraitService;
import com.ss.android.ugc.aweme.c2page.impl.trait.collector.C2SearchMiddlePageTraitCollector;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming;
import com.ss.android.ugc.aweme.search.abtest.experiment.C2SearchTraitSequenceExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class C2SearchMiddlePageTraitServiceImpl implements IC2SearchMiddlePageTraitService {
    public static volatile C2SearchMiddlePageTraitServiceImpl LIZIZ;
    public final C03R9 LIZ = new C03R9();

    public static C2SearchMiddlePageTraitServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (C2SearchMiddlePageTraitServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2SearchMiddlePageTraitServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2SearchMiddlePageTraitService
    public final void LIZIZ(String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        C03R9 c03r9 = this.LIZ;
        c03r9.getClass();
        PacKTiming.LIZJ(c03r9.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2SearchMiddlePageTraitService
    public final void LIZ(final Aweme aweme) {
        Integer numLIZIZ;
        C879303Oy c879303Oy = C2SearchMiddlePageTraitCollector.LIZ;
        if (aweme != null && !aweme.isLive() && (numLIZIZ = ((C03QV) C2SearchTraitSequenceExp.LIZIZ.getValue()).LIZIZ()) != null && numLIZIZ.intValue() == 1) {
            SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Ox
                public CallbackRunnable _d_p;
                public final /* synthetic */ String a = "search_middle_page";

                @Override // java.lang.Runnable
                public final void run() {
                    C879303Oy c879303Oy2 = C2SearchMiddlePageTraitCollector.LIZ;
                    List<C879103Ow> list = (List) C2SearchMiddlePageTraitCollector.LIZIZ.getValue();
                    String tab = this.a;
                    Aweme aweme2 = aweme;
                    for (C879103Ow c879103Ow : list) {
                        c879103Ow.getClass();
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        Intrinsics.checkNotNullParameter(aweme2, "aweme");
                        c879103Ow.c.LIZJ = aweme2.getAid();
                        c879103Ow.c.LIZIZ = tab;
                        Object objLIZIZ = c879103Ow.b.LIZIZ(aweme2, tab);
                        if (objLIZIZ != null) {
                            c879103Ow.a.LIZ(objLIZIZ);
                        }
                    }
                }
            });
        }
    }
}
