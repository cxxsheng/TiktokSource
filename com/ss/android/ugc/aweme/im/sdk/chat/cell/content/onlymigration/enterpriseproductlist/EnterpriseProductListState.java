package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseproductlist;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.product.ProductListContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterpriseProductListState extends EnterpriseMessageCardBaseState {
    public final ProductListContent content;
    public final Message msg;

    public final EnterpriseProductListState copy(ProductListContent productListContent, Message message) {
        return new EnterpriseProductListState(productListContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseProductListState)) {
            return false;
        }
        EnterpriseProductListState enterpriseProductListState = (EnterpriseProductListState) obj;
        return Intrinsics.areEqual(this.content, enterpriseProductListState.content) && Intrinsics.areEqual(this.msg, enterpriseProductListState.msg);
    }

    public int hashCode() {
        ProductListContent productListContent = this.content;
        int iHashCode = (productListContent == null ? 0 : productListContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseProductListState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public ProductListContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public Message getMsg() {
        return this.msg;
    }

    public EnterpriseProductListState() {
        this(null, null);
    }

    public EnterpriseProductListState(ProductListContent productListContent, Message message) {
        super(productListContent, message);
        this.content = productListContent;
        this.msg = message;
    }
}
