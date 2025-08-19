package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TagTextConf implements Serializable {

    @SerializedName("text")
    public final String text;

    @SerializedName("text_bg")
    public final String textBg;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("text_size")
    public final Float textSize;

    public final TagTextConf copy(String str, Float f, String str2, String str3) {
        return new TagTextConf(str, f, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagTextConf)) {
            return false;
        }
        TagTextConf tagTextConf = (TagTextConf) obj;
        return Intrinsics.areEqual(this.text, tagTextConf.text) && Intrinsics.areEqual((Object) this.textSize, (Object) tagTextConf.textSize) && Intrinsics.areEqual(this.textColor, tagTextConf.textColor) && Intrinsics.areEqual(this.textBg, tagTextConf.textBg);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.textSize;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textBg;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagTextConf(text=");
        sb.append(this.text);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", textBg=");
        sb.append(this.textBg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextBg() {
        return this.textBg;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Float getTextSize() {
        return this.textSize;
    }

    public TagTextConf() {
        this(null, null, null, null);
    }

    public TagTextConf(String str, Float f, String str2, String str3) {
        this.text = str;
        this.textSize = f;
        this.textColor = str2;
        this.textBg = str3;
    }
}
