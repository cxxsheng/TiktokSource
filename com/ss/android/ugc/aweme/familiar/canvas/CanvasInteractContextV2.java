package com.ss.android.ugc.aweme.familiar.canvas;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CanvasInteractContextV2 implements Serializable {
    public VideoShareInfoStruct videoShareInfo;

    public final CanvasInteractContextV2 copy(VideoShareInfoStruct videoShareInfoStruct) {
        return new CanvasInteractContextV2(videoShareInfoStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CanvasInteractContextV2) && Intrinsics.areEqual(this.videoShareInfo, ((CanvasInteractContextV2) obj).videoShareInfo);
    }

    public int hashCode() {
        VideoShareInfoStruct videoShareInfoStruct = this.videoShareInfo;
        if (videoShareInfoStruct == null) {
            return 0;
        }
        return videoShareInfoStruct.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CanvasInteractContextV2(videoShareInfo=");
        sb.append(this.videoShareInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VideoShareInfoStruct getVideoShareInfo() {
        return this.videoShareInfo;
    }

    public CanvasInteractContextV2() {
        this(null);
    }

    public final void setVideoShareInfo(VideoShareInfoStruct videoShareInfoStruct) {
        this.videoShareInfo = videoShareInfoStruct;
    }

    public CanvasInteractContextV2(VideoShareInfoStruct videoShareInfoStruct) {
        this.videoShareInfo = videoShareInfoStruct;
    }
}
