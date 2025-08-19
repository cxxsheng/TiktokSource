package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class TextConfig implements Serializable {

    @SerializedName("is_bold")
    public final Boolean isBold;

    @SerializedName("text_color")
    public final ColorConfig textColor;

    @SerializedName("text_content")
    public final String textContent;

    @SerializedName("text_size")
    public final Float textSize;

    public final TextConfig copy(String str, Float f, ColorConfig colorConfig, Boolean bool) {
        return new TextConfig(str, f, colorConfig, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextConfig)) {
            return false;
        }
        TextConfig textConfig = (TextConfig) obj;
        return Intrinsics.areEqual(this.textContent, textConfig.textContent) && Intrinsics.areEqual((Object) this.textSize, (Object) textConfig.textSize) && Intrinsics.areEqual(this.textColor, textConfig.textColor) && Intrinsics.areEqual(this.isBold, textConfig.isBold);
    }

    public int hashCode() {
        String str = this.textContent;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.textSize;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        ColorConfig colorConfig = this.textColor;
        int iHashCode3 = (iHashCode2 + (colorConfig == null ? 0 : colorConfig.hashCode())) * 31;
        Boolean bool = this.isBold;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextConfig(textContent=");
        sb.append(this.textContent);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", isBold=");
        sb.append(this.isBold);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ColorConfig getTextColor() {
        return this.textColor;
    }

    public final String getTextContent() {
        return this.textContent;
    }

    public final Float getTextSize() {
        return this.textSize;
    }

    public final Boolean isBold() {
        return this.isBold;
    }

    public TextConfig() {
        this(null, Float.valueOf(0.0f), null, Boolean.FALSE);
    }

    public TextConfig(String str, Float f, ColorConfig colorConfig, Boolean bool) {
        this.textContent = str;
        this.textSize = f;
        this.textColor = colorConfig;
        this.isBold = bool;
    }
}
