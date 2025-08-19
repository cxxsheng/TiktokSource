package com.bytedance.live.livelink.kmp.api.core.mixer;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public final class RTCWaterMarkRegion {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public int LJ;
    public float LJFF;
    public TranscoderImageRenderMode LJI;
    public Object LJII;

    public enum TranscoderImageRenderMode {
        RENDER_UNKNOWN(0),
        RENDER_HIDDEN(1),
        RENDER_FIT(2),
        RENDER_ADAPTIVE(3);

        public final int value;

        public final int getValue() {
            return this.value;
        }

        TranscoderImageRenderMode(int i) {
            this.value = i;
        }
    }

    public RTCWaterMarkRegion() {
        this.LJFF = 1.0f;
        TranscoderImageRenderMode transcoderImageRenderMode = TranscoderImageRenderMode.RENDER_FIT;
        this.LJFF = 1.0f;
        this.LJI = transcoderImageRenderMode;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCWaterMarkRegion{x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(", w=");
        sb.append(this.LIZJ);
        sb.append(", h=");
        sb.append(this.LIZLLL);
        sb.append(", zOrder=");
        sb.append(this.LJ);
        sb.append(", alpha=");
        sb.append(this.LJFF);
        sb.append(", renderMode=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
