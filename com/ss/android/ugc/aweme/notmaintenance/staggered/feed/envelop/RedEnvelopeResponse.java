package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RedEnvelopeResponse implements Serializable {

    @SerializedName("feed_list")
    public final List<Aweme> awemeList;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("next_offset")
    public final Long offset;

    @SerializedName("status_code")
    public final Integer statusCode;

    public final RedEnvelopeResponse copy(Integer num, Long l, boolean z, List<? extends Aweme> list) {
        return new RedEnvelopeResponse(num, l, z, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedEnvelopeResponse)) {
            return false;
        }
        RedEnvelopeResponse redEnvelopeResponse = (RedEnvelopeResponse) obj;
        return Intrinsics.areEqual(this.statusCode, redEnvelopeResponse.statusCode) && Intrinsics.areEqual(this.offset, redEnvelopeResponse.offset) && this.hasMore == redEnvelopeResponse.hasMore && Intrinsics.areEqual(this.awemeList, redEnvelopeResponse.awemeList);
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.offset;
        int iHashCode2 = (((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + (this.hasMore ? 1231 : 1237)) * 31;
        List<Aweme> list = this.awemeList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedEnvelopeResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", awemeList=");
        sb.append(this.awemeList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final Long getOffset() {
        return this.offset;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public RedEnvelopeResponse() {
        this(null, null, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RedEnvelopeResponse(Integer num, Long l, boolean z, List<? extends Aweme> list) {
        this.statusCode = num;
        this.offset = l;
        this.hasMore = z;
        this.awemeList = list;
    }
}
