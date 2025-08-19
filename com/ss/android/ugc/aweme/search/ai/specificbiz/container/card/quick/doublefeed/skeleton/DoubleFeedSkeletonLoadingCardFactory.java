package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.skeleton;

import X.AbstractC1206410hOG;
import X.AbstractC878530YRs;
import X.C778402uB;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.skeleton.DoubleFeedSkeletonRootModule;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class DoubleFeedSkeletonLoadingCardFactory extends AbstractC878530YRs<C778402uB> {
    public static volatile DoubleFeedSkeletonLoadingCardFactory LIZJ;
    public final String LIZIZ = "504403";

    public static DoubleFeedSkeletonLoadingCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (DoubleFeedSkeletonLoadingCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new DoubleFeedSkeletonLoadingCardFactory();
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
        return new AbstractC1206410hOG<C778402uB>(cachalotContext, parent) { // from class: X.03ec
            @Override // X.AbstractC1206410hOG
            public final QUIModule LJJLIL() {
                return new DoubleFeedSkeletonRootModule();
            }

            @Override // X.AbstractC893690Yuy
            public final void LJJLIIIIJ(UiInfo it) {
                Intrinsics.checkNotNullParameter(it, "it");
                getView().setBackgroundResource(0);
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
