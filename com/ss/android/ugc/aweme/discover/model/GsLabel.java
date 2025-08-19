package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GsLabel implements Serializable {

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    public final GsLabel copy(String str, String str2, String str3) {
        return new GsLabel(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GsLabel)) {
            return false;
        }
        GsLabel gsLabel = (GsLabel) obj;
        return Intrinsics.areEqual(this.text, gsLabel.text) && Intrinsics.areEqual(this.textColor, gsLabel.textColor) && Intrinsics.areEqual(this.backgroundColor, gsLabel.backgroundColor);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundColor;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GsLabel(text=");
        sb.append(this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public GsLabel() {
        this(null, null, null);
    }

    public GsLabel(String str, String str2, String str3) {
        this.text = str;
        this.textColor = str2;
        this.backgroundColor = str3;
    }
}
