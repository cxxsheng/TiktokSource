package com.ss.android.ugc.aweme.interaction.mention.feed.bean;

import X.C1072920dux;
import X.C413000G1f;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MentionFeedResponse extends BaseResponse {

    @SerializedName("data")
    public List<C1072920dux> a;

    @SerializedName("hasMore")
    public final Integer b;

    @SerializedName("top_has_more")
    public final Integer c;

    @SerializedName("bottom_has_more")
    public final Integer d;

    @SerializedName("top_timestamp")
    public final Long e;

    @SerializedName("bottom_timestamp")
    public final Long f;

    @SerializedName("insert_index")
    public final Integer g;

    @SerializedName("unique_mention_mark")
    public final List<C413000G1f> h;
    public Integer i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MentionFeedResponse)) {
            return false;
        }
        MentionFeedResponse mentionFeedResponse = (MentionFeedResponse) obj;
        return Intrinsics.areEqual(this.a, mentionFeedResponse.a) && Intrinsics.areEqual(this.b, mentionFeedResponse.b) && Intrinsics.areEqual(this.c, mentionFeedResponse.c) && Intrinsics.areEqual(this.d, mentionFeedResponse.d) && Intrinsics.areEqual(this.e, mentionFeedResponse.e) && Intrinsics.areEqual(this.f, mentionFeedResponse.f) && Intrinsics.areEqual(this.g, mentionFeedResponse.g) && Intrinsics.areEqual(this.h, mentionFeedResponse.h) && Intrinsics.areEqual(this.i, mentionFeedResponse.i);
    }

    public final int hashCode() {
        List<C1072920dux> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.d;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l = this.e;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num4 = this.g;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        List<C413000G1f> list2 = this.h;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num5 = this.i;
        return iHashCode8 + (num5 != null ? num5.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionFeedResponse(data=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", topHasMore=");
        sb.append(this.c);
        sb.append(", bottomHasMore=");
        sb.append(this.d);
        sb.append(", topCursor=");
        sb.append(this.e);
        sb.append(", bottomCursor=");
        sb.append(this.f);
        sb.append(", insertIndex=");
        sb.append(this.g);
        sb.append(", uniqueMentionMark=");
        sb.append(this.h);
        sb.append(", slideType=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LJJLIIIJLJLI() {
        return this.f;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final Integer LJJLIIJ() {
        return this.g;
    }

    public final Long LJJLJ() {
        return this.e;
    }

    public final Integer LJJLJLI() {
        return this.c;
    }

    public final List<C413000G1f> LJJLL() {
        return this.h;
    }

    public final List<C1072920dux> getData() {
        return this.a;
    }

    public final Integer getHasMore() {
        return this.b;
    }

    public MentionFeedResponse() {
        this(null, 0, 0, 0, 0L, 0L, 0, null, 2);
    }

    public final void setData(List<C1072920dux> list) {
        this.a = list;
    }

    public MentionFeedResponse(List<C1072920dux> list, Integer num, Integer num2, Integer num3, Long l, Long l2, Integer num4, List<C413000G1f> list2, Integer num5) {
        this.a = list;
        this.b = num;
        this.c = num2;
        this.d = num3;
        this.e = l;
        this.f = l2;
        this.g = num4;
        this.h = list2;
        this.i = num5;
    }
}
