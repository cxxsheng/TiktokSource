package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ActivityAlbumMediaTag implements Serializable {

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    public final ActivityAlbumMediaTag copy(String str, String str2, String str3) {
        return new ActivityAlbumMediaTag(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityAlbumMediaTag)) {
            return false;
        }
        ActivityAlbumMediaTag activityAlbumMediaTag = (ActivityAlbumMediaTag) obj;
        return Intrinsics.areEqual(this.text, activityAlbumMediaTag.text) && Intrinsics.areEqual(this.textColor, activityAlbumMediaTag.textColor) && Intrinsics.areEqual(this.bgColor, activityAlbumMediaTag.bgColor);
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
        sb.append("ActivityAlbumMediaTag(text=");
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

    public ActivityAlbumMediaTag() {
        this("", "", "");
    }

    public ActivityAlbumMediaTag(String str, String str2, String str3) {
        this.text = str;
        this.textColor = str2;
        this.bgColor = str3;
    }
}
