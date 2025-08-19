package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.operation;

import X.AbstractC1206410hOG;
import X.AbstractC878530YRs;
import X.C1208190hR8;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.operation.AiCanvasOperationRootModule;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiCanvasOperationCardFactory extends AbstractC878530YRs<C1208190hR8> {
    public static volatile AiCanvasOperationCardFactory LIZIZ;

    public static AiCanvasOperationCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (AiCanvasOperationCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AiCanvasOperationCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "918934";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractC1206410hOG<C1208190hR8>(cachalotContext, parent) { // from class: X.03eW
            public AiCanvasOperationRootModule o;

            @Override // X.AbstractC1206410hOG
            public final QUIModule LJJLIL() {
                if (this.o == null) {
                    this.o = new AiCanvasOperationRootModule();
                }
                AiCanvasOperationRootModule aiCanvasOperationRootModule = this.o;
                Intrinsics.checkNotNull(aiCanvasOperationRootModule);
                return aiCanvasOperationRootModule;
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
