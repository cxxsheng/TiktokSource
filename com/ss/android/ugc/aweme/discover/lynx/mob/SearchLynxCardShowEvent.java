package com.ss.android.ugc.aweme.discover.lynx.mob;

import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;

/* loaded from: classes15.dex */
public final class SearchLynxCardShowEvent extends BaseCardShowEvent<SearchLynxCardShowEvent> {
    public final DynamicPatch LJIL;

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        DynamicPatch dynamicPatch = this.LJIL;
        if (dynamicPatch != null) {
            LIZLLL("card_type_name", dynamicPatch.getCardTypeName());
            LIZLLL("origin_type", String.valueOf(dynamicPatch.getOriginType()));
        }
    }

    public SearchLynxCardShowEvent(DynamicPatch dynamicPatch) {
        this.LJIL = dynamicPatch;
    }
}
