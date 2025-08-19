package com.ss.android.ugc.aweme.im.sdk.feed.greet;

import X.AbstractC1676830td0;
import X.C786402vT;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class IMGreetCardComponentFactory implements IAlienCardComponentFactory {
    public static IMGreetCardComponentFactory LIZJ() {
        return new IMGreetCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.IM_GREET_CARD;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final AbstractC1676830td0 LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new IMGreetCardComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (C786402vT.LIZ()) {
            AlienCardTemplateManager.LIZ.getClass();
            if (AlienCardTemplateManager.LJIL(feedParam)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
