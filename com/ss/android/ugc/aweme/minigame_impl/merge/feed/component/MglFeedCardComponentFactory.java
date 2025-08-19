package com.ss.android.ugc.aweme.minigame_impl.merge.feed.component;

import X.AbstractC1674240tYp;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory;

/* loaded from: classes12.dex */
public final class MglFeedCardComponentFactory extends AbsAlienCardFactory {
    public static MglFeedCardComponentFactory LJJ() {
        return new MglFeedCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final void LJIIZILJ() {
    }

    @Override // X.InterfaceC1677240tdf
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.MINIGAME;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final AbstractC1674240tYp LJIILLIIL() {
        return new MglFeedCardTemplateCallback();
    }
}
