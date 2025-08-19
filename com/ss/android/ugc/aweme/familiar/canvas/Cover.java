package com.ss.android.ugc.aweme.familiar.canvas;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Cover implements Serializable {
    public final float height;
    public final String path;
    public final float width;

    public final Cover copy(String str, float f, float f2) {
        return new Cover(str, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cover)) {
            return false;
        }
        Cover cover = (Cover) obj;
        return Intrinsics.areEqual(this.path, cover.path) && Float.compare(this.width, cover.width) == 0 && Float.compare(this.height, cover.height) == 0;
    }

    public int hashCode() {
        String str = this.path;
        return ((((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.width)) * 31) + Float.floatToIntBits(this.height);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cover(path=");
        sb.append(this.path);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float getHeight() {
        return this.height;
    }

    public final String getPath() {
        return this.path;
    }

    public final float getWidth() {
        return this.width;
    }

    public Cover(String str, float f, float f2) {
        this.path = str;
        this.width = f;
        this.height = f2;
    }
}
