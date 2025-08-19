package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.operation;

import X.AbstractC1206410hOG;
import X.AbstractC878530YRs;
import X.C1208190hR8;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.operation.AiOperationRootModule;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiOperationCardFactory extends AbstractC878530YRs<C1208190hR8> {
    public static volatile AiOperationCardFactory LIZIZ;

    public static AiOperationCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (AiOperationCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AiOperationCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "105565";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractC1206410hOG<C1208190hR8>(cachalotContext, parent) { // from class: X.03ee
            public AiOperationRootModule o;

            @Override // X.AbstractC1206410hOG
            public final QUIModule LJJLIL() {
                if (this.o == null) {
                    this.o = new AiOperationRootModule(C1206370hOC.LIZ(getContext()));
                }
                AiOperationRootModule aiOperationRootModule = this.o;
                Intrinsics.checkNotNull(aiOperationRootModule);
                return aiOperationRootModule;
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
