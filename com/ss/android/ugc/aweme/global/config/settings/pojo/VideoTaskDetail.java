package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VideoTaskDetail {

    @SerializedName("has_done")
    public boolean hasDone;

    @SerializedName("secret_token")
    public final String secretToken;

    @SerializedName("video_duration")
    public final long videoDuration;

    public final VideoTaskDetail copy(boolean z, String str, long j) {
        return new VideoTaskDetail(z, str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoTaskDetail)) {
            return false;
        }
        VideoTaskDetail videoTaskDetail = (VideoTaskDetail) obj;
        return this.hasDone == videoTaskDetail.hasDone && Intrinsics.areEqual(this.secretToken, videoTaskDetail.secretToken) && this.videoDuration == videoTaskDetail.videoDuration;
    }

    public int hashCode() {
        int i = (this.hasDone ? 1231 : 1237) * 31;
        String str = this.secretToken;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.videoDuration;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoTaskDetail(hasDone=");
        sb.append(this.hasDone);
        sb.append(", secretToken=");
        sb.append(this.secretToken);
        sb.append(", videoDuration=");
        sb.append(this.videoDuration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getHasDone() {
        return this.hasDone;
    }

    public final String getSecretToken() {
        return this.secretToken;
    }

    public final long getVideoDuration() {
        return this.videoDuration;
    }

    public final void setHasDone(boolean z) {
        this.hasDone = z;
    }

    public VideoTaskDetail(boolean z, String str, long j) {
        this.hasDone = z;
        this.secretToken = str;
        this.videoDuration = j;
    }
}
