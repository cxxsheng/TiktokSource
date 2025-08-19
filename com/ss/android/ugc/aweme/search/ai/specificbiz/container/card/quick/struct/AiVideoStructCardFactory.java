package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.struct;

import X.AbstractC1206410hOG;
import X.AbstractC878530YRs;
import X.C778602uD;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.struct.AiVideoStructRootModule;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiVideoStructCardFactory extends AbstractC878530YRs<C778602uD> {
    public static volatile AiVideoStructCardFactory LIZIZ;

    public static AiVideoStructCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (AiVideoStructCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AiVideoStructCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "999550";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractC1206410hOG<C778602uD>(cachalotContext, parent) { // from class: X.03ef
            @Override // X.AbstractC1206410hOG
            public final QUIModule LJJLIL() {
                return new AiVideoStructRootModule(C1206370hOC.LIZ(getContext()));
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
