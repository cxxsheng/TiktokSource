package com.ss.android.ugc.aweme.plugin.xground.player.api;

import X.C12DN;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class VideoRecordRequest {
    public final int LIZ;
    public final LLamaRecordQuality LIZIZ;
    public final VideoRecordListener LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public VideoRecordRequest() {
        this((LLamaRecordQuality) null, (C12DN) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoRecordRequest)) {
            return false;
        }
        VideoRecordRequest videoRecordRequest = (VideoRecordRequest) obj;
        return this.LIZ == videoRecordRequest.LIZ && this.LIZIZ == videoRecordRequest.LIZIZ && Intrinsics.areEqual(this.LIZJ, videoRecordRequest.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        LLamaRecordQuality lLamaRecordQuality = this.LIZIZ;
        int iHashCode = (i + (lLamaRecordQuality == null ? 0 : lLamaRecordQuality.hashCode())) * 31;
        VideoRecordListener videoRecordListener = this.LIZJ;
        return iHashCode + (videoRecordListener != null ? videoRecordListener.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoRecordRequest(rtcRecordBitRate=");
        sb.append(this.LIZ);
        sb.append(", llamaRecordQuality=");
        sb.append(this.LIZIZ);
        sb.append(", videoRecordListener=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LLamaRecordQuality getLlamaRecordQuality() {
        return this.LIZIZ;
    }

    public final int getRtcRecordBitRate() {
        return this.LIZ;
    }

    public final VideoRecordListener getVideoRecordListener() {
        return this.LIZJ;
    }

    public VideoRecordRequest(int i, LLamaRecordQuality lLamaRecordQuality, VideoRecordListener videoRecordListener) {
        this.LIZ = i;
        this.LIZIZ = lLamaRecordQuality;
        this.LIZJ = videoRecordListener;
    }
}
