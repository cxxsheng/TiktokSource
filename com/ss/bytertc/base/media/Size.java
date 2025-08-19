package com.ss.bytertc.base.media;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class Size {
    public int height;
    public int width;

    public int hashCode() {
        return (this.width * 65537) + 1 + this.height;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.width);
        sb.append("x");
        sb.append(this.height);
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        if (this.width != size.width || this.height != size.height) {
            return false;
        }
        return true;
    }

    public Size(int i, int i2) {
        this.width = i;
        this.height = i2;
    }
}
