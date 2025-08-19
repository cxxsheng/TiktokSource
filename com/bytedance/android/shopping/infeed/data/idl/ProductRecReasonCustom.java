package com.bytedance.android.shopping.infeed.data.idl;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ProductRecReasonCustom {

    @SerializedName("header_flag")
    public final String headerFlag;

    public final ProductRecReasonCustom copy(String str) {
        return new ProductRecReasonCustom(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProductRecReasonCustom) && Intrinsics.areEqual(this.headerFlag, ((ProductRecReasonCustom) obj).headerFlag);
    }

    public int hashCode() {
        String str = this.headerFlag;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductRecReasonCustom(headerFlag=");
        sb.append(this.headerFlag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHeaderFlag() {
        return this.headerFlag;
    }

    public ProductRecReasonCustom() {
        this(null);
    }

    public ProductRecReasonCustom(String str) {
        this.headerFlag = str;
    }
}
