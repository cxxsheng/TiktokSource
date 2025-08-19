package com.ss.android.ugc.aweme.choosemusic.bullet.mob;

import X.AbstractC20793016Ib;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;

/* loaded from: classes22.dex */
public final class SearchLynxCardLoadEvent extends AbstractC20793016Ib<SearchLynxCardLoadEvent> {
    public final DynamicPatch LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public int LJJ;

    public SearchLynxCardLoadEvent() {
        super("search_lynx_card_load");
        this.LJIJJ = null;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str = this.LJIJJLI;
        if (str != null) {
            LIZLLL("status", str);
        }
        String str2 = this.LJIL;
        if (str2 != null) {
            LIZLLL("url", str2);
        }
        LIZLLL("height", String.valueOf(this.LJJ));
        DynamicPatch dynamicPatch = this.LJIJJ;
        if (dynamicPatch != null) {
            String cardTypeName = dynamicPatch.getCardTypeName();
            if (cardTypeName == null) {
                cardTypeName = "";
            }
            LIZLLL("card_type_name", cardTypeName);
            LIZLLL("origin_type", String.valueOf(dynamicPatch.getOriginType()));
        }
    }
}
