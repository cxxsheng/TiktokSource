package com.ss.android.ugc.aweme.applet.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ExtraParam implements Serializable {

    @SerializedName("can_edit")
    public final boolean canEdit;

    @SerializedName("cannot_edit_reason")
    public final String cannotEditReason;

    @SerializedName("claim_oirgin")
    public final int claimOrigin;

    @SerializedName("is_landscape")
    public final boolean isLandScape;

    @SerializedName("is_reward_project")
    public final boolean isRewardProject;

    @SerializedName("sync_to_aweme")
    public final SyncToAweme syncToAweme;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("video_info")
    public final UploadVideo uploadVideo;

    @SerializedName("video_exclusive")
    public final VideoExclusive videoExclusive;

    public final ExtraParam copy(String title, UploadVideo uploadVideo, boolean z, int i, boolean z2, String cannotEditReason, SyncToAweme syncToAweme, boolean z3, VideoExclusive videoExclusive) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cannotEditReason, "cannotEditReason");
        return new ExtraParam(title, uploadVideo, z, i, z2, cannotEditReason, syncToAweme, z3, videoExclusive);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtraParam)) {
            return false;
        }
        ExtraParam extraParam = (ExtraParam) obj;
        return Intrinsics.areEqual(this.title, extraParam.title) && Intrinsics.areEqual(this.uploadVideo, extraParam.uploadVideo) && this.isLandScape == extraParam.isLandScape && this.claimOrigin == extraParam.claimOrigin && this.canEdit == extraParam.canEdit && Intrinsics.areEqual(this.cannotEditReason, extraParam.cannotEditReason) && Intrinsics.areEqual(this.syncToAweme, extraParam.syncToAweme) && this.isRewardProject == extraParam.isRewardProject && Intrinsics.areEqual(this.videoExclusive, extraParam.videoExclusive);
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        UploadVideo uploadVideo = this.uploadVideo;
        int iHashCode2 = (((((((((iHashCode + (uploadVideo == null ? 0 : uploadVideo.hashCode())) * 31) + (this.isLandScape ? 1231 : 1237)) * 31) + this.claimOrigin) * 31) + (this.canEdit ? 1231 : 1237)) * 31) + this.cannotEditReason.hashCode()) * 31;
        SyncToAweme syncToAweme = this.syncToAweme;
        int iHashCode3 = (((iHashCode2 + (syncToAweme == null ? 0 : syncToAweme.hashCode())) * 31) + (this.isRewardProject ? 1231 : 1237)) * 31;
        VideoExclusive videoExclusive = this.videoExclusive;
        return iHashCode3 + (videoExclusive != null ? videoExclusive.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraParam(title=");
        sb.append(this.title);
        sb.append(", uploadVideo=");
        sb.append(this.uploadVideo);
        sb.append(", isLandScape=");
        sb.append(this.isLandScape);
        sb.append(", claimOrigin=");
        sb.append(this.claimOrigin);
        sb.append(", canEdit=");
        sb.append(this.canEdit);
        sb.append(", cannotEditReason=");
        sb.append(this.cannotEditReason);
        sb.append(", syncToAweme=");
        sb.append(this.syncToAweme);
        sb.append(", isRewardProject=");
        sb.append(this.isRewardProject);
        sb.append(", videoExclusive=");
        sb.append(this.videoExclusive);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanEdit() {
        return this.canEdit;
    }

    public final String getCannotEditReason() {
        return this.cannotEditReason;
    }

    public final int getClaimOrigin() {
        return this.claimOrigin;
    }

    public final SyncToAweme getSyncToAweme() {
        return this.syncToAweme;
    }

    public final String getTitle() {
        return this.title;
    }

    public final UploadVideo getUploadVideo() {
        return this.uploadVideo;
    }

    public final VideoExclusive getVideoExclusive() {
        return this.videoExclusive;
    }

    public final boolean isLandScape() {
        return this.isLandScape;
    }

    public final boolean isRewardProject() {
        return this.isRewardProject;
    }

    public ExtraParam() {
        this("", null, false, 0, false, "", null, false, null);
    }

    public ExtraParam(String title, UploadVideo uploadVideo, boolean z, int i, boolean z2, String cannotEditReason, SyncToAweme syncToAweme, boolean z3, VideoExclusive videoExclusive) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cannotEditReason, "cannotEditReason");
        this.title = title;
        this.uploadVideo = uploadVideo;
        this.isLandScape = z;
        this.claimOrigin = i;
        this.canEdit = z2;
        this.cannotEditReason = cannotEditReason;
        this.syncToAweme = syncToAweme;
        this.isRewardProject = z3;
        this.videoExclusive = videoExclusive;
    }
}
