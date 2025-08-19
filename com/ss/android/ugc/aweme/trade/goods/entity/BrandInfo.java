package com.ss.android.ugc.aweme.trade.goods.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BrandInfo implements Serializable {

    @SerializedName("brand_name")
    public final String brandName;

    public final BrandInfo copy(String str) {
        return new BrandInfo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BrandInfo) && Intrinsics.areEqual(this.brandName, ((BrandInfo) obj).brandName);
    }

    public int hashCode() {
        String str = this.brandName;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrandInfo(brandName=");
        sb.append(this.brandName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public BrandInfo() {
        this(null);
    }

    public BrandInfo(String str) {
        this.brandName = str;
    }
}
