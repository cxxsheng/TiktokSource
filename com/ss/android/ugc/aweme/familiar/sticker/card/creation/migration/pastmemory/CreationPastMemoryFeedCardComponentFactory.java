package com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.pastmemory;

import X.AbstractC1676830td0;
import X.C8194031x;
import X.C8400039v;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CreationPastMemoryFeedCardComponentFactory extends C8194031x implements IAlienCardComponentFactory {
    public static CreationPastMemoryFeedCardComponentFactory LIZJ() {
        return new CreationPastMemoryFeedCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.CREATION_PAST_MEMORY;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return C8400039v.LIZIZ(feedParam, true);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final AbstractC1676830td0 LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CreationPastMemoryFeedCardComponent(context, BusinessIdModel.CREATION_PAST_MEMORY.getBusinessId());
    }
}
