package com.bytedance.android.shopping.anchorv4.productlist.api;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductListParams implements Serializable {
    public final String authorId;
    public String ecomSceneId;
    public String entranceInfo;
    public String extraParams;
    public String productId;
    public String promotionId;
    public final String roomId;
    public String scene;
    public final String secAuthorId;
    public String v3EventsAdditions;

    public final ProductListParams copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        return new ProductListParams(str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductListParams)) {
            return false;
        }
        ProductListParams productListParams = (ProductListParams) obj;
        return Intrinsics.areEqual(this.authorId, productListParams.authorId) && Intrinsics.areEqual(this.secAuthorId, productListParams.secAuthorId) && Intrinsics.areEqual(this.roomId, productListParams.roomId) && Intrinsics.areEqual(this.scene, productListParams.scene) && Intrinsics.areEqual(this.promotionId, productListParams.promotionId) && Intrinsics.areEqual(this.productId, productListParams.productId) && Intrinsics.areEqual(this.ecomSceneId, productListParams.ecomSceneId) && Intrinsics.areEqual(this.entranceInfo, productListParams.entranceInfo) && Intrinsics.areEqual(this.v3EventsAdditions, productListParams.v3EventsAdditions) && Intrinsics.areEqual(this.extraParams, productListParams.extraParams);
    }

    public int hashCode() {
        String str = this.authorId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secAuthorId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.roomId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.scene;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.promotionId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.productId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.ecomSceneId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.entranceInfo;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.v3EventsAdditions;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.extraParams;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductListParams(authorId=");
        sb.append(this.authorId);
        sb.append(", secAuthorId=");
        sb.append(this.secAuthorId);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(", promotionId=");
        sb.append(this.promotionId);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", ecomSceneId=");
        sb.append(this.ecomSceneId);
        sb.append(", entranceInfo=");
        sb.append(this.entranceInfo);
        sb.append(", v3EventsAdditions=");
        sb.append(this.v3EventsAdditions);
        sb.append(", extraParams=");
        sb.append(this.extraParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getEcomSceneId() {
        return this.ecomSceneId;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getExtraParams() {
        return this.extraParams;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getV3EventsAdditions() {
        return this.v3EventsAdditions;
    }

    public ProductListParams() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final void setEcomSceneId(String str) {
        this.ecomSceneId = str;
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setExtraParams(String str) {
        this.extraParams = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setV3EventsAdditions(String str) {
        this.v3EventsAdditions = str;
    }

    public ProductListParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.authorId = str;
        this.secAuthorId = str2;
        this.roomId = str3;
        this.scene = str4;
        this.promotionId = str5;
        this.productId = str6;
        this.ecomSceneId = str7;
        this.entranceInfo = str8;
        this.v3EventsAdditions = str9;
        this.extraParams = str10;
    }
}
