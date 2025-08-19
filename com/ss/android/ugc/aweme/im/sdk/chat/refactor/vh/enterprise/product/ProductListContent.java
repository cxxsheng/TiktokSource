package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.product;

import X.C1704970uMO;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.product.ProductContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes29.dex */
public final class ProductListContent extends EnterpriseIMBaseContent {

    @SerializedName("product_list")
    public final List<ProductContent> productList;

    @SerializedName("push_detail")
    public final String pushDetail;

    public final List<ProductContent> getProductList() {
        return this.productList;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public ProductListContent() {
        this(null, CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent
    public C1704970uMO fromIMContent() {
        return new C1704970uMO(this.productList);
    }

    public ProductListContent(String str, List<ProductContent> list) {
        this.pushDetail = str;
        this.productList = list;
    }
}
