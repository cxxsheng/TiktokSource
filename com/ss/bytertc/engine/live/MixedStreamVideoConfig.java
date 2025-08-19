package com.ss.bytertc.engine.live;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* loaded from: classes8.dex */
public class MixedStreamVideoConfig {
    public boolean enableBframe;
    public MixedStreamVideoCodecType videoCodec = MixedStreamVideoCodecType.MIXED_STREAM_VIDEO_CODEC_TYPE_H264;
    public int fps = 15;
    public int gop = 2;
    public int bitrate = LivePhotoEditExperiments.DEFAULT;
    public int width = 360;
    public int height = 640;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixedStreamVideoConfig{videoCodec='");
        sb.append(this.videoCodec);
        sb.append('\'');
        sb.append(", fps=");
        sb.append(this.fps);
        sb.append(", gop=");
        sb.append(this.gop);
        sb.append(", bitrate=");
        sb.append(this.bitrate);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", enableBframe=");
        sb.append(this.enableBframe);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
