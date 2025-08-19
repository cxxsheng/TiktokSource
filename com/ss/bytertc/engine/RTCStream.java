package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.data.StreamIndex;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public class RTCStream {
    public boolean hasAudio;
    public boolean hasVideo;
    public boolean isScreen;
    public StreamIndex streamIndex;
    public String userId;
    public List<VideoStreamDescription> videoStreamDescriptions;

    public RTCStream() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCStream{ userId='");
        sb.append(this.userId);
        sb.append('\'');
        sb.append(", isScreen=");
        sb.append(this.isScreen);
        sb.append(", hasVideo=");
        sb.append(this.hasVideo);
        sb.append(", hasAudio=");
        sb.append(this.hasAudio);
        sb.append(", videoStreamDescriptions=");
        sb.append(this.videoStreamDescriptions);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static RTCStream create(String str, StreamIndex streamIndex, boolean z, boolean z2, boolean z3) {
        return new RTCStream(str, streamIndex, z, z2, z3, null);
    }

    public RTCStream(String str, StreamIndex streamIndex, boolean z, boolean z2, boolean z3, List<VideoStreamDescription> list) {
        this.userId = str;
        this.streamIndex = streamIndex;
        this.isScreen = z;
        this.hasVideo = z2;
        this.hasAudio = z3;
        this.videoStreamDescriptions = list;
    }

    public static RTCStream createWithStreamDescriptions(String str, StreamIndex streamIndex, boolean z, boolean z2, boolean z3, VideoStreamDescription[] videoStreamDescriptionArr) {
        return new RTCStream(str, streamIndex, z, z2, z3, Arrays.asList(videoStreamDescriptionArr));
    }
}
