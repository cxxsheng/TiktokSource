package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CardBorder implements Serializable {

    @SerializedName("border_radius")
    public final Integer borderRadius;

    @SerializedName("border_width")
    public final Integer borderWidth;

    @SerializedName("color")
    public final String color;

    public final CardBorder copy(String str, Integer num, Integer num2) {
        return new CardBorder(str, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardBorder)) {
            return false;
        }
        CardBorder cardBorder = (CardBorder) obj;
        return Intrinsics.areEqual(this.color, cardBorder.color) && Intrinsics.areEqual(this.borderRadius, cardBorder.borderRadius) && Intrinsics.areEqual(this.borderWidth, cardBorder.borderWidth);
    }

    public int hashCode() {
        String str = this.color;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.borderRadius;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.borderWidth;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardBorder(color=");
        sb.append(this.color);
        sb.append(", borderRadius=");
        sb.append(this.borderRadius);
        sb.append(", borderWidth=");
        sb.append(this.borderWidth);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBorderRadius() {
        return this.borderRadius;
    }

    public final Integer getBorderWidth() {
        return this.borderWidth;
    }

    public final String getColor() {
        return this.color;
    }

    public CardBorder() {
        this(null, null, null);
    }

    public CardBorder(String str, Integer num, Integer num2) {
        this.color = str;
        this.borderRadius = num;
        this.borderWidth = num2;
    }
}
