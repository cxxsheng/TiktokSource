package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.search.SearchCommodityTagInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MainImageTag implements Serializable {

    @SerializedName("new_product")
    public SearchCommodityTagInfo newProduct;

    public final MainImageTag copy(SearchCommodityTagInfo searchCommodityTagInfo) {
        return new MainImageTag(searchCommodityTagInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MainImageTag) && Intrinsics.areEqual(this.newProduct, ((MainImageTag) obj).newProduct);
    }

    public int hashCode() {
        SearchCommodityTagInfo searchCommodityTagInfo = this.newProduct;
        if (searchCommodityTagInfo == null) {
            return 0;
        }
        return searchCommodityTagInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainImageTag(newProduct=");
        sb.append(this.newProduct);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SearchCommodityTagInfo getNewProduct() {
        return this.newProduct;
    }

    public MainImageTag() {
        this(null);
    }

    public final void setNewProduct(SearchCommodityTagInfo searchCommodityTagInfo) {
        this.newProduct = searchCommodityTagInfo;
    }

    public MainImageTag(SearchCommodityTagInfo searchCommodityTagInfo) {
        this.newProduct = searchCommodityTagInfo;
    }
}
