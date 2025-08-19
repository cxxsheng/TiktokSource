package com.bytedance.android.shopping.anchorv3.repository.dto;

import X.C0CW7;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionProductDetailStruct implements Serializable {

    @SerializedName("combining_properties")
    public final DetailCombinePropertiesComponent combineProperties;

    @SerializedName("detail_config")
    public final List<DetailDescriptionCfgStruct> detailConfig;

    @SerializedName("detail_imgs")
    public final List<ECUrlModel> detailImgs;

    @SerializedName("detail_top_tag_component")
    public final C0CW7 detailTopTagComponent;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("detail_imgs_new")
    public final List<DetailImageStruct> newDetailImgs;

    @SerializedName("product_format")
    public final List<ProductFormatGroup> productFormat;

    @SerializedName("tag_card")
    public final DetailTagCard tagCard;

    @SerializedName("title_image")
    public final ECUrlModel titleImage;

    public final PromotionProductDetailStruct copy(List<? extends ECUrlModel> list, List<DetailImageStruct> list2, ECUrlModel eCUrlModel, List<ProductFormatGroup> list3, C0CW7 c0cw7, DetailCombinePropertiesComponent detailCombinePropertiesComponent, String str, List<DetailDescriptionCfgStruct> list4, DetailTagCard detailTagCard) {
        return new PromotionProductDetailStruct(list, list2, eCUrlModel, list3, c0cw7, detailCombinePropertiesComponent, str, list4, detailTagCard);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductDetailStruct)) {
            return false;
        }
        PromotionProductDetailStruct promotionProductDetailStruct = (PromotionProductDetailStruct) obj;
        return Intrinsics.areEqual(this.detailImgs, promotionProductDetailStruct.detailImgs) && Intrinsics.areEqual(this.newDetailImgs, promotionProductDetailStruct.newDetailImgs) && Intrinsics.areEqual(this.titleImage, promotionProductDetailStruct.titleImage) && Intrinsics.areEqual(this.productFormat, promotionProductDetailStruct.productFormat) && Intrinsics.areEqual(this.detailTopTagComponent, promotionProductDetailStruct.detailTopTagComponent) && Intrinsics.areEqual(this.combineProperties, promotionProductDetailStruct.combineProperties) && Intrinsics.areEqual(this.jumpUrl, promotionProductDetailStruct.jumpUrl) && Intrinsics.areEqual(this.detailConfig, promotionProductDetailStruct.detailConfig) && Intrinsics.areEqual(this.tagCard, promotionProductDetailStruct.tagCard);
    }

    public int hashCode() {
        List<ECUrlModel> list = this.detailImgs;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<DetailImageStruct> list2 = this.newDetailImgs;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.titleImage;
        int iHashCode3 = (iHashCode2 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        List<ProductFormatGroup> list3 = this.productFormat;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C0CW7 c0cw7 = this.detailTopTagComponent;
        int iHashCode5 = (iHashCode4 + (c0cw7 == null ? 0 : c0cw7.hashCode())) * 31;
        DetailCombinePropertiesComponent detailCombinePropertiesComponent = this.combineProperties;
        int iHashCode6 = (iHashCode5 + (detailCombinePropertiesComponent == null ? 0 : detailCombinePropertiesComponent.hashCode())) * 31;
        String str = this.jumpUrl;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        List<DetailDescriptionCfgStruct> list4 = this.detailConfig;
        int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        DetailTagCard detailTagCard = this.tagCard;
        return iHashCode8 + (detailTagCard != null ? detailTagCard.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionProductDetailStruct(detailImgs=");
        sb.append(this.detailImgs);
        sb.append(", newDetailImgs=");
        sb.append(this.newDetailImgs);
        sb.append(", titleImage=");
        sb.append(this.titleImage);
        sb.append(", productFormat=");
        sb.append(this.productFormat);
        sb.append(", detailTopTagComponent=");
        sb.append(this.detailTopTagComponent);
        sb.append(", combineProperties=");
        sb.append(this.combineProperties);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", detailConfig=");
        sb.append(this.detailConfig);
        sb.append(", tagCard=");
        sb.append(this.tagCard);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DetailCombinePropertiesComponent getCombineProperties() {
        return this.combineProperties;
    }

    public final List<DetailDescriptionCfgStruct> getDetailConfig() {
        return this.detailConfig;
    }

    public final List<ECUrlModel> getDetailImgs() {
        return this.detailImgs;
    }

    public final C0CW7 getDetailTopTagComponent() {
        return this.detailTopTagComponent;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final List<DetailImageStruct> getNewDetailImgs() {
        return this.newDetailImgs;
    }

    public final List<ProductFormatGroup> getProductFormat() {
        return this.productFormat;
    }

    public final DetailTagCard getTagCard() {
        return this.tagCard;
    }

    public final ECUrlModel getTitleImage() {
        return this.titleImage;
    }

    public PromotionProductDetailStruct() {
        this(null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PromotionProductDetailStruct(List<? extends ECUrlModel> list, List<DetailImageStruct> list2, ECUrlModel eCUrlModel, List<ProductFormatGroup> list3, C0CW7 c0cw7, DetailCombinePropertiesComponent detailCombinePropertiesComponent, String str, List<DetailDescriptionCfgStruct> list4, DetailTagCard detailTagCard) {
        this.detailImgs = list;
        this.newDetailImgs = list2;
        this.titleImage = eCUrlModel;
        this.productFormat = list3;
        this.detailTopTagComponent = c0cw7;
        this.combineProperties = detailCombinePropertiesComponent;
        this.jumpUrl = str;
        this.detailConfig = list4;
        this.tagCard = detailTagCard;
    }
}
