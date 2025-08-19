package com.ss.android.ugc.aweme.shortvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class VideoSyncStruct implements Serializable {
    public int landScapeStatus;
    public int rewardAuthorType;
    public float videoLength;

    @SerializedName("sync_fail_reason")
    public String videoSyncFailReason;

    @SerializedName("permission_struct")
    public MidVideoSyncPermissionStruct videoSyncPermissionStruct;

    public final Object[] LIZ() {
        return new Object[]{this.videoSyncPermissionStruct, this.videoSyncFailReason, Float.valueOf(this.videoLength), Integer.valueOf(this.landScapeStatus), Integer.valueOf(this.rewardAuthorType)};
    }

    public final VideoSyncStruct copy(MidVideoSyncPermissionStruct midVideoSyncPermissionStruct, String str, float f, int i, int i2) {
        return new VideoSyncStruct(midVideoSyncPermissionStruct, str, f, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoSyncStruct) {
            return CheckNpe.checkEqual(((VideoSyncStruct) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoSyncStruct:%s,%s,%s,%s,%s", LIZ());
    }

    public final int getLandScapeStatus() {
        return this.landScapeStatus;
    }

    public final int getRewardAuthorType() {
        return this.rewardAuthorType;
    }

    public final float getVideoLength() {
        return this.videoLength;
    }

    public final String getVideoSyncFailReason() {
        return this.videoSyncFailReason;
    }

    public final MidVideoSyncPermissionStruct getVideoSyncPermissionStruct() {
        return this.videoSyncPermissionStruct;
    }

    public VideoSyncStruct() {
        this(null, null, 0.0f, VideoLandscapeStatus.LANDSCAPE.getValue(), VideoPlanStatus.NOT_JOINED.getValue());
    }

    public final void setLandScapeStatus(int i) {
        this.landScapeStatus = i;
    }

    public final void setRewardAuthorType(int i) {
        this.rewardAuthorType = i;
    }

    public final void setVideoLength(float f) {
        this.videoLength = f;
    }

    public final void setVideoSyncFailReason(String str) {
        this.videoSyncFailReason = str;
    }

    public final void setVideoSyncPermissionStruct(MidVideoSyncPermissionStruct midVideoSyncPermissionStruct) {
        this.videoSyncPermissionStruct = midVideoSyncPermissionStruct;
    }

    public VideoSyncStruct(MidVideoSyncPermissionStruct midVideoSyncPermissionStruct, String str) {
        this(midVideoSyncPermissionStruct, str, 0.0f, VideoLandscapeStatus.LANDSCAPE.getValue(), VideoPlanStatus.NOT_JOINED.getValue());
    }

    public VideoSyncStruct(MidVideoSyncPermissionStruct midVideoSyncPermissionStruct, String str, float f, int i, int i2) {
        this.videoSyncPermissionStruct = midVideoSyncPermissionStruct;
        this.videoSyncFailReason = str;
        this.videoLength = f;
        this.landScapeStatus = i;
        this.rewardAuthorType = i2;
    }
}
