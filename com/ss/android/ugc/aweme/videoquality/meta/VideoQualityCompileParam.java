package com.ss.android.ugc.aweme.videoquality.meta;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class VideoQualityCompileParam {
    public final VideoQualityCodecParam codec_param;
    public final VideoQualityRemux remux;

    public final VideoQualityCompileParam copy(VideoQualityCodecParam videoQualityCodecParam, VideoQualityRemux videoQualityRemux) {
        return new VideoQualityCompileParam(videoQualityCodecParam, videoQualityRemux);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoQualityCompileParam)) {
            return false;
        }
        VideoQualityCompileParam videoQualityCompileParam = (VideoQualityCompileParam) obj;
        return Intrinsics.areEqual(this.codec_param, videoQualityCompileParam.codec_param) && Intrinsics.areEqual(this.remux, videoQualityCompileParam.remux);
    }

    public int hashCode() {
        VideoQualityCodecParam videoQualityCodecParam = this.codec_param;
        int iHashCode = (videoQualityCodecParam == null ? 0 : videoQualityCodecParam.hashCode()) * 31;
        VideoQualityRemux videoQualityRemux = this.remux;
        return iHashCode + (videoQualityRemux != null ? videoQualityRemux.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoQualityCompileParam(codec_param=");
        sb.append(this.codec_param);
        sb.append(", remux=");
        sb.append(this.remux);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VideoQualityCodecParam getCodec_param() {
        return this.codec_param;
    }

    public final VideoQualityRemux getRemux() {
        return this.remux;
    }

    public VideoQualityCompileParam() {
        this(null, null);
    }

    public VideoQualityCompileParam(VideoQualityCodecParam videoQualityCodecParam, VideoQualityRemux videoQualityRemux) {
        this.codec_param = videoQualityCodecParam;
        this.remux = videoQualityRemux;
    }
}
