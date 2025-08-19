package com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes45.dex */
public final class TeenRecommendAuthorResp extends BaseResponse {

    @SerializedName("author_list")
    public ArrayList<TeenRecommendAuthorAndWorks> authorList;

    @SerializedName("has_more")
    public int hasMore = 1;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    public final ArrayList<TeenRecommendAuthorAndWorks> getAuthorList() {
        return this.authorList;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final void setUserListRequestId() {
        String imprId;
        LogPbBean logPbBean = this.logPb;
        String imprId2 = null;
        if (logPbBean != null && (imprId = logPbBean.getImprId()) != null && imprId.length() != 0) {
            LogPbBean logPbBean2 = this.logPb;
            if (logPbBean2 != null) {
                imprId2 = logPbBean2.getImprId();
            }
            ArrayList<TeenRecommendAuthorAndWorks> arrayList = this.authorList;
            if (arrayList != null) {
                Iterator<TeenRecommendAuthorAndWorks> it = arrayList.iterator();
                while (it.hasNext()) {
                    User author = it.next().getAuthor();
                    if (author != null) {
                        author.setRequestId(imprId2);
                    }
                }
            }
        }
    }

    public final void setAuthorList(ArrayList<TeenRecommendAuthorAndWorks> arrayList) {
        this.authorList = arrayList;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }
}
