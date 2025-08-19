package com.bytedance.locallife.tempo2.node;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FontFace {
    public final String name;
    public final List<FontResource> src;

    public final FontFace copy(String name, List<FontResource> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new FontFace(name, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FontFace)) {
            return false;
        }
        FontFace fontFace = (FontFace) obj;
        return Intrinsics.areEqual(this.name, fontFace.name) && Intrinsics.areEqual(this.src, fontFace.src);
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        List<FontResource> list = this.src;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FontFace(name=");
        sb.append(this.name);
        sb.append(", src=");
        sb.append(this.src);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getName() {
        return this.name;
    }

    public final List<FontResource> getSrc() {
        return this.src;
    }

    public FontFace() {
        this("", null);
    }

    public FontFace(String name, List<FontResource> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.src = list;
    }
}
