package com.bytedance.android.shopping.mall.homepage.card.flexible.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ProductSpecialData {

    @SerializedName("ad")
    public final AdData ad;

    public final ProductSpecialData copy(AdData adData) {
        return new ProductSpecialData(adData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProductSpecialData) && Intrinsics.areEqual(this.ad, ((ProductSpecialData) obj).ad);
    }

    public int hashCode() {
        AdData adData = this.ad;
        if (adData == null) {
            return 0;
        }
        return adData.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductSpecialData(ad=");
        sb.append(this.ad);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AdData getAd() {
        return this.ad;
    }

    public ProductSpecialData() {
        this(null);
    }

    public ProductSpecialData(AdData adData) {
        this.ad = adData;
    }
}
