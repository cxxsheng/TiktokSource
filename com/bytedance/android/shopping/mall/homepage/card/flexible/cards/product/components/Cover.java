package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class Cover {

    @SerializedName("pierced_src")
    public final String piercedSrc;

    @SerializedName("src")
    public final String src;

    @SerializedName("client_style")
    public final ProductStyle style;

    public final Cover copy(String str, String str2, ProductStyle productStyle) {
        return new Cover(str, str2, productStyle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cover)) {
            return false;
        }
        Cover cover = (Cover) obj;
        return Intrinsics.areEqual(this.src, cover.src) && Intrinsics.areEqual(this.piercedSrc, cover.piercedSrc) && Intrinsics.areEqual(this.style, cover.style);
    }

    public int hashCode() {
        String str = this.src;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.piercedSrc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ProductStyle productStyle = this.style;
        return iHashCode2 + (productStyle != null ? productStyle.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cover(src=");
        sb.append(this.src);
        sb.append(", piercedSrc=");
        sb.append(this.piercedSrc);
        sb.append(", style=");
        sb.append(this.style);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPiercedSrc() {
        return this.piercedSrc;
    }

    public final String getSrc() {
        return this.src;
    }

    public final ProductStyle getStyle() {
        return this.style;
    }

    public Cover() {
        this(null, null, null);
    }

    public Cover(String str, String str2, ProductStyle productStyle) {
        this.src = str;
        this.piercedSrc = str2;
        this.style = productStyle;
    }
}
