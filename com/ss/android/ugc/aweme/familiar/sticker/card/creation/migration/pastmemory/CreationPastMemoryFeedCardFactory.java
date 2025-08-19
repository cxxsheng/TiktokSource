package com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.pastmemory;

import X.AbstractC1674240tYp;
import X.C8401039w;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class CreationPastMemoryFeedCardFactory extends AbsAlienCardFactory {
    public static CreationPastMemoryFeedCardFactory LJJ() {
        return new CreationPastMemoryFeedCardFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final void LJIIZILJ() {
    }

    @Override // X.InterfaceC1677240tdf
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.CREATION_PAST_MEMORY;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final AbstractC1674240tYp LJIILLIIL() {
        return new C8401039w(BusinessIdModel.CREATION_PAST_MEMORY.getBusinessId());
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final Map LJIJI(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        String eventType;
        FeedParam feedParamP;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Integer numValueOf = null;
        if (interfaceC1659530tB6 == null || (feedParamP = interfaceC1659530tB6.getFeedParamP()) == null || (eventType = feedParamP.getEventType()) == null) {
            eventType = "";
        }
        map2.put("enter_from", eventType);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getFeedFetchCount());
        }
        map2.put("current_feed_count", String.valueOf(numValueOf));
        map.put("creation_card_context", map2);
        return map;
    }
}
