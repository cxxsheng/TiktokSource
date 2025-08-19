package com.ss.android.ugc.aweme.trade.goods.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CollectExtraParams implements Serializable {

    @SerializedName("is_collected")
    public int isCollected;

    @SerializedName("product_id")
    public String productId;

    public final CollectExtraParams copy(int i, String str) {
        return new CollectExtraParams(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectExtraParams)) {
            return false;
        }
        CollectExtraParams collectExtraParams = (CollectExtraParams) obj;
        return this.isCollected == collectExtraParams.isCollected && Intrinsics.areEqual(this.productId, collectExtraParams.productId);
    }

    public int hashCode() {
        int i = this.isCollected * 31;
        String str = this.productId;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectExtraParams(isCollected=");
        sb.append(this.isCollected);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getProductId() {
        return this.productId;
    }

    public final int isCollected() {
        return this.isCollected;
    }

    public CollectExtraParams() {
        this(0, null);
    }

    public final void setCollected(int i) {
        this.isCollected = i;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public CollectExtraParams(int i, String str) {
        this.isCollected = i;
        this.productId = str;
    }
}
