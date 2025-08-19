package com.ss.android.ugc.aweme.commerce.sdk.collection;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ProductSell implements Serializable {

    @SerializedName("sale_num")
    public Integer sellNum;

    @SerializedName("sale_text")
    public String sellTxt;

    public final ProductSell copy(String str, Integer num) {
        return new ProductSell(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductSell)) {
            return false;
        }
        ProductSell productSell = (ProductSell) obj;
        return Intrinsics.areEqual(this.sellTxt, productSell.sellTxt) && Intrinsics.areEqual(this.sellNum, productSell.sellNum);
    }

    public int hashCode() {
        String str = this.sellTxt;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.sellNum;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductSell(sellTxt=");
        sb.append(this.sellTxt);
        sb.append(", sellNum=");
        sb.append(this.sellNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getSellNum() {
        return this.sellNum;
    }

    public final String getSellTxt() {
        return this.sellTxt;
    }

    public ProductSell() {
        this(null, null);
    }

    public final void setSellNum(Integer num) {
        this.sellNum = num;
    }

    public final void setSellTxt(String str) {
        this.sellTxt = str;
    }

    public ProductSell(String str, Integer num) {
        this.sellTxt = str;
        this.sellNum = num;
    }
}
