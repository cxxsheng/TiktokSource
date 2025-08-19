package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiBannerTitle implements Serializable {
    public final String text;

    public final PoiBannerTitle copy(String str) {
        return new PoiBannerTitle(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiBannerTitle) && Intrinsics.areEqual(this.text, ((PoiBannerTitle) obj).text);
    }

    public int hashCode() {
        String str = this.text;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiBannerTitle(text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getText() {
        return this.text;
    }

    public PoiBannerTitle() {
        this(null);
    }

    public PoiBannerTitle(String str) {
        this.text = str;
    }
}
