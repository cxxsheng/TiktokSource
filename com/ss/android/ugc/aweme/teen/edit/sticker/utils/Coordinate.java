package com.ss.android.ugc.aweme.teen.edit.sticker.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class Coordinate {

    @SerializedName("x")
    public float x;

    @SerializedName("y")
    public float y;

    public final Coordinate copy(float f, float f2) {
        return new Coordinate(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Coordinate)) {
            return false;
        }
        Coordinate coordinate = (Coordinate) obj;
        return Float.compare(this.x, coordinate.x) == 0 && Float.compare(this.y, coordinate.y) == 0;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.x) * 31) + Float.floatToIntBits(this.y);
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public Coordinate() {
        this(0.0f, 0.0f);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.x);
        sb.append(", ");
        sb.append(this.y);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public Coordinate(float f, float f2) {
        this.x = f;
        this.y = f2;
    }
}
