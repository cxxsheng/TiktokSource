package com.ss.android.ugc.aweme.following.recent;

import X.C414640G7n;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class OftenWatchUserAwemeResponse extends BaseResponse {

    @SerializedName("data")
    public final List<C414640G7n> a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String b;

    @SerializedName("empty_title")
    public final String c;

    @SerializedName("log_pb")
    public final LogPbBean d;

    @SerializedName("unwatched_count")
    public final int e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OftenWatchUserAwemeResponse)) {
            return false;
        }
        OftenWatchUserAwemeResponse oftenWatchUserAwemeResponse = (OftenWatchUserAwemeResponse) obj;
        return Intrinsics.areEqual(this.a, oftenWatchUserAwemeResponse.a) && Intrinsics.areEqual(this.b, oftenWatchUserAwemeResponse.b) && Intrinsics.areEqual(this.c, oftenWatchUserAwemeResponse.c) && Intrinsics.areEqual(this.d, oftenWatchUserAwemeResponse.d) && this.e == oftenWatchUserAwemeResponse.e;
    }

    public final int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        LogPbBean logPbBean = this.d;
        return ((iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31) + this.e;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OftenWatchUserAwemeResponse(awemeList=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", emptyTitle=");
        sb.append(this.c);
        sb.append(", logPb=");
        sb.append(this.d);
        sb.append(", unreadCount=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.c;
    }

    public final List<C414640G7n> getAwemeList() {
        return this.a;
    }

    public final String getTitle() {
        return this.b;
    }

    public final int getUnreadCount() {
        return this.e;
    }

    public OftenWatchUserAwemeResponse() {
        this(new ArrayList(), "", "", null, 0);
    }

    public OftenWatchUserAwemeResponse(List<C414640G7n> awemeList, String title, String emptyTitle, LogPbBean logPbBean, int i) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(emptyTitle, "emptyTitle");
        this.a = awemeList;
        this.b = title;
        this.c = emptyTitle;
        this.d = logPbBean;
        this.e = i;
    }
}
