package com.ss.android.vesdk.clipparam;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.ROTATE_DEGREE;

/* loaded from: classes19.dex */
public class VECommonClipParam {
    public String mp4DecryptionKey;
    public String path;
    public int trimIn = -1;
    public int trimOut = -1;
    public double speed = 1.0d;
    public int seqIn = -1;
    public int seqOut = -1;
    public int videoClipRotate = ROTATE_DEGREE.ROTATE_NONE.ordinal();

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VECommonClip{trimIn=");
        sb.append(this.trimIn);
        sb.append(", trimOut=");
        sb.append(this.trimOut);
        sb.append(", path='");
        sb.append(this.path);
        sb.append('\'');
        sb.append(", mp4DecryptionKey='");
        sb.append(this.mp4DecryptionKey);
        sb.append('\'');
        sb.append(", speed=");
        sb.append(this.speed);
        sb.append(", seqIn=");
        sb.append(this.seqIn);
        sb.append(", seqOut=");
        sb.append(this.seqOut);
        sb.append(", videoClipRotate=");
        sb.append(this.videoClipRotate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
