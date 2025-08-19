package com.tt.miniapp.component.nativeview.camera.qrcode;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes45.dex */
public final class Dimension {
    public final int height;
    public final int width;

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (this.width * 32713) + this.height;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.width);
        sb.append("x");
        sb.append(this.height);
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Dimension)) {
            return false;
        }
        Dimension dimension = (Dimension) obj;
        if (this.width != dimension.width || this.height != dimension.height) {
            return false;
        }
        return true;
    }

    public Dimension(int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            this.width = i;
            this.height = i2;
            return;
        }
        throw new IllegalArgumentException();
    }
}
