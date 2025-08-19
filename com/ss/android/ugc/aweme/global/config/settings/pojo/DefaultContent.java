package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DefaultContent {

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color")
    public final String textColor;

    public final DefaultContent copy(String str, String str2, String str3) {
        return new DefaultContent(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefaultContent)) {
            return false;
        }
        DefaultContent defaultContent = (DefaultContent) obj;
        return Intrinsics.areEqual(this.text, defaultContent.text) && Intrinsics.areEqual(this.textColor, defaultContent.textColor) && Intrinsics.areEqual(this.bgColor, defaultContent.bgColor);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bgColor;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultContent(text=");
        sb.append(this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", bgColor=");
        sb.append(this.bgColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final DefaultContent deepCopy() {
        return new DefaultContent(this.text, this.textColor, this.bgColor);
    }

    public final void setText(String str) {
        this.text = str;
    }

    public DefaultContent(String str, String str2, String str3) {
        this.text = str;
        this.textColor = str2;
        this.bgColor = str3;
    }
}
