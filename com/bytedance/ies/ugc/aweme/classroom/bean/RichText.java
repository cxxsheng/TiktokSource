package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RichText implements Serializable {

    @SerializedName("is_bold")
    public final boolean isBold;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("text_size")
    public final Integer textSize;

    public final RichText copy(String str, Integer num, String str2, boolean z) {
        return new RichText(str, num, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RichText)) {
            return false;
        }
        RichText richText = (RichText) obj;
        return Intrinsics.areEqual(this.text, richText.text) && Intrinsics.areEqual(this.textSize, richText.textSize) && Intrinsics.areEqual(this.textColor, richText.textColor) && this.isBold == richText.isBold;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.textSize;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.textColor;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.isBold ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RichText(text=");
        sb.append(this.text);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", isBold=");
        sb.append(this.isBold);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Integer getTextSize() {
        return this.textSize;
    }

    public final boolean isBold() {
        return this.isBold;
    }

    public RichText() {
        this(null, null, null, false);
    }

    public RichText(String str, Integer num, String str2, boolean z) {
        this.text = str;
        this.textSize = num;
        this.textColor = str2;
        this.isBold = z;
    }
}
