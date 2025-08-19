package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.data.VideoRotation;

/* loaded from: classes8.dex */
public class RemoteVideoRenderConfig {
    public int backgroundColor;
    public int renderMode = 1;
    public VideoRotation renderRotation = VideoRotation.VIDEO_ROTATION_0;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteVideoRenderConfig{, renderMode=");
        sb.append(this.renderMode);
        sb.append(", background_color=");
        sb.append(this.backgroundColor);
        sb.append(", renderRotation=");
        sb.append(this.renderRotation.value());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
