package com.ss.android.ugc.aweme.commerce.sdk.collection;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ProductSellPoints implements Serializable {

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("sell_point_id")
    public Integer sellPointId;

    @SerializedName("text")
    public TxtModel text;

    public final ProductSellPoints copy(Integer num, TxtModel txtModel, UrlModel urlModel) {
        return new ProductSellPoints(num, txtModel, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductSellPoints)) {
            return false;
        }
        ProductSellPoints productSellPoints = (ProductSellPoints) obj;
        return Intrinsics.areEqual(this.sellPointId, productSellPoints.sellPointId) && Intrinsics.areEqual(this.text, productSellPoints.text) && Intrinsics.areEqual(this.icon, productSellPoints.icon);
    }

    public int hashCode() {
        Integer num = this.sellPointId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        TxtModel txtModel = this.text;
        int iHashCode2 = (iHashCode + (txtModel == null ? 0 : txtModel.hashCode())) * 31;
        UrlModel urlModel = this.icon;
        return iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductSellPoints(sellPointId=");
        sb.append(this.sellPointId);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final Integer getSellPointId() {
        return this.sellPointId;
    }

    public final TxtModel getText() {
        return this.text;
    }

    public ProductSellPoints() {
        this(null, null, null);
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setSellPointId(Integer num) {
        this.sellPointId = num;
    }

    public final void setText(TxtModel txtModel) {
        this.text = txtModel;
    }

    public ProductSellPoints(Integer num, TxtModel txtModel, UrlModel urlModel) {
        this.sellPointId = num;
        this.text = txtModel;
        this.icon = urlModel;
    }
}
