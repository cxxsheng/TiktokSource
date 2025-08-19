package com.ss.android.ugc.aweme.profile.privateForward;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes2.dex */
public final class ForwardAwemeList extends BaseResponse {

    @SerializedName("aweme_list")
    public List<Aweme> a;

    @SerializedName("cursor")
    public int b;

    @SerializedName("has_more")
    public int c;

    @SerializedName("log_pb")
    public LogPbBean d;

    public final int getCursor() {
        return this.b;
    }

    public final int getHasMore() {
        return this.c;
    }

    public final List<Aweme> getItems() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForwardAwemeList(items=");
        sb.append(this.a);
        sb.append(", cursor=");
        sb.append(this.b);
        sb.append(", hasMore=");
        sb.append(this.c);
        sb.append(", logPb=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCursor(int i) {
        this.b = i;
    }

    public final void setHasMore(int i) {
        this.c = i;
    }

    public final void setItems(List<Aweme> list) {
        this.a = list;
    }
}
