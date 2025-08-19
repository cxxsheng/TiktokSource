package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.error;

import X.AbstractC1206410hOG;
import X.AbstractC878530YRs;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.error.AiErrorRootModule;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiErrorCardFactory extends AbstractC878530YRs<AiCardClientDataHolder> {
    public static volatile AiErrorCardFactory LIZIZ;

    public static AiErrorCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (AiErrorCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AiErrorCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "999665";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractC1206410hOG<AiCardClientDataHolder>(cachalotContext, parent) { // from class: X.03ea
            public AiErrorRootModule o;

            @Override // X.AbstractC1206410hOG
            public final QUIModule LJJLIL() {
                if (this.o == null) {
                    this.o = new AiErrorRootModule();
                }
                AiErrorRootModule aiErrorRootModule = this.o;
                Intrinsics.checkNotNull(aiErrorRootModule);
                return aiErrorRootModule;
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
