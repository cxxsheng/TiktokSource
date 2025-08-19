package com.bytedance.android.shopping.visualsearch.data.remote;

import X.C1E37;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class VisualSearchResult implements Serializable {

    @SerializedName("match_img")
    public final String matchImage;

    @SerializedName("match_title")
    public final String matchTitle;

    @SerializedName("products")
    public final List<C1E37> products;

    @SerializedName("result_type")
    public final int resultType;

    public final VisualSearchResult copy(List<C1E37> list, int i, String str, String str2) {
        return new VisualSearchResult(list, i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisualSearchResult)) {
            return false;
        }
        VisualSearchResult visualSearchResult = (VisualSearchResult) obj;
        return Intrinsics.areEqual(this.products, visualSearchResult.products) && this.resultType == visualSearchResult.resultType && Intrinsics.areEqual(this.matchTitle, visualSearchResult.matchTitle) && Intrinsics.areEqual(this.matchImage, visualSearchResult.matchImage);
    }

    public int hashCode() {
        List<C1E37> list = this.products;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.resultType) * 31;
        String str = this.matchTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.matchImage;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSearchResult(products=");
        sb.append(this.products);
        sb.append(", resultType=");
        sb.append(this.resultType);
        sb.append(", matchTitle=");
        sb.append(this.matchTitle);
        sb.append(", matchImage=");
        sb.append(this.matchImage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMatchImage() {
        return this.matchImage;
    }

    public final String getMatchTitle() {
        return this.matchTitle;
    }

    public final List<C1E37> getProducts() {
        return this.products;
    }

    public final int getResultType() {
        return this.resultType;
    }

    public VisualSearchResult(List<C1E37> list, int i, String str, String str2) {
        this.products = list;
        this.resultType = i;
        this.matchTitle = str;
        this.matchImage = str2;
    }
}
