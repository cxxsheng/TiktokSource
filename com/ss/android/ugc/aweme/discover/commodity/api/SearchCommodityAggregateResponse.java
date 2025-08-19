package com.ss.android.ugc.aweme.discover.commodity.api;

import X.InterfaceC1183860gnt;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.GoodsCardFrameStruct;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.pushtimecard.PushTimeLynxFeedOutData;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCommodityAggregateResponse extends SearchApiResult implements InterfaceC1183860gnt, ChunkReadingReportSensitive {

    @SerializedName("items")
    public List<SearchAggregateCommodity> a;

    @SerializedName("action_report_cfg")
    public ActionReportConfig b;

    @SerializedName("marketing_component_container")
    public MarketingComponent c;

    @SerializedName("suspension_items_section")
    public SuspensionItemsSection d;

    @SerializedName("jump_to_page_config")
    public JumpToPageConfig e;

    @SerializedName("has_more")
    public boolean f;

    @SerializedName("cursor")
    public int g;

    @SerializedName("ecom_search_pass_through")
    public String h;

    @SerializedName("ecom_search_all_pass_through")
    public String i;

    @SerializedName("result_type")
    public int j = 1;

    @SerializedName("push_time_feed_out_lynx_items")
    public List<PushTimeLynxFeedOutData> k;

    @SerializedName("real_time_push_on_card_items")
    public List<Object> l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("kiwi_info")
    public KiwiStruct f9357m;

    @SerializedName("aladdin_info")
    public AladdinStruct n;

    @SerializedName("search_background_config_override")
    public SearchBackgroundConfig o;

    @SerializedName("chunk_info")
    public ChunkInfo p;

    @SerializedName("instant_info")
    public InstantInfo q;

    @SerializedName("address_component")
    public AddressComponent r;
    public transient ChunkReadingReport s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("goods_card_frame_struct")
    public GoodsCardFrameStruct f9358t;
    public LogPbBean u;

    public final ActionReportConfig LJJLJLI() {
        return this.b;
    }

    public final AddressComponent LJJLL() {
        return this.r;
    }

    public final ChunkInfo LJJZ() {
        return this.p;
    }

    public final String LJJZZI() {
        return this.i;
    }

    public final String LJJZZIII() {
        return this.h;
    }

    public final GoodsCardFrameStruct LJLI() {
        return this.f9358t;
    }

    public final JumpToPageConfig LJLIIL() {
        return this.e;
    }

    public final MarketingComponent LJLILLLLZI() {
        return this.c;
    }

    public final SuspensionItemsSection LJLJJI() {
        return this.d;
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public final ChunkReadingReport getChunkReadingReport() {
        return this.s;
    }

    public final int getCursor() {
        return this.g;
    }

    public final boolean getHasMore() {
        return this.f;
    }

    public final InstantInfo getInstantInfo() {
        return this.q;
    }

    public final List<SearchAggregateCommodity> getItems() {
        return this.a;
    }

    public final List<PushTimeLynxFeedOutData> getPushTimeLynxFeedOutData() {
        return this.k;
    }

    public final List<Object> getRealTimePushOnCardItems() {
        return this.l;
    }

    @Override // X.InterfaceC1183860gnt
    public final boolean hasMore() {
        return this.f;
    }

    public final KiwiStruct LJLIL() {
        KiwiStruct kiwiStructAsKiwiStruct;
        AladdinStruct aladdinStruct = this.n;
        if (aladdinStruct == null || (kiwiStructAsKiwiStruct = aladdinStruct.asKiwiStruct()) == null) {
            return this.f9357m;
        }
        return kiwiStructAsKiwiStruct;
    }

    @Override // X.InterfaceC1183860gnt
    public final int getListCount() {
        List<SearchAggregateCommodity> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.SearchApiResult, com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public SearchBackgroundConfig getSearchBackgroundConfig() {
        SearchBackgroundConfig searchBackgroundConfig = this.o;
        if (searchBackgroundConfig != null) {
            searchBackgroundConfig.setRegressionConfig(super.getSearchBackgroundConfig());
            return searchBackgroundConfig;
        }
        return super.getSearchBackgroundConfig();
    }

    public final void LJLJJL(ActionReportConfig actionReportConfig) {
        this.b = actionReportConfig;
    }

    public final void LJLJJLL(AladdinStruct aladdinStruct) {
        this.n = aladdinStruct;
    }

    public final void LJLJL(ChunkInfo chunkInfo) {
        this.p = chunkInfo;
    }

    public final void LJLJLJ(String str) {
        this.i = str;
    }

    public final void LJLJLLL(String str) {
        this.h = str;
    }

    public final void LJLL(GoodsCardFrameStruct goodsCardFrameStruct) {
        this.f9358t = goodsCardFrameStruct;
    }

    public final void LJLLI(InstantInfo instantInfo) {
        this.q = instantInfo;
    }

    public final void LJLLILLLL(JumpToPageConfig jumpToPageConfig) {
        this.e = jumpToPageConfig;
    }

    public final void LJLLJ(KiwiStruct kiwiStruct) {
        this.f9357m = kiwiStruct;
    }

    public final void LJLLL(MarketingComponent marketingComponent) {
        this.c = marketingComponent;
    }

    public final void LJLLLL(SearchBackgroundConfig searchBackgroundConfig) {
        this.o = searchBackgroundConfig;
    }

    public final void LJLLLLLL(SuspensionItemsSection suspensionItemsSection) {
        this.d = suspensionItemsSection;
    }

    public final void setCursor(int i) {
        this.g = i;
    }

    public final void setHasMore(boolean z) {
        this.f = z;
    }

    public final void setItems(List<SearchAggregateCommodity> list) {
        this.a = list;
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public final void setChunkReadingReport(ChunkReadingReport o) {
        Intrinsics.checkNotNullParameter(o, "o");
        this.s = o.copy();
    }
}
