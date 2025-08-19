package com.bytedance.android.shopping.anchorv4.dto.elements;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.FontStyle;
import com.bytedance.android.shopping.anchorv4.dto.base.Highlight;
import com.bytedance.android.shopping.anchorv4.dto.base.Link;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TextElement implements Serializable {

    @SerializedName("action")
    public final Action action;

    @SerializedName("font_style")
    public FontStyle fontStyle;

    @SerializedName("highlights")
    public final List<Highlight> highlights;

    @SerializedName("link")
    public final Link link;

    @SerializedName("states")
    public final List<TextElement> states;

    @SerializedName("status_id")
    public final String statusId;

    @SerializedName("tag")
    public final String tag;

    @SerializedName("text")
    public String text;

    @SerializedName("text_gravity")
    public final int textGravity;

    @SerializedName("truncate")
    public final String truncate;

    public final TextElement copy(Action action, FontStyle fontStyle, String str, Link link, List<Highlight> list, String str2, List<TextElement> list2, String str3, int i, String truncate) {
        Intrinsics.checkNotNullParameter(truncate, "truncate");
        return new TextElement(action, fontStyle, str, link, list, str2, list2, str3, i, truncate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextElement)) {
            return false;
        }
        TextElement textElement = (TextElement) obj;
        return Intrinsics.areEqual(this.action, textElement.action) && Intrinsics.areEqual(this.fontStyle, textElement.fontStyle) && Intrinsics.areEqual(this.text, textElement.text) && Intrinsics.areEqual(this.link, textElement.link) && Intrinsics.areEqual(this.highlights, textElement.highlights) && Intrinsics.areEqual(this.statusId, textElement.statusId) && Intrinsics.areEqual(this.states, textElement.states) && Intrinsics.areEqual(this.tag, textElement.tag) && this.textGravity == textElement.textGravity && Intrinsics.areEqual(this.truncate, textElement.truncate);
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        FontStyle fontStyle = this.fontStyle;
        int iHashCode2 = (iHashCode + (fontStyle == null ? 0 : fontStyle.hashCode())) * 31;
        String str = this.text;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Link link = this.link;
        int iHashCode4 = (iHashCode3 + (link == null ? 0 : link.hashCode())) * 31;
        List<Highlight> list = this.highlights;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.statusId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<TextElement> list2 = this.states;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.tag;
        return ((((iHashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.textGravity) * 31) + this.truncate.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextElement(action=");
        sb.append(this.action);
        sb.append(", fontStyle=");
        sb.append(this.fontStyle);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", link=");
        sb.append(this.link);
        sb.append(", highlights=");
        sb.append(this.highlights);
        sb.append(", statusId=");
        sb.append(this.statusId);
        sb.append(", states=");
        sb.append(this.states);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(", textGravity=");
        sb.append(this.textGravity);
        sb.append(", truncate=");
        sb.append(this.truncate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Action getAction() {
        return this.action;
    }

    public final FontStyle getFontStyle() {
        return this.fontStyle;
    }

    public final List<Highlight> getHighlights() {
        return this.highlights;
    }

    public final Link getLink() {
        return this.link;
    }

    public final List<TextElement> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getText() {
        return this.text;
    }

    public final int getTextGravity() {
        return this.textGravity;
    }

    public final String getTruncate() {
        return this.truncate;
    }

    public TextElement() {
        this(null, null, null, null, null, null, null, null, 0, "end");
    }

    public final void setFontStyle(FontStyle fontStyle) {
        this.fontStyle = fontStyle;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public TextElement(Action action, FontStyle fontStyle, String str, Link link, List<Highlight> list, String str2, List<TextElement> list2, String str3, int i, String truncate) {
        Intrinsics.checkNotNullParameter(truncate, "truncate");
        this.action = action;
        this.fontStyle = fontStyle;
        this.text = str;
        this.link = link;
        this.highlights = list;
        this.statusId = str2;
        this.states = list2;
        this.tag = str3;
        this.textGravity = i;
        this.truncate = truncate;
    }
}
