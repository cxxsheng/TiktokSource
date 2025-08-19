package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class IconText implements Serializable {

    @SerializedName("argb")
    public final String argb;

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("is_bold")
    public final Boolean isBold;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("word_size")
    public final Float wordSize;

    @SerializedName("words")
    public final String words;

    public final IconText copy(String str, String str2, String str3, String str4, Float f, Boolean bool) {
        return new IconText(str, str2, str3, str4, f, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconText)) {
            return false;
        }
        IconText iconText = (IconText) obj;
        return Intrinsics.areEqual(this.backgroundColor, iconText.backgroundColor) && Intrinsics.areEqual(this.textColor, iconText.textColor) && Intrinsics.areEqual(this.argb, iconText.argb) && Intrinsics.areEqual(this.words, iconText.words) && Intrinsics.areEqual((Object) this.wordSize, (Object) iconText.wordSize) && Intrinsics.areEqual(this.isBold, iconText.isBold);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.argb;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.words;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f = this.wordSize;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Boolean bool = this.isBold;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconText(backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", argb=");
        sb.append(this.argb);
        sb.append(", words=");
        sb.append(this.words);
        sb.append(", wordSize=");
        sb.append(this.wordSize);
        sb.append(", isBold=");
        sb.append(this.isBold);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getArgb() {
        return this.argb;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Float getWordSize() {
        return this.wordSize;
    }

    public final String getWords() {
        return this.words;
    }

    public final Boolean isBold() {
        return this.isBold;
    }

    public IconText() {
        this(null, null, null, null, null, null);
    }

    public IconText(String str, String str2, String str3, String str4, Float f, Boolean bool) {
        this.backgroundColor = str;
        this.textColor = str2;
        this.argb = str3;
        this.words = str4;
        this.wordSize = f;
        this.isBold = bool;
    }
}
