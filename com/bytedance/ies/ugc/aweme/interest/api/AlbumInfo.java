package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AlbumInfo implements Serializable {

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("album_id")
    public final String albumId;

    @SerializedName("album_name")
    public final String albumName;

    @SerializedName("cover_img")
    public final ImageUrlStruct coverImg;

    @SerializedName("is_participated_activity")
    public final boolean isParticipated;

    public final AlbumInfo copy(String str, String str2, String str3, ImageUrlStruct imageUrlStruct, boolean z) {
        return new AlbumInfo(str, str2, str3, imageUrlStruct, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumInfo)) {
            return false;
        }
        AlbumInfo albumInfo = (AlbumInfo) obj;
        return Intrinsics.areEqual(this.albumId, albumInfo.albumId) && Intrinsics.areEqual(this.albumName, albumInfo.albumName) && Intrinsics.areEqual(this.activityId, albumInfo.activityId) && Intrinsics.areEqual(this.coverImg, albumInfo.coverImg) && this.isParticipated == albumInfo.isParticipated;
    }

    public int hashCode() {
        String str = this.albumId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.albumName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.activityId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ImageUrlStruct imageUrlStruct = this.coverImg;
        return ((iHashCode3 + (imageUrlStruct != null ? imageUrlStruct.hashCode() : 0)) * 31) + (this.isParticipated ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumInfo(albumId=");
        sb.append(this.albumId);
        sb.append(", albumName=");
        sb.append(this.albumName);
        sb.append(", activityId=");
        sb.append(this.activityId);
        sb.append(", coverImg=");
        sb.append(this.coverImg);
        sb.append(", isParticipated=");
        sb.append(this.isParticipated);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getAlbumName() {
        return this.albumName;
    }

    public final ImageUrlStruct getCoverImg() {
        return this.coverImg;
    }

    public final boolean isParticipated() {
        return this.isParticipated;
    }

    public AlbumInfo() {
        this(null, null, null, null, false);
    }

    public AlbumInfo(String str, String str2, String str3, ImageUrlStruct imageUrlStruct, boolean z) {
        this.albumId = str;
        this.albumName = str2;
        this.activityId = str3;
        this.coverImg = imageUrlStruct;
        this.isParticipated = z;
    }
}
