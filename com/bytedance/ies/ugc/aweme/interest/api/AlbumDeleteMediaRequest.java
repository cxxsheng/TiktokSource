package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AlbumDeleteMediaRequest implements Serializable {

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("album_id")
    public final String albumId;

    @SerializedName("media_id_list")
    public final List<String> mediaIdList;

    public final AlbumDeleteMediaRequest copy(String str, String str2, List<String> list) {
        return new AlbumDeleteMediaRequest(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumDeleteMediaRequest)) {
            return false;
        }
        AlbumDeleteMediaRequest albumDeleteMediaRequest = (AlbumDeleteMediaRequest) obj;
        return Intrinsics.areEqual(this.albumId, albumDeleteMediaRequest.albumId) && Intrinsics.areEqual(this.activityId, albumDeleteMediaRequest.activityId) && Intrinsics.areEqual(this.mediaIdList, albumDeleteMediaRequest.mediaIdList);
    }

    public int hashCode() {
        String str = this.albumId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.activityId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.mediaIdList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumDeleteMediaRequest(albumId=");
        sb.append(this.albumId);
        sb.append(", activityId=");
        sb.append(this.activityId);
        sb.append(", mediaIdList=");
        sb.append(this.mediaIdList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final List<String> getMediaIdList() {
        return this.mediaIdList;
    }

    public AlbumDeleteMediaRequest() {
        this(null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public AlbumDeleteMediaRequest(String str, String str2, List<String> list) {
        this.albumId = str;
        this.activityId = str2;
        this.mediaIdList = list;
    }
}
