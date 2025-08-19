package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video;

import X.AbstractC1206410hOG;
import X.AbstractC878530YRs;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.AiVideoRootModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.data.AiVideoCardInfo;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiVideoQuickCardFactory extends AbstractC878530YRs<AiVideoCardInfo> {
    public static volatile AiVideoQuickCardFactory LIZJ;
    public final String LIZIZ = "999551";

    public static AiVideoQuickCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (AiVideoQuickCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new AiVideoQuickCardFactory();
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
        return new AbstractC1206410hOG<AiVideoCardInfo>(cachalotContext, parent) { // from class: X.03eZ
            @Override // X.AbstractC1206410hOG
            public final QUIModule LJJLIL() {
                return new AiVideoRootModule();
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
