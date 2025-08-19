package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import X.C1167510gNW;
import X.InterfaceC1167540gNZ;
import X.InterfaceC1183860gnt;
import X.InterfaceC1331780keT;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchCommodityResponse extends BaseResponse implements ChunkReadingReportSensitive, InterfaceC1183860gnt, InterfaceC1331780keT, InterfaceC1167540gNZ {

    @SerializedName("page_data")
    public PageData a;

    @SerializedName("biz_data")
    public BizData b;

    @SerializedName("log_pb")
    public LogPbBean c;
    public transient ChunkReadingReport d;
    public String e = "";
    public BaseHttpRequestInfo<?> f;

    public final BizData LJJLIIIJLJLI() {
        return this.b;
    }

    public final PageData LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public final ChunkReadingReport getChunkReadingReport() {
        return this.d;
    }

    public final LogPbBean getLogPb() {
        return this.c;
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.e;
    }

    @Override // X.InterfaceC1167540gNZ
    public final BaseHttpRequestInfo<?> getRequestInfo() {
        return this.f;
    }

    @Override // X.InterfaceC1183860gnt
    public final boolean hasMore() {
        LoadMoreConfig loadMoreConfig;
        BizData bizData = this.b;
        if (bizData != null && (loadMoreConfig = bizData.getLoadMoreConfig()) != null) {
            return loadMoreConfig.getHasMore();
        }
        return false;
    }

    @Override // X.InterfaceC1167540gNZ
    public final C1167510gNW getRequestLog() {
        BaseHttpRequestInfo<?> baseHttpRequestInfo = this.f;
        if (baseHttpRequestInfo == null || baseHttpRequestInfo.requestLog == null) {
            return null;
        }
        try {
            return (C1167510gNW) InterfaceC1167540gNZ.LLZIL.fromJson(baseHttpRequestInfo.requestLog, C1167510gNW.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.api.v3.ECSearchCommodityResponse", "getRequestLog", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "ec_search_request_log");
            return null;
        }
    }

    @Override // X.InterfaceC1183860gnt
    public final int getListCount() {
        FeedLayer feedLayer;
        List<FeedSection> feedSections;
        PageData pageData = this.a;
        int i = 0;
        if (pageData != null && (feedLayer = pageData.getFeedLayer()) != null && (feedSections = feedLayer.getFeedSections()) != null) {
            Iterator<T> it = feedSections.iterator();
            while (it.hasNext()) {
                List<SearchAggregateCommodity> items = ((FeedSection) it.next()).getItems();
                if (items != null) {
                    Iterator<T> it2 = items.iterator();
                    while (it2.hasNext()) {
                        if (!((SearchAggregateCommodity) it2.next()).getIgnoreRank()) {
                            i++;
                        }
                    }
                }
            }
        }
        return i;
    }

    public final void LJJLIIJ(BizData bizData) {
        this.b = bizData;
    }

    public final void LJJLJ(PageData pageData) {
        this.a = pageData;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.c = logPbBean;
    }

    @Override // X.InterfaceC1167540gNZ
    public final void setRequestInfo(BaseHttpRequestInfo<?> baseHttpRequestInfo) {
        this.f = baseHttpRequestInfo;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        Intrinsics.checkNotNull(str);
        this.e = str;
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public final void setChunkReadingReport(ChunkReadingReport o) {
        Intrinsics.checkNotNullParameter(o, "o");
        this.d = o.copy();
    }
}
