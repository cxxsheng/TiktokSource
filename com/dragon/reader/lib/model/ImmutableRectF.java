package com.dragon.reader.lib.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public final class ImmutableRectF {
    public final boolean LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float bottom;
    public final float left;

    public ImmutableRectF() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final float height() {
        return this.bottom - this.LIZIZ;
    }

    public final float width() {
        return this.LIZJ - this.left;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.left);
        sb.append(',');
        sb.append(this.LIZIZ);
        sb.append(" - ");
        sb.append(this.LIZJ);
        sb.append(',');
        sb.append(this.bottom);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final boolean contains(float f, float f2) {
        float f3 = this.left;
        float f4 = this.LIZJ;
        if (f3 < f4) {
            float f5 = this.LIZIZ;
            float f6 = this.bottom;
            if (f5 < f6 && f >= f3 && f < f4 && f2 >= f5 && f2 < f6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public ImmutableRectF(float f, float f2, float f3, float f4) {
        boolean z;
        this.left = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.bottom = f4;
        if (f < f3 && f2 < f4) {
            z = false;
        } else {
            z = true;
        }
        this.LIZ = z;
    }
}
