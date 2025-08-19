package com.bytedance.android.shopping.anchorv4.voavhs.detailhead;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4DetailSkuVO implements Serializable {
    public final String jumpUrl;
    public final String name;
    public final ECUrlModel pic;
    public final boolean showBottomView;
    public final String skuId;
    public final List<AnchorV4SubProduct> subProducts;

    public final AnchorV4DetailSkuVO copy(String str, String str2, String str3, ECUrlModel eCUrlModel, boolean z, List<AnchorV4SubProduct> subProducts) {
        Intrinsics.checkNotNullParameter(subProducts, "subProducts");
        return new AnchorV4DetailSkuVO(str, str2, str3, eCUrlModel, z, subProducts);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4DetailSkuVO)) {
            return false;
        }
        AnchorV4DetailSkuVO anchorV4DetailSkuVO = (AnchorV4DetailSkuVO) obj;
        return Intrinsics.areEqual(this.jumpUrl, anchorV4DetailSkuVO.jumpUrl) && Intrinsics.areEqual(this.skuId, anchorV4DetailSkuVO.skuId) && Intrinsics.areEqual(this.name, anchorV4DetailSkuVO.name) && Intrinsics.areEqual(this.pic, anchorV4DetailSkuVO.pic) && this.showBottomView == anchorV4DetailSkuVO.showBottomView && Intrinsics.areEqual(this.subProducts, anchorV4DetailSkuVO.subProducts);
    }

    public int hashCode() {
        String str = this.jumpUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.skuId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.pic;
        return ((((iHashCode3 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0)) * 31) + (this.showBottomView ? 1231 : 1237)) * 31) + this.subProducts.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4DetailSkuVO(jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", skuId=");
        sb.append(this.skuId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", pic=");
        sb.append(this.pic);
        sb.append(", showBottomView=");
        sb.append(this.showBottomView);
        sb.append(", subProducts=");
        sb.append(this.subProducts);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final ECUrlModel getPic() {
        return this.pic;
    }

    public final boolean getShowBottomView() {
        return this.showBottomView;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final List<AnchorV4SubProduct> getSubProducts() {
        return this.subProducts;
    }

    public AnchorV4DetailSkuVO() {
        this("", "", null, null, false, CollectionsKt__CollectionsKt.emptyList());
    }

    public AnchorV4DetailSkuVO(String str, String str2, String str3, ECUrlModel eCUrlModel, boolean z, List<AnchorV4SubProduct> subProducts) {
        Intrinsics.checkNotNullParameter(subProducts, "subProducts");
        this.jumpUrl = str;
        this.skuId = str2;
        this.name = str3;
        this.pic = eCUrlModel;
        this.showBottomView = z;
        this.subProducts = subProducts;
    }
}
