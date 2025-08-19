package com.ss.android.ugc.aweme.following.qa;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes28.dex */
public final class QuestionAnswerDetailResponse extends BaseResponse {

    @SerializedName("item_list")
    public List<? extends Aweme> awemeList;

    @SerializedName("extra_data")
    public String extraData;

    @SerializedName("is_collected_by_viewer")
    public int hasCollected = -1;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("offset")
    public long offset;

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final String getExtraData() {
        return this.extraData;
    }

    public final int getHasCollected() {
        return this.hasCollected;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public final void setExtraData(String str) {
        this.extraData = str;
    }

    public final void setHasCollected(int i) {
        this.hasCollected = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setOffset(long j) {
        this.offset = j;
    }
}
