package com.ss.bytertc.engine.video;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes45.dex */
public class Rectangle {
    public int height;
    public int width;
    public int x;
    public int y;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rectangle{x=");
        sb.append(this.x);
        sb.append(", y=");
        sb.append(this.y);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Rectangle(int i, int i2, int i3, int i4) {
        this.x = i;
        this.y = i2;
        this.width = i3;
        this.height = i4;
    }
}
