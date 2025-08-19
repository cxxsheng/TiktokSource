package com.larus.business.markdown.api.extplugin.html;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class HtmlCssStyle {
    public final HtmlCssStyleTheme LIZ;
    public final HtmlCssStyleTheme LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HtmlCssStyle)) {
            return false;
        }
        HtmlCssStyle htmlCssStyle = (HtmlCssStyle) obj;
        return Intrinsics.areEqual(this.LIZ, htmlCssStyle.LIZ) && Intrinsics.areEqual(this.LIZIZ, htmlCssStyle.LIZIZ);
    }

    public final int hashCode() {
        HtmlCssStyleTheme htmlCssStyleTheme = this.LIZ;
        int iHashCode = (htmlCssStyleTheme == null ? 0 : htmlCssStyleTheme.hashCode()) * 31;
        HtmlCssStyleTheme htmlCssStyleTheme2 = this.LIZIZ;
        return iHashCode + (htmlCssStyleTheme2 != null ? htmlCssStyleTheme2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HtmlCssStyle(lightTheme=");
        sb.append(this.LIZ);
        sb.append(", darkTheme=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public HtmlCssStyle() {
        this(null, null);
    }

    public HtmlCssStyle(HtmlCssStyleTheme htmlCssStyleTheme, HtmlCssStyleTheme htmlCssStyleTheme2) {
        this.LIZ = htmlCssStyleTheme;
        this.LIZIZ = htmlCssStyleTheme2;
    }
}
