package com.ss.android.ugc.aweme.search.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ColorModel implements Serializable {

    @SerializedName("dark")
    public final String dark;

    @SerializedName("light")
    public final String light;

    public final ColorModel copy(String str, String str2) {
        return new ColorModel(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorModel)) {
            return false;
        }
        ColorModel colorModel = (ColorModel) obj;
        return Intrinsics.areEqual(this.light, colorModel.light) && Intrinsics.areEqual(this.dark, colorModel.dark);
    }

    public int hashCode() {
        String str = this.light;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dark;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColorModel(light=");
        sb.append(this.light);
        sb.append(", dark=");
        sb.append(this.dark);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDark() {
        return this.dark;
    }

    public final String getLight() {
        return this.light;
    }

    public ColorModel() {
        this(null, null);
    }

    public ColorModel(String str, String str2) {
        this.light = str;
        this.dark = str2;
    }
}
