package com.ss.android.ugc.aweme.interaction.mention.feed.bean;

import X.C407620Frp;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MentionListResponse extends BaseResponse {

    @SerializedName("mention_list")
    public List<C407620Frp> a;

    @SerializedName("has_more")
    public int b;

    @SerializedName("cursor")
    public long c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MentionListResponse)) {
            return false;
        }
        MentionListResponse mentionListResponse = (MentionListResponse) obj;
        return Intrinsics.areEqual(this.a, mentionListResponse.a) && this.b == mentionListResponse.b && this.c == mentionListResponse.c;
    }

    public final int hashCode() {
        List<C407620Frp> list = this.a;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.b) * 31;
        long j = this.c;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionListResponse(mentionList=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", cursor=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C407620Frp> LJJLIIIJLJLI() {
        return this.a;
    }

    public final long getCursor() {
        return this.c;
    }

    public final int getHasMore() {
        return this.b;
    }

    public MentionListResponse() {
        this(null, 0, 0L);
    }

    public final void LJJLIIIJLLLLLLLZ(List<C407620Frp> list) {
        this.a = list;
    }

    public final void setCursor(long j) {
        this.c = j;
    }

    public final void setHasMore(int i) {
        this.b = i;
    }

    public MentionListResponse(List<C407620Frp> list, int i, long j) {
        this.a = list;
        this.b = i;
        this.c = j;
    }
}
