package com.bytedance.bdp.serviceapi.hostimpl.rtc;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes31.dex */
public class BdpRtcStreamInfo {
    public final boolean hasAudio;
    public final boolean hasVideo;
    public final boolean isScreen;
    public final String roomId;
    public final String uid;
    public final List<BdpRtcStreamVideoInfo> videoInfoList;

    public String getRoomId() {
        return this.roomId;
    }

    public String getUid() {
        return this.uid;
    }

    public List<BdpRtcStreamVideoInfo> getVideoInfoList() {
        return this.videoInfoList;
    }

    public boolean isHasAudio() {
        return this.hasAudio;
    }

    public boolean isHasVideo() {
        return this.hasVideo;
    }

    public boolean isScreen() {
        return this.isScreen;
    }

    public static class Builder {
        public boolean hasAudio;
        public boolean hasVideo;
        public boolean isScreen;
        public String roomId;
        public String uid;
        public List<BdpRtcStreamVideoInfo> videoInfoList;

        public BdpRtcStreamInfo build() {
            return new BdpRtcStreamInfo(this);
        }

        public Builder setHasAudio(boolean z) {
            this.hasAudio = z;
            return this;
        }

        public Builder setHasVideo(boolean z) {
            this.hasVideo = z;
            return this;
        }

        public Builder setRoomId(String str) {
            this.roomId = str;
            return this;
        }

        public Builder setScreen(boolean z) {
            this.isScreen = z;
            return this;
        }

        public Builder setUid(String str) {
            this.uid = str;
            return this;
        }

        public Builder setVideoInfoList(List<BdpRtcStreamVideoInfo> list) {
            this.videoInfoList = list;
            return this;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpRtcStreamInfo{roomId='");
        sb.append(this.roomId);
        sb.append('\'');
        sb.append(", uid='");
        sb.append(this.uid);
        sb.append('\'');
        sb.append(", isScreen=");
        sb.append(this.isScreen);
        sb.append(", hasVideo=");
        sb.append(this.hasVideo);
        sb.append(", hasAudio=");
        sb.append(this.hasAudio);
        sb.append(", videoInfoList=");
        sb.append(this.videoInfoList);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public BdpRtcStreamInfo(Builder builder) {
        this.roomId = builder.roomId;
        this.uid = builder.uid;
        this.isScreen = builder.isScreen;
        this.hasVideo = builder.hasVideo;
        this.hasAudio = builder.hasAudio;
        this.videoInfoList = builder.videoInfoList;
    }
}
