package com.ss.android.ugc.aweme.sticker.common.product;

import X.AbstractC20793016Ib;

/* loaded from: classes28.dex */
public final class ProductEntranceEvent extends AbstractC20793016Ib<ProductEntranceEvent> {
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;
    public Integer LJJII;
    public String LJJIII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public String LJJIIZ;

    public ProductEntranceEvent() {
        super("product_entrance_click");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        LIZLLL("EVENT_ORIGIN_FEATURE", "TEMAI");
        LIZLLL("ecom_entrance_form", "product_card");
        LIZLLL("enter_from", this.LJIJJ);
        LIZLLL("previous_page", this.LJIJJLI);
        LIZLLL("group_id", this.LJIL);
        LIZLLL("product_id", this.LJJ);
        LIZLLL("commodity_type", this.LJJI);
        LIZLLL("commodity_id", this.LJJIFFI);
        LIZLLL("follow_status", String.valueOf(this.LJJII));
        LIZLLL("author_id", this.LJJIII);
        LIZLLL("ecom_icon", this.LJJIIJ);
        LIZLLL("aweme_type", this.LJJIIJZLJL);
        LIZLLL("fast_type", this.LJJIIZ);
    }
}
