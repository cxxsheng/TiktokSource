package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class VideoFrameInfo {
    public int height;
    public VideoRotation rotation;
    public int width;

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoFrameInfo{width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", rotation=");
        sb.append(this.rotation);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public VideoFrameInfo(int i, int i2, int i3) {
        this.rotation = VideoRotation.VIDEO_ROTATION_0;
        this.width = i;
        this.height = i2;
        this.rotation = VideoRotation.fromId(i3);
    }
}
