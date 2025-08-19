package com.ss.android.ugc.aweme.o.videocolouring.utils;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BitmapColoring {
    public final String color;

    public final BitmapColoring copy(String str) {
        return new BitmapColoring(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BitmapColoring) && Intrinsics.areEqual(this.color, ((BitmapColoring) obj).color);
    }

    public int hashCode() {
        String str = this.color;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BitmapColoring(color=");
        sb.append(this.color);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.color;
    }

    public BitmapColoring() {
        this("");
    }

    public BitmapColoring(String str) {
        this.color = str;
    }
}
