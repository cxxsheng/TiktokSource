package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C1023480cdD;
import X.C1023840cdn;
import X.C1025110cfq;
import X.InterfaceC1023790cdi;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes17.dex */
public final class FTRecommendComp extends FamiliarAbsComp {
    public final FTFeedCRUDScene o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FTRecommendComp";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FTRecommendComp(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.o = FTFeedCRUDScene.FAMILIAR_COMP_OP_RECOMMEND;
    }

    @Subscribe
    public final void onFamiliarRecommendRelationChangeEvent(C1023840cdn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZIZ) {
            if (FTFeedOptExp.LIZ()) {
                C1023480cdD c1023480cdDLJLIL = LJLIL();
                if (c1023480cdDLJLIL != null) {
                    c1023480cdDLJLIL.Nf0(event.LIZJ, this.o);
                    return;
                }
                return;
            }
            InterfaceC1023790cdi interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ();
            if (interfaceC1023790cdiLIZJ == null) {
                return;
            }
            interfaceC1023790cdiLIZJ.Nf0(event.LIZJ, this.o);
        }
    }
}
