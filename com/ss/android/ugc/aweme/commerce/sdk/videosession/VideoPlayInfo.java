package com.ss.android.ugc.aweme.commerce.sdk.videosession;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class VideoPlayInfo implements Serializable {
    public final String awemeId;
    public final String backupUrl;
    public final long height;
    public final String playUrl;
    public final String videoId;
    public final long width;

    public final VideoPlayInfo copy(String videoId, String str, String str2, long j, long j2, String str3) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        return new VideoPlayInfo(videoId, str, str2, j, j2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoPlayInfo)) {
            return false;
        }
        VideoPlayInfo videoPlayInfo = (VideoPlayInfo) obj;
        return Intrinsics.areEqual(this.videoId, videoPlayInfo.videoId) && Intrinsics.areEqual(this.playUrl, videoPlayInfo.playUrl) && Intrinsics.areEqual(this.backupUrl, videoPlayInfo.backupUrl) && this.width == videoPlayInfo.width && this.height == videoPlayInfo.height && Intrinsics.areEqual(this.awemeId, videoPlayInfo.awemeId);
    }

    public int hashCode() {
        int iHashCode = this.videoId.hashCode() * 31;
        String str = this.playUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backupUrl;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        long j = this.width;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.height;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str3 = this.awemeId;
        return i2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPlayInfo(videoId=");
        sb.append(this.videoId);
        sb.append(", playUrl=");
        sb.append(this.playUrl);
        sb.append(", backupUrl=");
        sb.append(this.backupUrl);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", awemeId=");
        sb.append(this.awemeId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getBackupUrl() {
        return this.backupUrl;
    }

    public final long getHeight() {
        return this.height;
    }

    public final String getPlayUrl() {
        return this.playUrl;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final long getWidth() {
        return this.width;
    }

    public VideoPlayInfo() {
        this("", null, null, 0L, 0L, null);
    }

    public VideoPlayInfo(String videoId, String str, String str2, long j, long j2, String str3) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        this.videoId = videoId;
        this.playUrl = str;
        this.backupUrl = str2;
        this.width = j;
        this.height = j2;
        this.awemeId = str3;
    }
}
