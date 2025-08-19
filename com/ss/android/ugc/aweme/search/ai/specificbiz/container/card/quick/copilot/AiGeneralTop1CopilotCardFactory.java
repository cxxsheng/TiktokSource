package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.copilot;

import X.AbstractC1206410hOG;
import X.AbstractC878530YRs;
import X.C1205460hMj;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.copilot.AiGeneralTop1CopilotRootModule;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiGeneralTop1CopilotCardFactory extends AbstractC878530YRs<AiGeneralTop1CopilotDataType> {
    public static volatile AiGeneralTop1CopilotCardFactory LIZIZ;

    public static AiGeneralTop1CopilotCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (AiGeneralTop1CopilotCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AiGeneralTop1CopilotCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "999664";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractC1206410hOG<C1205460hMj>(cachalotContext, parent) { // from class: X.03eb
            public AiGeneralTop1CopilotRootModule o;

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base.BaseAiWrapContentCard
            public final boolean LJJLIIIJLLLLLLLZ() {
                return false;
            }

            @Override // X.AbstractC1206410hOG
            public final QUIModule LJJLIL() {
                if (this.o == null) {
                    this.o = new AiGeneralTop1CopilotRootModule();
                }
                AiGeneralTop1CopilotRootModule aiGeneralTop1CopilotRootModule = this.o;
                Intrinsics.checkNotNull(aiGeneralTop1CopilotRootModule);
                return aiGeneralTop1CopilotRootModule;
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
