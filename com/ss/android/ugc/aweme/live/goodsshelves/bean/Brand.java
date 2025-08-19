package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Brand implements Serializable {

    @SerializedName("brand_id")
    public final String brandId;

    @SerializedName("brand_name")
    public final String brandName;

    public final Brand copy(String str, String str2) {
        return new Brand(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Brand)) {
            return false;
        }
        Brand brand = (Brand) obj;
        return Intrinsics.areEqual(this.brandId, brand.brandId) && Intrinsics.areEqual(this.brandName, brand.brandName);
    }

    public int hashCode() {
        String str = this.brandId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.brandName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Brand(brandId=");
        sb.append(this.brandId);
        sb.append(", brandName=");
        sb.append(this.brandName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBrandId() {
        return this.brandId;
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public Brand() {
        this(null, null);
    }

    public Brand(String str, String str2) {
        this.brandId = str;
        this.brandName = str2;
    }
}
