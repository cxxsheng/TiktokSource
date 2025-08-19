package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.huawei.searchabilitymanager.client.model.AttributeSet;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaInfo implements Serializable {

    @SerializedName("album_id")
    public final String albumId;

    @SerializedName("create_time_unix")
    public final Long createTimeUnix;

    @SerializedName(AttributeSet.CREATOR)
    public final CreatorInfo creator;

    @SerializedName("creator_user_id")
    public final String creatorUserId;

    @SerializedName("media_id")
    public final String mediaId;

    @SerializedName("media_type")
    public final int mediaType;

    @SerializedName(UGCMonitor.TYPE_PHOTO)
    public final PhotoInfo photo;

    @SerializedName("privilege_info")
    public final PrivilegeInfo privilegeInfo;

    @SerializedName("status")
    public final MediaStatus status;

    @SerializedName("tag")
    public final ActivityAlbumMediaTag tag;

    public final MediaInfo copy(int i, String str, String str2, String str3, Long l, CreatorInfo creatorInfo, PrivilegeInfo privilegeInfo, MediaStatus mediaStatus, PhotoInfo photoInfo, ActivityAlbumMediaTag activityAlbumMediaTag) {
        return new MediaInfo(i, str, str2, str3, l, creatorInfo, privilegeInfo, mediaStatus, photoInfo, activityAlbumMediaTag);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaInfo)) {
            return false;
        }
        MediaInfo mediaInfo = (MediaInfo) obj;
        return this.mediaType == mediaInfo.mediaType && Intrinsics.areEqual(this.mediaId, mediaInfo.mediaId) && Intrinsics.areEqual(this.albumId, mediaInfo.albumId) && Intrinsics.areEqual(this.creatorUserId, mediaInfo.creatorUserId) && Intrinsics.areEqual(this.createTimeUnix, mediaInfo.createTimeUnix) && Intrinsics.areEqual(this.creator, mediaInfo.creator) && Intrinsics.areEqual(this.privilegeInfo, mediaInfo.privilegeInfo) && this.status == mediaInfo.status && Intrinsics.areEqual(this.photo, mediaInfo.photo) && Intrinsics.areEqual(this.tag, mediaInfo.tag);
    }

    public int hashCode() {
        int i = this.mediaType * 31;
        String str = this.mediaId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.albumId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.creatorUserId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.createTimeUnix;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        CreatorInfo creatorInfo = this.creator;
        int iHashCode5 = (iHashCode4 + (creatorInfo == null ? 0 : creatorInfo.hashCode())) * 31;
        PrivilegeInfo privilegeInfo = this.privilegeInfo;
        int iHashCode6 = (iHashCode5 + (privilegeInfo == null ? 0 : privilegeInfo.hashCode())) * 31;
        MediaStatus mediaStatus = this.status;
        int iHashCode7 = (iHashCode6 + (mediaStatus == null ? 0 : mediaStatus.hashCode())) * 31;
        PhotoInfo photoInfo = this.photo;
        int iHashCode8 = (iHashCode7 + (photoInfo == null ? 0 : photoInfo.hashCode())) * 31;
        ActivityAlbumMediaTag activityAlbumMediaTag = this.tag;
        return iHashCode8 + (activityAlbumMediaTag != null ? activityAlbumMediaTag.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaInfo(mediaType=");
        sb.append(this.mediaType);
        sb.append(", mediaId=");
        sb.append(this.mediaId);
        sb.append(", albumId=");
        sb.append(this.albumId);
        sb.append(", creatorUserId=");
        sb.append(this.creatorUserId);
        sb.append(", createTimeUnix=");
        sb.append(this.createTimeUnix);
        sb.append(", creator=");
        sb.append(this.creator);
        sb.append(", privilegeInfo=");
        sb.append(this.privilegeInfo);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", photo=");
        sb.append(this.photo);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final Long getCreateTimeUnix() {
        return this.createTimeUnix;
    }

    public final CreatorInfo getCreator() {
        return this.creator;
    }

    public final String getCreatorUserId() {
        return this.creatorUserId;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final PhotoInfo getPhoto() {
        return this.photo;
    }

    public final PrivilegeInfo getPrivilegeInfo() {
        return this.privilegeInfo;
    }

    public final MediaStatus getStatus() {
        return this.status;
    }

    public final ActivityAlbumMediaTag getTag() {
        return this.tag;
    }

    public MediaInfo() {
        this(0, null, null, null, null, null, null, null, null, null);
    }

    public MediaInfo(int i, String str, String str2, String str3, Long l, CreatorInfo creatorInfo, PrivilegeInfo privilegeInfo, MediaStatus mediaStatus, PhotoInfo photoInfo, ActivityAlbumMediaTag activityAlbumMediaTag) {
        this.mediaType = i;
        this.mediaId = str;
        this.albumId = str2;
        this.creatorUserId = str3;
        this.createTimeUnix = l;
        this.creator = creatorInfo;
        this.privilegeInfo = privilegeInfo;
        this.status = mediaStatus;
        this.photo = photoInfo;
        this.tag = activityAlbumMediaTag;
    }
}
