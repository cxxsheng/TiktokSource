package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import X.AbstractC1676830td0;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedDirectPlayCardComponentFactory implements IAlienCardComponentFactory {
    public static FeedDirectPlayCardComponentFactory LIZJ() {
        return new FeedDirectPlayCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.FEED_MINIGAME;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final AbstractC1676830td0 LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FeedDirectPlayCardComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        AlienCardTemplateManager.LIZ.getClass();
        if ((AlienCardTemplateManager.LJIL(feedParam) || Intrinsics.areEqual(feedParam.getEventType(), DetailFeedScene.MINIGAME_FEED_GAME.getValue())) && Intrinsics.areEqual(FeedDirectPlayGameConfig.LIZ().LIZJ(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }
}
