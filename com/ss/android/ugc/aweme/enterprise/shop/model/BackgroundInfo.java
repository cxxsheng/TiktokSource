package com.ss.android.ugc.aweme.enterprise.shop.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class BackgroundInfo implements Serializable {

    @SerializedName("image")
    public final ImageInfo image;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final VideoInfo video;

    public final BackgroundInfo copy(VideoInfo videoInfo, ImageInfo imageInfo) {
        return new BackgroundInfo(videoInfo, imageInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackgroundInfo)) {
            return false;
        }
        BackgroundInfo backgroundInfo = (BackgroundInfo) obj;
        return Intrinsics.areEqual(this.video, backgroundInfo.video) && Intrinsics.areEqual(this.image, backgroundInfo.image);
    }

    public int hashCode() {
        VideoInfo videoInfo = this.video;
        int iHashCode = (videoInfo == null ? 0 : videoInfo.hashCode()) * 31;
        ImageInfo imageInfo = this.image;
        return iHashCode + (imageInfo != null ? imageInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundInfo(video=");
        sb.append(this.video);
        sb.append(", image=");
        sb.append(this.image);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageInfo getImage() {
        return this.image;
    }

    public final VideoInfo getVideo() {
        return this.video;
    }

    public BackgroundInfo() {
        this(null, null);
    }

    public BackgroundInfo(VideoInfo videoInfo, ImageInfo imageInfo) {
        this.video = videoInfo;
        this.image = imageInfo;
    }
}
