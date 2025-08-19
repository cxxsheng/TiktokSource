package com.ss.android.ugc.aweme.ai.recreate;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BizData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiSearchRecreateResult implements Serializable {

    @SerializedName("append_data")
    public Map<String, List<Object>> appendData;

    @SerializedName("biz_data")
    public BizData bizData;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("page_data")
    public PageData pageData;

    @SerializedName("search_id")
    public String searchId;

    @SerializedName("update_card_data")
    public Object updateCardData;

    public final AiSearchRecreateResult copy(PageData pageData, String str, BizData bizData, LogPbBean logPbBean, Map<String, List<Object>> map, Object obj) {
        return new AiSearchRecreateResult(pageData, str, bizData, logPbBean, map, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiSearchRecreateResult)) {
            return false;
        }
        AiSearchRecreateResult aiSearchRecreateResult = (AiSearchRecreateResult) obj;
        return Intrinsics.areEqual(this.pageData, aiSearchRecreateResult.pageData) && Intrinsics.areEqual(this.searchId, aiSearchRecreateResult.searchId) && Intrinsics.areEqual(this.bizData, aiSearchRecreateResult.bizData) && Intrinsics.areEqual(this.logPb, aiSearchRecreateResult.logPb) && Intrinsics.areEqual(this.appendData, aiSearchRecreateResult.appendData) && Intrinsics.areEqual(this.updateCardData, aiSearchRecreateResult.updateCardData);
    }

    public int hashCode() {
        PageData pageData = this.pageData;
        int iHashCode = (pageData == null ? 0 : pageData.hashCode()) * 31;
        String str = this.searchId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        BizData bizData = this.bizData;
        int iHashCode3 = (iHashCode2 + (bizData == null ? 0 : bizData.hashCode())) * 31;
        LogPbBean logPbBean = this.logPb;
        int iHashCode4 = (iHashCode3 + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        Map<String, List<Object>> map = this.appendData;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Object obj = this.updateCardData;
        return iHashCode5 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiSearchRecreateResult(pageData=");
        sb.append(this.pageData);
        sb.append(", searchId=");
        sb.append(this.searchId);
        sb.append(", bizData=");
        sb.append(this.bizData);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(", appendData=");
        sb.append(this.appendData);
        sb.append(", updateCardData=");
        sb.append(this.updateCardData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<Object>> getAppendData() {
        return this.appendData;
    }

    public final BizData getBizData() {
        return this.bizData;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final PageData getPageData() {
        return this.pageData;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final Object getUpdateCardData() {
        return this.updateCardData;
    }

    public AiSearchRecreateResult() {
        this(null, null, null, null, null, null);
    }

    public final void setAppendData(Map<String, List<Object>> map) {
        this.appendData = map;
    }

    public final void setBizData(BizData bizData) {
        this.bizData = bizData;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setPageData(PageData pageData) {
        this.pageData = pageData;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setUpdateCardData(Object obj) {
        this.updateCardData = obj;
    }

    public AiSearchRecreateResult(PageData pageData, String str, BizData bizData, LogPbBean logPbBean, Map<String, List<Object>> map, Object obj) {
        this.pageData = pageData;
        this.searchId = str;
        this.bizData = bizData;
        this.logPb = logPbBean;
        this.appendData = map;
        this.updateCardData = obj;
    }
}
