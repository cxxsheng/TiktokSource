package com.ss.android.ugc.aweme.discover.mixfeed;

import X.C1IR8;
import X.C898520Z6p;
import X.C898540Z6r;
import X.InterfaceC1183860gnt;
import X.InterfaceC1290090jZE;
import X.InterfaceC19877412jB;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.ActivityTag;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import com.ss.android.ugc.single.idl_minifier.IdlIdentifiable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes15.dex */
public class SearchMixFeedList extends SearchApiResult implements InterfaceC1290090jZE, IdlIdentifiable, ChunkReadingReportSensitive, InterfaceC19877412jB, InterfaceC1183860gnt, C1IR8 {

    @SerializedName("cursor")
    public int a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("data")
    public List<SearchMixFeed> c;

    @SerializedName("tab_hide")
    public long d;

    @SerializedName("stream_tag")
    public Map<String, Object> e;

    @SerializedName("sati_param_for_pitaya")
    public JsonObject f;

    @SerializedName("chunk_ver")
    public int g;

    @SerializedName("ops")
    public List<Object> h;

    @SerializedName("backtrace")
    public String i = "";

    @SerializedName("ack")
    public int j = -2;

    @SerializedName("result_status")
    public int k;

    @SerializedName("is_brief")
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("activity_tag")
    public ActivityTag f9417m;
    public transient ChunkReadingReport n;

    @SerializedName("patch")
    public C898520Z6p o;

    @Override // X.InterfaceC19877412jB
    public final void LJIJJLI(C898540Z6r c898540Z6r) {
    }

    @Override // com.ss.android.ugc.single.idl_minifier.IdlIdentifiable
    public final String getIdlIdentifier() {
        return null;
    }

    @Override // com.ss.android.ugc.single.idl_minifier.IdlIdentifiable
    public final void setIdlIdentifier(String str) {
    }

    @Override // X.InterfaceC1290090jZE
    public final void setJsonData(String str) {
    }

    @Override // X.C1IR8
    public final void setReceivedTimeStamp(long j) {
    }

    @Override // X.C1IR8
    public final int ack() {
        return this.j;
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public final ChunkReadingReport getChunkReadingReport() {
        return this.n;
    }

    public final int getCursor() {
        return this.a;
    }

    public final List<SearchMixFeed> getItems() {
        return this.c;
    }

    @Override // X.InterfaceC1183860gnt
    public final boolean hasMore() {
        return this.b;
    }

    @Override // X.C1IR8
    public final int resultStatus() {
        return this.k;
    }

    public final String LJJLJLI() {
        JsonObject jsonObject = this.f;
        if (jsonObject != null) {
            return jsonObject.toString();
        }
        return "";
    }

    @Override // X.InterfaceC1183860gnt
    public final int getListCount() {
        List<SearchMixFeed> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // X.C1IR8
    public final int size() {
        List<SearchMixFeed> list = this.c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final void setCursor(int i) {
        this.a = i;
    }

    public final void setHasMore(boolean z) {
        this.b = z;
    }

    public final void setItems(List<SearchMixFeed> list) {
        this.c = list;
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public final void setChunkReadingReport(ChunkReadingReport chunkReadingReport) {
        this.n = chunkReadingReport.copy();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.SearchApiResult, X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        super.setRequestId(str);
        List<SearchMixFeed> list = this.c;
        if (list != null) {
            Iterator<SearchMixFeed> it = list.iterator();
            while (it.hasNext()) {
                it.next().setRequestId(str);
            }
        }
    }
}
