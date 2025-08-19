package com.ss.android.ugc.aweme.feed.alien_card.template.component.ecomsearch.aliencard.videoquerylite;

import X.AbstractC1676830td0;
import X.InterfaceC1659530tB6;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EcomVideoQueryAlienCardLifeComponentLiteFactory implements IAlienCardComponentFactory {
    public static EcomVideoQueryAlienCardLifeComponentLiteFactory LIZJ() {
        return new EcomVideoQueryAlienCardLifeComponentLiteFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.VIDEO_QUERY_LITE;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        AlienCardTemplateManager.LIZ.getClass();
        return AlienCardTemplateManager.LJIL(feedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final AbstractC1676830td0 LIZIZ(final InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1676830td0(context) { // from class: X.02wX
            public final InterfaceC1659530tB6 b;

            public final InterfaceC1659530tB6 getContext() {
                return this.b;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
            }

            @Override // X.AbstractC1676830td0
            public Boolean filterCardOnRecommendRefreshWithIndex(Aweme aweme, Integer num) {
                if (SettingsManager.getInstance().getIntValue("enable_ecom_search_virtual_alien_card_words", 1) == 1 && aweme != null) {
                    return Boolean.valueOf(C1171310gTe.LIZ(aweme));
                }
                return super.filterCardOnRecommendRefreshWithIndex(aweme, num);
            }
        };
    }
}
