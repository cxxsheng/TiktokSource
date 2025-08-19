package com.bytedance.bdp.app.miniapp.se.video.mount.model;

import X.InterfaceC1807930x2S;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoAppInfo;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoExtraInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VideoMountInfo implements Serializable, InterfaceC1807930x2S<VideoMountExtraInfo> {

    @SerializedName("appInfo")
    public final VideoAppInfo appInfo;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;
    public final VideoMountExtraInfo extraInfo;

    @SerializedName("from")
    public final String from;

    public final VideoMountInfo copy(VideoAppInfo appInfo, String from, String str) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(from, "from");
        return new VideoMountInfo(appInfo, from, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoMountInfo)) {
            return false;
        }
        VideoMountInfo videoMountInfo = (VideoMountInfo) obj;
        return Intrinsics.areEqual(this.appInfo, videoMountInfo.appInfo) && Intrinsics.areEqual(this.from, videoMountInfo.from) && Intrinsics.areEqual(this.extra, videoMountInfo.extra);
    }

    public int hashCode() {
        int iHashCode = ((this.appInfo.hashCode() * 31) + this.from.hashCode()) * 31;
        String str = this.extra;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoMountInfo(appInfo=");
        sb.append(this.appInfo);
        sb.append(", from=");
        sb.append(this.from);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VideoAppInfo getAppInfo() {
        return this.appInfo;
    }

    public final String getExtra() {
        return this.extra;
    }

    @Override // X.InterfaceC1807930x2S
    public VideoMountExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final String getFrom() {
        return this.from;
    }

    public final class VideoMountExtraInfo extends VideoExtraInfo<VideoMountExtraInfo> {
        @Override // com.bytedance.bdp.app.miniapp.se.video.model.VideoExtraInfo
        public VideoMountExtraInfo copy(String str) {
            return VideoMountInfo.this.new VideoMountExtraInfo(str);
        }

        public VideoMountExtraInfo(String str) {
            super(str, VideoMountInfo.this.getAppInfo());
        }
    }

    public VideoMountInfo(VideoAppInfo appInfo, String from, String str) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(from, "from");
        this.appInfo = appInfo;
        this.from = from;
        this.extra = str;
        this.extraInfo = new VideoMountExtraInfo(str);
    }
}
