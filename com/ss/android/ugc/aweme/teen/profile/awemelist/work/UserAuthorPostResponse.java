package com.ss.android.ugc.aweme.teen.profile.awemelist.work;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UserAuthorPostResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public List<? extends Aweme> awemeList;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    public final UserAuthorPostResponse copy(long j, int i, List<? extends Aweme> list, LogPbBean logPbBean) {
        return new UserAuthorPostResponse(j, i, list, logPbBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserAuthorPostResponse)) {
            return false;
        }
        UserAuthorPostResponse userAuthorPostResponse = (UserAuthorPostResponse) obj;
        return this.cursor == userAuthorPostResponse.cursor && this.hasMore == userAuthorPostResponse.hasMore && Intrinsics.areEqual(this.awemeList, userAuthorPostResponse.awemeList) && Intrinsics.areEqual(this.logPb, userAuthorPostResponse.logPb);
    }

    public int hashCode() {
        long j = this.cursor;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.hasMore) * 31;
        List<? extends Aweme> list = this.awemeList;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        LogPbBean logPbBean = this.logPb;
        return iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserAuthorPostResponse(cursor=");
        sb.append(this.cursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", awemeList=");
        sb.append(this.awemeList);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public UserAuthorPostResponse() {
        this(0L, 0, null, null);
    }

    public final void setAwemeListRequestId() {
        String imprId;
        LogPbBean logPbBean = this.logPb;
        String imprId2 = null;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        if (TextUtils.isEmpty(imprId)) {
            return;
        }
        LogPbBean logPbBean2 = this.logPb;
        if (logPbBean2 != null) {
            imprId2 = logPbBean2.getImprId();
        }
        List<? extends Aweme> list = this.awemeList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Aweme) it.next()).setRequestId(imprId2);
            }
        }
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public UserAuthorPostResponse(long j, int i, List<? extends Aweme> list, LogPbBean logPbBean) {
        this.cursor = j;
        this.hasMore = i;
        this.awemeList = list;
        this.logPb = logPbBean;
    }
}
