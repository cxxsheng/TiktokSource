package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AwemeActivityContent implements Serializable {

    @SerializedName("color")
    public final String color;

    @SerializedName("size")
    public final String size;

    @SerializedName("text")
    public final String text;

    public final AwemeActivityContent copy(String str, String str2, String str3) {
        return new AwemeActivityContent(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeActivityContent)) {
            return false;
        }
        AwemeActivityContent awemeActivityContent = (AwemeActivityContent) obj;
        return Intrinsics.areEqual(this.text, awemeActivityContent.text) && Intrinsics.areEqual(this.color, awemeActivityContent.color) && Intrinsics.areEqual(this.size, awemeActivityContent.size);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.size;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeActivityContent(text=");
        sb.append(this.text);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getText() {
        return this.text;
    }

    public AwemeActivityContent() {
        this(null, null, null);
    }

    public AwemeActivityContent(String str, String str2, String str3) {
        this.text = str;
        this.color = str2;
        this.size = str3;
    }
}
