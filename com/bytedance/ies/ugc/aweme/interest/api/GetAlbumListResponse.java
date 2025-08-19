package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class GetAlbumListResponse extends BaseResponse implements Serializable {

    @SerializedName("album_list")
    public final List<AlbumInfo> albumList;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("offset")
    public final Long offset;

    @SerializedName("total_album_count")
    public final Long totalAlbumCount;

    public final GetAlbumListResponse copy(List<AlbumInfo> list, boolean z, Long l, Long l2) {
        return new GetAlbumListResponse(list, z, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetAlbumListResponse)) {
            return false;
        }
        GetAlbumListResponse getAlbumListResponse = (GetAlbumListResponse) obj;
        return Intrinsics.areEqual(this.albumList, getAlbumListResponse.albumList) && this.hasMore == getAlbumListResponse.hasMore && Intrinsics.areEqual(this.offset, getAlbumListResponse.offset) && Intrinsics.areEqual(this.totalAlbumCount, getAlbumListResponse.totalAlbumCount);
    }

    public int hashCode() {
        List<AlbumInfo> list = this.albumList;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + (this.hasMore ? 1231 : 1237)) * 31;
        Long l = this.offset;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.totalAlbumCount;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetAlbumListResponse(albumList=");
        sb.append(this.albumList);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", totalAlbumCount=");
        sb.append(this.totalAlbumCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AlbumInfo> getAlbumList() {
        return this.albumList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final Long getOffset() {
        return this.offset;
    }

    public final Long getTotalAlbumCount() {
        return this.totalAlbumCount;
    }

    public GetAlbumListResponse() {
        this(CollectionsKt__CollectionsKt.emptyList(), false, null, null);
    }

    public GetAlbumListResponse(List<AlbumInfo> list, boolean z, Long l, Long l2) {
        this.albumList = list;
        this.hasMore = z;
        this.offset = l;
        this.totalAlbumCount = l2;
    }
}
