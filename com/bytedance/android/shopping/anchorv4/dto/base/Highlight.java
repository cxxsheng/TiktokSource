package com.bytedance.android.shopping.anchorv4.dto.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Highlight implements Serializable {

    @SerializedName("end")
    public final Integer end;

    @SerializedName("highlight_style")
    public final FontStyle highlightStyle;

    @SerializedName("link")
    public final Link link;

    @SerializedName("start")
    public final Integer start;

    public final Highlight copy(Integer num, Integer num2, FontStyle fontStyle, Link link) {
        return new Highlight(num, num2, fontStyle, link);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Highlight)) {
            return false;
        }
        Highlight highlight = (Highlight) obj;
        return Intrinsics.areEqual(this.start, highlight.start) && Intrinsics.areEqual(this.end, highlight.end) && Intrinsics.areEqual(this.highlightStyle, highlight.highlightStyle) && Intrinsics.areEqual(this.link, highlight.link);
    }

    public int hashCode() {
        Integer num = this.start;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.end;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        FontStyle fontStyle = this.highlightStyle;
        int iHashCode3 = (iHashCode2 + (fontStyle == null ? 0 : fontStyle.hashCode())) * 31;
        Link link = this.link;
        return iHashCode3 + (link != null ? link.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Highlight(start=");
        sb.append(this.start);
        sb.append(", end=");
        sb.append(this.end);
        sb.append(", highlightStyle=");
        sb.append(this.highlightStyle);
        sb.append(", link=");
        sb.append(this.link);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getEnd() {
        return this.end;
    }

    public final FontStyle getHighlightStyle() {
        return this.highlightStyle;
    }

    public final Link getLink() {
        return this.link;
    }

    public final Integer getStart() {
        return this.start;
    }

    public Highlight() {
        this(null, null, null, null);
    }

    public Highlight(Integer num, Integer num2, FontStyle fontStyle, Link link) {
        this.start = num;
        this.end = num2;
        this.highlightStyle = fontStyle;
        this.link = link;
    }
}
