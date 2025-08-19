package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GradientStruct implements Serializable {

    @SerializedName("end_color")
    public final String endColor;

    @SerializedName("start_color")
    public final String startColor;

    public final GradientStruct copy(String str, String str2) {
        return new GradientStruct(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GradientStruct)) {
            return false;
        }
        GradientStruct gradientStruct = (GradientStruct) obj;
        return Intrinsics.areEqual(this.startColor, gradientStruct.startColor) && Intrinsics.areEqual(this.endColor, gradientStruct.endColor);
    }

    public int hashCode() {
        String str = this.startColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.endColor;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GradientStruct(startColor=");
        sb.append(this.startColor);
        sb.append(", endColor=");
        sb.append(this.endColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEndColor() {
        return this.endColor;
    }

    public final String getStartColor() {
        return this.startColor;
    }

    public GradientStruct() {
        this(null, null);
    }

    public GradientStruct(String str, String str2) {
        this.startColor = str;
        this.endColor = str2;
    }
}
