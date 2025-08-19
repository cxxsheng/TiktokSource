package com.ss.android.ugc.aweme.subtitle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class UpdateTextMaterialParam implements Serializable {

    @SerializedName("borderColor")
    public final String borderColor;

    @SerializedName("borderWidth")
    public final Double borderWidth;

    @SerializedName("color")
    public final String color;

    @SerializedName("fontSize")
    public final int fontSize;

    @SerializedName("hasShadow")
    public final Boolean hasShadow;

    @SerializedName("shadowAlpha")
    public final Float shadowAlpha;

    @SerializedName("shadowAngle")
    public final Integer shadowAngle;

    @SerializedName("shadowColor")
    public final String shadowColor;

    @SerializedName("shadowDistance")
    public final Integer shadowDistance;

    public final UpdateTextMaterialParam copy(String str, int i, Boolean bool, String str2, Float f, Integer num, Integer num2, String str3, Double d) {
        return new UpdateTextMaterialParam(str, i, bool, str2, f, num, num2, str3, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateTextMaterialParam)) {
            return false;
        }
        UpdateTextMaterialParam updateTextMaterialParam = (UpdateTextMaterialParam) obj;
        return Intrinsics.areEqual(this.color, updateTextMaterialParam.color) && this.fontSize == updateTextMaterialParam.fontSize && Intrinsics.areEqual(this.hasShadow, updateTextMaterialParam.hasShadow) && Intrinsics.areEqual(this.shadowColor, updateTextMaterialParam.shadowColor) && Intrinsics.areEqual((Object) this.shadowAlpha, (Object) updateTextMaterialParam.shadowAlpha) && Intrinsics.areEqual(this.shadowAngle, updateTextMaterialParam.shadowAngle) && Intrinsics.areEqual(this.shadowDistance, updateTextMaterialParam.shadowDistance) && Intrinsics.areEqual(this.borderColor, updateTextMaterialParam.borderColor) && Intrinsics.areEqual((Object) this.borderWidth, (Object) updateTextMaterialParam.borderWidth);
    }

    public int hashCode() {
        String str = this.color;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.fontSize) * 31;
        Boolean bool = this.hasShadow;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.shadowColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.shadowAlpha;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.shadowAngle;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.shadowDistance;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.borderColor;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d = this.borderWidth;
        return iHashCode7 + (d != null ? d.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateTextMaterialParam(color=");
        sb.append(this.color);
        sb.append(", fontSize=");
        sb.append(this.fontSize);
        sb.append(", hasShadow=");
        sb.append(this.hasShadow);
        sb.append(", shadowColor=");
        sb.append(this.shadowColor);
        sb.append(", shadowAlpha=");
        sb.append(this.shadowAlpha);
        sb.append(", shadowAngle=");
        sb.append(this.shadowAngle);
        sb.append(", shadowDistance=");
        sb.append(this.shadowDistance);
        sb.append(", borderColor=");
        sb.append(this.borderColor);
        sb.append(", borderWidth=");
        sb.append(this.borderWidth);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final Double getBorderWidth() {
        return this.borderWidth;
    }

    public final String getColor() {
        return this.color;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final Boolean getHasShadow() {
        return this.hasShadow;
    }

    public final Float getShadowAlpha() {
        return this.shadowAlpha;
    }

    public final Integer getShadowAngle() {
        return this.shadowAngle;
    }

    public final String getShadowColor() {
        return this.shadowColor;
    }

    public final Integer getShadowDistance() {
        return this.shadowDistance;
    }

    public UpdateTextMaterialParam(String str, int i, Boolean bool, String str2, Float f, Integer num, Integer num2, String str3, Double d) {
        this.color = str;
        this.fontSize = i;
        this.hasShadow = bool;
        this.shadowColor = str2;
        this.shadowAlpha = f;
        this.shadowAngle = num;
        this.shadowDistance = num2;
        this.borderColor = str3;
        this.borderWidth = d;
    }
}
