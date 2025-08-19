package com.ss.android.ugc.aweme.teen.commonfeed.model;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DetailHotSpotModel extends BaseResponse {

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("hotspot_list")
    public List<TeenHotSpot> hotspotList;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("version")
    public String version;

    public final DetailHotSpotModel copy(List<Aweme> list, int i, String version, int i2, LogPbBean logPbBean, List<TeenHotSpot> list2) {
        Intrinsics.checkNotNullParameter(version, "version");
        return new DetailHotSpotModel(list, i, version, i2, logPbBean, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailHotSpotModel)) {
            return false;
        }
        DetailHotSpotModel detailHotSpotModel = (DetailHotSpotModel) obj;
        return Intrinsics.areEqual(this.awemeList, detailHotSpotModel.awemeList) && this.hasMore == detailHotSpotModel.hasMore && Intrinsics.areEqual(this.version, detailHotSpotModel.version) && this.cursor == detailHotSpotModel.cursor && Intrinsics.areEqual(this.logPb, detailHotSpotModel.logPb) && Intrinsics.areEqual(this.hotspotList, detailHotSpotModel.hotspotList);
    }

    public int hashCode() {
        List<Aweme> list = this.awemeList;
        int iHashCode = (((((((list == null ? 0 : list.hashCode()) * 31) + this.hasMore) * 31) + this.version.hashCode()) * 31) + this.cursor) * 31;
        LogPbBean logPbBean = this.logPb;
        int iHashCode2 = (iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        List<TeenHotSpot> list2 = this.hotspotList;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailHotSpotModel(awemeList=");
        sb.append(this.awemeList);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(", hotspotList=");
        sb.append(this.hotspotList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final List<TeenHotSpot> getHotspotList() {
        return this.hotspotList;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final String getVersion() {
        return this.version;
    }

    public DetailHotSpotModel() {
        this(null, 0, "", 0, null, null);
    }

    public final void setAwemeListRequestId() {
        String imprId;
        List<Aweme> list;
        String imprId2;
        LogPbBean logPbBean = this.logPb;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        if (!TextUtils.isEmpty(imprId) && (list = this.awemeList) != null) {
            for (Aweme aweme : list) {
                LogPbBean logPbBean2 = this.logPb;
                if (logPbBean2 != null) {
                    imprId2 = logPbBean2.getImprId();
                } else {
                    imprId2 = null;
                }
                aweme.setRequestId(imprId2);
            }
        }
    }

    public final void setAwemeList(List<Aweme> list) {
        this.awemeList = list;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public final void setHotspotList(List<TeenHotSpot> list) {
        this.hotspotList = list;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public DetailHotSpotModel(List<Aweme> list, int i, String version, int i2, LogPbBean logPbBean, List<TeenHotSpot> list2) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.awemeList = list;
        this.hasMore = i;
        this.version = version;
        this.cursor = i2;
        this.logPb = logPbBean;
        this.hotspotList = list2;
    }
}
