package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AlbumAddMediaRequest implements Serializable {

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("album_id")
    public final String albumId;

    @SerializedName("media_list")
    public final List<UploadMediaInfo> mediaList;

    public final AlbumAddMediaRequest copy(String str, String str2, List<UploadMediaInfo> list) {
        return new AlbumAddMediaRequest(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumAddMediaRequest)) {
            return false;
        }
        AlbumAddMediaRequest albumAddMediaRequest = (AlbumAddMediaRequest) obj;
        return Intrinsics.areEqual(this.albumId, albumAddMediaRequest.albumId) && Intrinsics.areEqual(this.activityId, albumAddMediaRequest.activityId) && Intrinsics.areEqual(this.mediaList, albumAddMediaRequest.mediaList);
    }

    public int hashCode() {
        String str = this.albumId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.activityId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<UploadMediaInfo> list = this.mediaList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumAddMediaRequest(albumId=");
        sb.append(this.albumId);
        sb.append(", activityId=");
        sb.append(this.activityId);
        sb.append(", mediaList=");
        sb.append(this.mediaList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final List<UploadMediaInfo> getMediaList() {
        return this.mediaList;
    }

    public AlbumAddMediaRequest() {
        this("", "", CollectionsKt__CollectionsKt.emptyList());
    }

    public AlbumAddMediaRequest(String str, String str2, List<UploadMediaInfo> list) {
        this.albumId = str;
        this.activityId = str2;
        this.mediaList = list;
    }
}
