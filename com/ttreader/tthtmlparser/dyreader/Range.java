package com.ttreader.tthtmlparser.dyreader;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class Range {
    public final int length;
    public final int location;

    public int start() {
        return this.location;
    }

    public int end() {
        return this.location + this.length;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Range{location=");
        sb.append(this.location);
        sb.append(", length=");
        sb.append(this.length);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Range(int i, int i2) {
        this.location = i;
        this.length = i2;
    }
}
