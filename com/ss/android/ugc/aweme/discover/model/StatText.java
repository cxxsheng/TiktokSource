package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StatText {

    @SerializedName("text")
    public String numberText;

    @SerializedName("color")
    public String textColor;

    @SerializedName("font")
    public float textFont;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatText)) {
            return false;
        }
        StatText statText = (StatText) obj;
        return Intrinsics.areEqual(this.textColor, statText.textColor) && Intrinsics.areEqual(this.numberText, statText.numberText) && Float.compare(this.textFont, statText.textFont) == 0;
    }

    public final int hashCode() {
        String str = this.textColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.numberText;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.textFont);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatText(textColor=");
        sb.append(this.textColor);
        sb.append(", numberText=");
        sb.append(this.numberText);
        sb.append(", textFont=");
        sb.append(this.textFont);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public StatText() {
        this("", "", 0.0f);
    }

    public StatText(String str, String str2, float f) {
        this.textColor = str;
        this.numberText = str2;
        this.textFont = f;
    }
}
