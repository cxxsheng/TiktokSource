package com.ss.android.ugc.aweme.discover.commodity.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SegmentsData implements Serializable {

    @SerializedName("words")
    public final String tagText;

    @SerializedName("argb")
    public final String tagTextColor;

    public final SegmentsData copy(String str, String str2) {
        return new SegmentsData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SegmentsData)) {
            return false;
        }
        SegmentsData segmentsData = (SegmentsData) obj;
        return Intrinsics.areEqual(this.tagText, segmentsData.tagText) && Intrinsics.areEqual(this.tagTextColor, segmentsData.tagTextColor);
    }

    public int hashCode() {
        String str = this.tagText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tagTextColor;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SegmentsData(tagText=");
        sb.append(this.tagText);
        sb.append(", tagTextColor=");
        sb.append(this.tagTextColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTagText() {
        return this.tagText;
    }

    public final String getTagTextColor() {
        return this.tagTextColor;
    }

    public SegmentsData() {
        this(null, null);
    }

    public SegmentsData(String str, String str2) {
        this.tagText = str;
        this.tagTextColor = str2;
    }
}
