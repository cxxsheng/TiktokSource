package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TagIcon implements Serializable {

    @SerializedName("height")
    public final String iconHeight;

    @SerializedName("uri")
    public final String iconUrl;

    public final TagIcon copy(String str, String str2) {
        return new TagIcon(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagIcon)) {
            return false;
        }
        TagIcon tagIcon = (TagIcon) obj;
        return Intrinsics.areEqual(this.iconUrl, tagIcon.iconUrl) && Intrinsics.areEqual(this.iconHeight, tagIcon.iconHeight);
    }

    public int hashCode() {
        String str = this.iconUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.iconHeight;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagIcon(iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", iconHeight=");
        sb.append(this.iconHeight);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getIconHeight() {
        return this.iconHeight;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public TagIcon() {
        this(null, null);
    }

    public TagIcon(String str, String str2) {
        this.iconUrl = str;
        this.iconHeight = str2;
    }
}
