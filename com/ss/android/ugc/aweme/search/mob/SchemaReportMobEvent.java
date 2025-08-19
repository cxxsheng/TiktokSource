package com.ss.android.ugc.aweme.search.mob;

import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import java.util.HashMap;

/* loaded from: classes15.dex */
public final class SchemaReportMobEvent extends BaseMobEvent<SchemaReportMobEvent> {
    public String LJJIFFI;
    public final String LJJII;
    public HashMap<String, String> LJJIII;

    public SchemaReportMobEvent() {
        super("schema_report");
        this.LJJIFFI = "";
        this.LJJII = "search";
    }

    @Override // com.ss.android.ugc.aweme.search.mob.BaseMobEvent, X.AbstractC20793016Ib
    public final void LJIIJJI() {
        LIZLLL("location", this.LJJIFFI);
        LIZLLL("business", this.LJJII);
        SearchJson searchJson = SearchJson.LIZ;
        HashMap<String, String> map = this.LJJIII;
        searchJson.getClass();
        LIZLLL("out_schema", SearchJson.LJI(map));
    }
}
