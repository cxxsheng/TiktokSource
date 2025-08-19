package com.ss.android.ugc.aweme.comment.model;

import X.InterfaceC1045700dD3;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CmtManagerListResp implements InterfaceC1045700dD3 {

    @SerializedName("comments")
    public final List<Comment> comments;

    @SerializedName("cursor")
    public Long cursor;

    @SerializedName("has_more")
    public Integer hasMore;

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("total")
    public Long total;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmtManagerListResp)) {
            return false;
        }
        CmtManagerListResp cmtManagerListResp = (CmtManagerListResp) obj;
        return Intrinsics.areEqual(this.statusCode, cmtManagerListResp.statusCode) && Intrinsics.areEqual(this.comments, cmtManagerListResp.comments) && Intrinsics.areEqual(this.cursor, cmtManagerListResp.cursor) && Intrinsics.areEqual(this.hasMore, cmtManagerListResp.hasMore) && Intrinsics.areEqual(this.total, cmtManagerListResp.total);
    }

    public final int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Comment> list = this.comments;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.cursor;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.hasMore;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.total;
        return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CmtManagerListResp(statusCode=");
        sb.append(this.statusCode);
        sb.append(", comments=");
        sb.append(this.comments);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", total=");
        sb.append(this.total);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Comment> LIZ() {
        return this.comments;
    }

    public final Long LIZIZ() {
        return this.cursor;
    }

    public final Integer LIZJ() {
        return this.statusCode;
    }

    public final Long LIZLLL() {
        return this.total;
    }

    @Override // X.InterfaceC1045700dD3
    public final List<Comment> getItems() {
        return this.comments;
    }

    public CmtManagerListResp() {
        this(0, null, null, null, null);
    }

    @Override // X.InterfaceC1045700dD3
    public final long getCursor() {
        Long l = this.cursor;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC1045700dD3
    public final int getStatusCode() {
        Integer num = this.statusCode;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC1045700dD3
    public final long getTotal() {
        Long l = this.total;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC1045700dD3
    public final boolean isHasMore() {
        Integer num = this.hasMore;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public CmtManagerListResp(Integer num, List<Comment> list, Long l, Integer num2, Long l2) {
        this.statusCode = num;
        this.comments = list;
        this.cursor = l;
        this.hasMore = num2;
        this.total = l2;
    }
}
