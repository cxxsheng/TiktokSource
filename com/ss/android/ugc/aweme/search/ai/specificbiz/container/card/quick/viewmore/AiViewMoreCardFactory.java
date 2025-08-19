package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.viewmore;

import X.AbstractC1206410hOG;
import X.AbstractC878530YRs;
import X.C957403hx;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.viewmore.AiViewMoreRootModule;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiViewMoreCardFactory extends AbstractC878530YRs<C957403hx> {
    public static volatile AiViewMoreCardFactory LIZJ;
    public final String LIZIZ = "999553";

    public static AiViewMoreCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (AiViewMoreCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new AiViewMoreCardFactory();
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
        return new AbstractC1206410hOG<C957403hx>(cachalotContext, parent) { // from class: X.03eX
            public AiViewMoreRootModule o;

            @Override // X.AbstractC1206410hOG
            public final QUIModule LJJLIL() {
                if (this.o == null) {
                    this.o = new AiViewMoreRootModule();
                }
                AiViewMoreRootModule aiViewMoreRootModule = this.o;
                Intrinsics.checkNotNull(aiViewMoreRootModule);
                return aiViewMoreRootModule;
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
