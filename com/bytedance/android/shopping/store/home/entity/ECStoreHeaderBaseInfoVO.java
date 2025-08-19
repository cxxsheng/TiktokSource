package com.bytedance.android.shopping.store.home.entity;

import X.C269320AaF;
import X.C600640NaN;
import X.C600770Naa;
import X.C600780Nab;
import X.C600880Nal;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.AuthorReputationDTO;
import com.bytedance.android.ec.store.repository.vo.AuthorReputationVO;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECStoreHeaderBaseInfoVO implements Serializable {

    @SerializedName("avatar_medium")
    public ECUrlModel authorAvatar;

    @SerializedName("user_id")
    public String authorId;

    @SerializedName("nick_name")
    public String authorNickName;

    @SerializedName("brand_tag")
    public ECUrlModel brandTag;

    @SerializedName("fans_count")
    public String fansCount;

    @SerializedName("fans_count_text")
    public List<String> fansCountText;

    @SerializedName("header_style_config")
    public C600640NaN headerStyleConfig;

    @SerializedName("reputation")
    public AuthorReputationDTO reputationDTO;
    public AuthorReputationVO reputationVO;

    @SerializedName("sec_author_id")
    public String secAuthorId;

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

    @SerializedName("shop_social_info")
    public ShopSocialInfo shopSocialInfo;

    @SerializedName("shop_type")
    public Integer shopType;

    @SerializedName("shop_type_description")
    public String shopTypeDescription;

    @SerializedName("value_info")
    public Map<String, ShopValueInfoItem> shopValueInfo;

    @SerializedName("shop_xzg_info")
    public C600780Nab shopXZGInfo;

    @SerializedName("tag_list")
    public List<? extends ECUrlModel> tagList;

    @SerializedName("tag_v2_list")
    public ECTagListDTO tagV2List;

    @SerializedName("shop_list_info")
    public C269320AaF topListDTO;
    public C600770Naa topListVO;

    public final ECUrlModel getAuthorAvatar() {
        return this.authorAvatar;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorNickName() {
        return this.authorNickName;
    }

    public final ECUrlModel getBrandTag() {
        return this.brandTag;
    }

    public final String getFansCount() {
        return this.fansCount;
    }

    public final List<String> getFansCountText() {
        return this.fansCountText;
    }

    public final C600640NaN getHeaderStyleConfig() {
        return this.headerStyleConfig;
    }

    public final AuthorReputationDTO getReputationDTO() {
        return this.reputationDTO;
    }

    public final AuthorReputationVO getReputationVO() {
        return this.reputationVO;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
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

    public final ShopSocialInfo getShopSocialInfo() {
        return this.shopSocialInfo;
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

    public final C600780Nab getShopXZGInfo() {
        return this.shopXZGInfo;
    }

    public final List<ECUrlModel> getTagList() {
        return this.tagList;
    }

    public final ECTagListDTO getTagV2List() {
        return this.tagV2List;
    }

    public final C269320AaF getTopListDTO() {
        return this.topListDTO;
    }

    public final C600770Naa getTopListVO() {
        return this.topListVO;
    }

    public final void setAuthorAvatar(ECUrlModel eCUrlModel) {
        this.authorAvatar = eCUrlModel;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAuthorNickName(String str) {
        this.authorNickName = str;
    }

    public final void setBrandTag(ECUrlModel eCUrlModel) {
        this.brandTag = eCUrlModel;
    }

    public final void setFansCount(String str) {
        this.fansCount = str;
    }

    public final void setFansCountText(List<String> list) {
        this.fansCountText = list;
    }

    public final void setHeaderStyleConfig(C600640NaN c600640NaN) {
        this.headerStyleConfig = c600640NaN;
    }

    public final void setReputationDTO(AuthorReputationDTO authorReputationDTO) {
        this.reputationDTO = authorReputationDTO;
    }

    public final void setReputationVO(AuthorReputationVO authorReputationVO) {
        this.reputationVO = authorReputationVO;
    }

    public final void setSecAuthorId(String str) {
        this.secAuthorId = str;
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

    public final void setShopSocialInfo(ShopSocialInfo shopSocialInfo) {
        this.shopSocialInfo = shopSocialInfo;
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

    public final void setShopXZGInfo(C600780Nab c600780Nab) {
        this.shopXZGInfo = c600780Nab;
    }

    public final void setTagList(List<? extends ECUrlModel> list) {
        this.tagList = list;
    }

    public final void setTagV2List(ECTagListDTO eCTagListDTO) {
        this.tagV2List = eCTagListDTO;
    }

    public final void setTopListDTO(C269320AaF c269320AaF) {
        this.topListDTO = c269320AaF;
    }

    public final void setTopListVO(C600770Naa c600770Naa) {
        this.topListVO = c600770Naa;
    }
}
