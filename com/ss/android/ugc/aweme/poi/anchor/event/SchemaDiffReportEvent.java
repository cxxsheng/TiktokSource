package com.ss.android.ugc.aweme.poi.anchor.event;

import X.AbstractC20793016Ib;

/* loaded from: classes38.dex */
public final class SchemaDiffReportEvent extends AbstractC20793016Ib<SchemaDiffReportEvent> {
    public final String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;

    public SchemaDiffReportEvent() {
        super("schema_report");
        this.LJIJJ = "life_publish_page";
        this.LJIJJLI = "";
        this.LJIL = "";
        this.LJJ = "";
        this.LJJI = "";
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        LIZLLL("location", this.LJIJJ);
        LIZLLL("business", this.LJIJJLI);
        LIZLLL("in_schema", this.LJIL);
        LIZLLL("out_schema", this.LJJ);
        LIZLLL("bcm_chain", this.LJJI);
    }
}
