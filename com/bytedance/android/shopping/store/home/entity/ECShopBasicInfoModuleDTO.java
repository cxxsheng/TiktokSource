package com.bytedance.android.shopping.store.home.entity;

import X.C600640NaN;
import X.C600780Nab;
import X.C600880Nal;
import X.C600910Nao;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.AuthorReputationDTO;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECShopBasicInfoModuleDTO implements Serializable {
    public static final C600910Nao Companion = new Object() { // from class: X.0Nao
    };
    public static final long serialVersionUID = 1;

    @SerializedName("brand_tag")
    public ECUrlModel brandTag;

    @SerializedName("header_style_config")
    public C600640NaN headerStyleConfig;

    @SerializedName("reputation")
    public AuthorReputationDTO reputationDTO;

    @SerializedName("shop_display_name")
    public C600880Nal shopDisplayName;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("shop_logo")
    public ECUrlModel shopLogo;

    @SerializedName("shop_logo_icon")
    public ECUrlModel shopLogoIcon;

    @SerializedName("shop_name")
    public String shopName;

    @SerializedName("shop_selling_point_tags")
    public List<ECShopSellingPointDTO> shopSellingPoint;

    @SerializedName("shop_tags")
    public ShopTags shopTags;

    @SerializedName("shop_type")
    public Integer shopType;

    @SerializedName("shop_type_description")
    public String shopTypeDescription;

    @SerializedName("value_info")
    public Map<String, ShopValueInfoItem> shopValueInfo;

    @SerializedName("value_infos")
    public List<ShopValueInfoItemWhite> shopValueInfoWhite;

    @SerializedName("shop_xzg_info")
    public C600780Nab shopXZGInfo;

    @SerializedName("show_sales")
    public boolean showSales = true;

    @SerializedName("tag_list")
    public List<? extends ECUrlModel> tagList;

    @SerializedName("tag_v2_list")
    public ECTagListDTO tagV2List;

    @SerializedName("top_tag_list")
    public ECTagListDTO topTagList;

    @SerializedName("welfare_corp_label")
    public WelfareCorpLabelDTO welfareCorpLabelDTO;

    public final ECUrlModel getBrandTag() {
        return this.brandTag;
    }

    public final C600640NaN getHeaderStyleConfig() {
        return this.headerStyleConfig;
    }

    public final AuthorReputationDTO getReputationDTO() {
        return this.reputationDTO;
    }

    public final C600880Nal getShopDisplayName() {
        return this.shopDisplayName;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final ECUrlModel getShopLogo() {
        return this.shopLogo;
    }

    public final ECUrlModel getShopLogoIcon() {
        return this.shopLogoIcon;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final List<ECShopSellingPointDTO> getShopSellingPoint() {
        return this.shopSellingPoint;
    }

    public final ShopTags getShopTags() {
        return this.shopTags;
    }

    public final Integer getShopType() {
        return this.shopType;
    }

    public final String getShopTypeDescription() {
        return this.shopTypeDescription;
    }

    public final Map<String, ShopValueInfoItem> getShopValueInfo() {
        return this.shopValueInfo;
    }

    public final List<ShopValueInfoItemWhite> getShopValueInfoWhite() {
        return this.shopValueInfoWhite;
    }

    public final C600780Nab getShopXZGInfo() {
        return this.shopXZGInfo;
    }

    public final boolean getShowSales() {
        return this.showSales;
    }

    public final List<ECUrlModel> getTagList() {
        return this.tagList;
    }

    public final ECTagListDTO getTagV2List() {
        return this.tagV2List;
    }

    public final ECTagListDTO getTopTagList() {
        return this.topTagList;
    }

    public final WelfareCorpLabelDTO getWelfareCorpLabelDTO() {
        return this.welfareCorpLabelDTO;
    }

    public final void setBrandTag(ECUrlModel eCUrlModel) {
        this.brandTag = eCUrlModel;
    }

    public final void setHeaderStyleConfig(C600640NaN c600640NaN) {
        this.headerStyleConfig = c600640NaN;
    }

    public final void setReputationDTO(AuthorReputationDTO authorReputationDTO) {
        this.reputationDTO = authorReputationDTO;
    }

    public final void setShopDisplayName(C600880Nal c600880Nal) {
        this.shopDisplayName = c600880Nal;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShopLogo(ECUrlModel eCUrlModel) {
        this.shopLogo = eCUrlModel;
    }

    public final void setShopLogoIcon(ECUrlModel eCUrlModel) {
        this.shopLogoIcon = eCUrlModel;
    }

    public final void setShopName(String str) {
        this.shopName = str;
    }

    public final void setShopSellingPoint(List<ECShopSellingPointDTO> list) {
        this.shopSellingPoint = list;
    }

    public final void setShopTags(ShopTags shopTags) {
        this.shopTags = shopTags;
    }

    public final void setShopType(Integer num) {
        this.shopType = num;
    }

    public final void setShopTypeDescription(String str) {
        this.shopTypeDescription = str;
    }

    public final void setShopValueInfo(Map<String, ShopValueInfoItem> map) {
        this.shopValueInfo = map;
    }

    public final void setShopValueInfoWhite(List<ShopValueInfoItemWhite> list) {
        this.shopValueInfoWhite = list;
    }

    public final void setShopXZGInfo(C600780Nab c600780Nab) {
        this.shopXZGInfo = c600780Nab;
    }

    public final void setShowSales(boolean z) {
        this.showSales = z;
    }

    public final void setTagList(List<? extends ECUrlModel> list) {
        this.tagList = list;
    }

    public final void setTagV2List(ECTagListDTO eCTagListDTO) {
        this.tagV2List = eCTagListDTO;
    }

    public final void setTopTagList(ECTagListDTO eCTagListDTO) {
        this.topTagList = eCTagListDTO;
    }

    public final void setWelfareCorpLabelDTO(WelfareCorpLabelDTO welfareCorpLabelDTO) {
        this.welfareCorpLabelDTO = welfareCorpLabelDTO;
    }
}
