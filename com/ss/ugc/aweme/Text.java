package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class Text implements Serializable {

    @SerializedName("color")
    public final String color;

    @SerializedName("font")
    public final int font;

    @SerializedName("is_bold")
    public final int isBold;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final int type;

    public final Text copy(String str, String str2, int i, int i2, int i3) {
        return new Text(str, str2, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Text)) {
            return false;
        }
        Text text = (Text) obj;
        return Intrinsics.areEqual(this.text, text.text) && Intrinsics.areEqual(this.color, text.color) && this.font == text.font && this.isBold == text.isBold && this.type == text.type;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.font) * 31) + this.isBold) * 31) + this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Text(text=");
        sb.append(this.text);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(", font=");
        sb.append(this.font);
        sb.append(", isBold=");
        sb.append(this.isBold);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.color;
    }

    public final int getFont() {
        return this.font;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public final int isBold() {
        return this.isBold;
    }

    public final boolean isBoldStyle() {
        if (this.type == 1) {
            return true;
        }
        return false;
    }

    public final boolean isTitleText() {
        if (this.type == 1) {
            return true;
        }
        return false;
    }

    public final boolean isSubText() {
        if (this.type == 2) {
            return true;
        }
        return false;
    }

    public Text() {
        this(null, null, 0, 0, 0);
    }

    public Text(String str, String str2, int i, int i2, int i3) {
        this.text = str;
        this.color = str2;
        this.font = i;
        this.isBold = i2;
        this.type = i3;
    }
}
