package com.ss.android.ugc.aweme.shortvideo.videoprocess.watercompose;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEWaterMarkPosition;
import java.io.Serializable;

/* loaded from: classes24.dex */
public class WaterMarkPositionConfig implements Serializable {
    public VEWaterMarkPosition position;
    public int xOffset;
    public int yOffset;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WaterMarkPositionConfig{xOffset=");
        sb.append(this.xOffset);
        sb.append(", yOffset=");
        sb.append(this.yOffset);
        sb.append(", position=");
        sb.append(this.position);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
