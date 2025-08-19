package com.bytedance.android.livesdk.livecommerce.skin.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLiveSkinPriceUIConfig extends AbsECLiveSkinBaseUIConfig {

    @SerializedName("color")
    public final List<String> color;

    @SerializedName("decimal_font_size")
    public final int decimalFontSize;

    @SerializedName("integer_font_size")
    public final int integerFontSize;

    @SerializedName("prefix_font_size")
    public final int prefixFontSize;

    @SerializedName("radius")
    public final List<Integer> radius;

    @SerializedName("suffix_font_size")
    public final int suffixFontSize;

    @SerializedName("dollar_tag_font_size")
    public final int yuanTagFontSize;

    public final ECLiveSkinPriceUIConfig copy(int i, int i2, int i3, int i4, int i5, List<String> list, List<Integer> list2) {
        return new ECLiveSkinPriceUIConfig(i, i2, i3, i4, i5, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECLiveSkinPriceUIConfig)) {
            return false;
        }
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfig = (ECLiveSkinPriceUIConfig) obj;
        return this.yuanTagFontSize == eCLiveSkinPriceUIConfig.yuanTagFontSize && this.integerFontSize == eCLiveSkinPriceUIConfig.integerFontSize && this.decimalFontSize == eCLiveSkinPriceUIConfig.decimalFontSize && this.prefixFontSize == eCLiveSkinPriceUIConfig.prefixFontSize && this.suffixFontSize == eCLiveSkinPriceUIConfig.suffixFontSize && Intrinsics.areEqual(this.color, eCLiveSkinPriceUIConfig.color) && Intrinsics.areEqual(this.radius, eCLiveSkinPriceUIConfig.radius);
    }

    public int hashCode() {
        int i = ((((((((this.yuanTagFontSize * 31) + this.integerFontSize) * 31) + this.decimalFontSize) * 31) + this.prefixFontSize) * 31) + this.suffixFontSize) * 31;
        List<String> list = this.color;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.radius;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveSkinPriceUIConfig(yuanTagFontSize=");
        sb.append(this.yuanTagFontSize);
        sb.append(", integerFontSize=");
        sb.append(this.integerFontSize);
        sb.append(", decimalFontSize=");
        sb.append(this.decimalFontSize);
        sb.append(", prefixFontSize=");
        sb.append(this.prefixFontSize);
        sb.append(", suffixFontSize=");
        sb.append(this.suffixFontSize);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getColor() {
        return this.color;
    }

    public final int getDecimalFontSize() {
        return this.decimalFontSize;
    }

    public final int getIntegerFontSize() {
        return this.integerFontSize;
    }

    public final int getPrefixFontSize() {
        return this.prefixFontSize;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.skin.model.AbsECLiveSkinBaseUIConfig
    public List<Integer> getRadius() {
        return this.radius;
    }

    public final int getSuffixFontSize() {
        return this.suffixFontSize;
    }

    public final int getYuanTagFontSize() {
        return this.yuanTagFontSize;
    }

    public ECLiveSkinPriceUIConfig() {
        this(0, 0, 0, 0, 0, null, null);
    }

    public ECLiveSkinPriceUIConfig(int i, int i2, int i3, int i4, int i5, List<String> list, List<Integer> list2) {
        this.yuanTagFontSize = i;
        this.integerFontSize = i2;
        this.decimalFontSize = i3;
        this.prefixFontSize = i4;
        this.suffixFontSize = i5;
        this.color = list;
        this.radius = list2;
    }
}
