package com.larus.business.markdown.api.extplugin.html;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class HtmlCssStyleTheme {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HtmlCssStyleTheme)) {
            return false;
        }
        HtmlCssStyleTheme htmlCssStyleTheme = (HtmlCssStyleTheme) obj;
        return Intrinsics.areEqual(this.LIZ, htmlCssStyleTheme.LIZ) && Intrinsics.areEqual(this.LIZIZ, htmlCssStyleTheme.LIZIZ) && Intrinsics.areEqual(this.LIZJ, htmlCssStyleTheme.LIZJ) && Intrinsics.areEqual(this.LIZLLL, htmlCssStyleTheme.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HtmlCssStyleTheme(color=");
        sb.append(this.LIZ);
        sb.append(", backgroundColor=");
        sb.append(this.LIZIZ);
        sb.append(", fontStyle=");
        sb.append(this.LIZJ);
        sb.append(", fontWeight=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public HtmlCssStyleTheme() {
        this(null, null, null, null);
    }

    public HtmlCssStyleTheme(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
