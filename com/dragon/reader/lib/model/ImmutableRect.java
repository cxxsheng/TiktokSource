package com.dragon.reader.lib.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public final class ImmutableRect {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int right;

    public ImmutableRect() {
        this(0, 0, 0, 0);
    }

    public final int height() {
        return this.LIZLLL - this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZIZ);
        sb.append(',');
        sb.append(this.LIZJ);
        sb.append(" - ");
        sb.append(this.right);
        sb.append(',');
        sb.append(this.LIZLLL);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public ImmutableRect(int i, int i2, int i3, int i4) {
        boolean z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.right = i3;
        this.LIZLLL = i4;
        if (i < i3 && i2 < i4) {
            z = false;
        } else {
            z = true;
        }
        this.LIZ = z;
    }
}
