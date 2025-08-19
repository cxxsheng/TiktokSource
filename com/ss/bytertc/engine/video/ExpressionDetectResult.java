package com.ss.bytertc.engine.video;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes31.dex */
public class ExpressionDetectResult {
    public ExpressionDetectInfo[] detectInfo;
    public int detectResult;
    public int faceCount;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExpressionDetectResult{detectResult=");
        sb.append(this.detectResult);
        sb.append(", detectInfo=");
        sb.append(Arrays.toString(this.detectInfo));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
