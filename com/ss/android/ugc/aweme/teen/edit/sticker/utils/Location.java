package com.ss.android.ugc.aweme.teen.edit.sticker.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class Location {

    @SerializedName("h")
    public final int height;

    @SerializedName("x")
    public final int left;

    @SerializedName("y")
    public final int top;

    @SerializedName("w")
    public final int width;

    public final Location copy(int i, int i2, int i3, int i4) {
        return new Location(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Location)) {
            return false;
        }
        Location location = (Location) obj;
        return this.left == location.left && this.top == location.top && this.width == location.width && this.height == location.height;
    }

    public int hashCode() {
        return (((((this.left * 31) + this.top) * 31) + this.width) * 31) + this.height;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getTop() {
        return this.top;
    }

    public final int getWidth() {
        return this.width;
    }

    public Location() {
        this(0, 0, 0, 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.left);
        sb.append(", ");
        sb.append(this.top);
        sb.append("], width: ");
        sb.append(this.width);
        sb.append(", height: ");
        sb.append(this.height);
        return StringBuilderCache.release(sb);
    }

    public Location(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.width = i3;
        this.height = i4;
    }
}
