package com.ss.android.ugc.aweme.longvideoplus.feed.utils.mob;

/* loaded from: classes28.dex */
public final class LvShowInfoEvent extends BaseInfoEvent {
    public int LJJJLIIL;
    public int LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public String LJJLI;

    public LvShowInfoEvent() {
        super("lvideo_info_show");
        this.LJJJLZIJ = "";
        this.LJJJZ = "";
        this.LJJL = "";
        this.LJJLI = "";
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        LIZLLL("enter_from", this.LJJJJZ);
        LIZLLL("previous_page", this.LJJJJZI);
        LIZLLL("is_cover_info", String.valueOf(this.LJJJLIIL));
        LIZLLL("is_highlight_info", String.valueOf(this.LJJJLL));
        LIZLLL("block_type", this.LJJJLZIJ);
        LIZLLL("ysz_cid", this.LJJJZ);
        LIZLLL("ysz_name", this.LJJL);
        LIZLLL("ysz_type", this.LJJLI);
    }
}
