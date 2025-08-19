package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.commenttab;

import X.AbstractC1206410hOG;
import X.AbstractC878530YRs;
import X.C1209980hU1;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.commenttab.AiEntityEvaluationTabRootModule;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiEntityEvaluationTabCardFactory extends AbstractC878530YRs<C1209980hU1> {
    public static volatile AiEntityEvaluationTabCardFactory LIZJ;
    public final String LIZIZ = "900628";

    public static AiEntityEvaluationTabCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (AiEntityEvaluationTabCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new AiEntityEvaluationTabCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractC1206410hOG<C1209980hU1>(cachalotContext, parent) { // from class: X.03eV
            public AiEntityEvaluationTabRootModule o;

            @Override // X.AbstractC1206410hOG
            public final QUIModule LJJLIL() {
                if (this.o == null) {
                    this.o = new AiEntityEvaluationTabRootModule();
                }
                AiEntityEvaluationTabRootModule aiEntityEvaluationTabRootModule = this.o;
                Intrinsics.checkNotNull(aiEntityEvaluationTabRootModule);
                return aiEntityEvaluationTabRootModule;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext, parent);
                Intrinsics.checkNotNullParameter(cachalotContext, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
            }
        };
    }
}
