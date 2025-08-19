package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Tag {

    @SerializedName("schema")
    public String scheme;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color")
    public String textColor;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tag)) {
            return false;
        }
        Tag tag = (Tag) obj;
        return Intrinsics.areEqual(this.textColor, tag.textColor) && Intrinsics.areEqual(this.text, tag.text) && Intrinsics.areEqual(this.scheme, tag.scheme);
    }

    public final int hashCode() {
        String str = this.textColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.scheme;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Tag(textColor=");
        sb.append(this.textColor);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", scheme=");
        sb.append(this.scheme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public Tag() {
        this("", "", "");
    }

    public Tag(String str, String str2, String str3) {
        this.textColor = str;
        this.text = str2;
        this.scheme = str3;
    }
}
