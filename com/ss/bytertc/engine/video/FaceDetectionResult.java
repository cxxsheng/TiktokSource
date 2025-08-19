package com.ss.bytertc.engine.video;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes31.dex */
public class FaceDetectionResult {
    public int detectResult;
    public Rectangle[] faces;
    public long frameTimestampUs;
    public int imageHeight;
    public int imageWidth;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FaceDetectionResult{detectResult=");
        sb.append(this.detectResult);
        sb.append(", imageWidth=");
        sb.append(this.imageWidth);
        sb.append(", imageHeight=");
        sb.append(this.imageHeight);
        sb.append(", faces=");
        sb.append(Arrays.toString(this.faces));
        sb.append(", frameTimestampUs=");
        sb.append(this.frameTimestampUs);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
