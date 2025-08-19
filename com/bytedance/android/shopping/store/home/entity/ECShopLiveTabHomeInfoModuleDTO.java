package com.bytedance.android.shopping.store.home.entity;

import X.C600640NaN;
import X.C600670NaQ;
import X.C600780Nab;
import X.C600880Nal;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ECShopLiveTabHomeInfoModuleDTO implements Serializable {

    @SerializedName("fans_info")
    public FansClubInfo fansInfo;

    @SerializedName("follow_status")
    public Integer followStatus;

    @SerializedName("header_style_config")
    public C600640NaN headerStyleConfig;

    @SerializedName("hide_follow_button")
    public boolean hideFollowBtn;

    @SerializedName("live_info")
    public C600670NaQ liveInfo;

    @SerializedName("shop_display_name")
    public C600880Nal shopDisplayName;

    @SerializedName("shop_logo")
    public ECUrlModel shopLogo;

    @SerializedName("shop_selling_point_tags")
    public List<ECShopSellingPointDTO> shopSellingPoint;

    @SerializedName("shop_xzg_info")
    public C600780Nab shopXZGInfo;

    @SerializedName("tag_list")
    public List<? extends ECUrlModel> tagList;

    @SerializedName("tag_v2_list")
    public ECTagListDTO tagV2List;

    public final FansClubInfo getFansInfo() {
        return this.fansInfo;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final C600640NaN getHeaderStyleConfig() {
        return this.headerStyleConfig;
    }

    public final boolean getHideFollowBtn() {
        return this.hideFollowBtn;
    }

    public final C600670NaQ getLiveInfo() {
        return this.liveInfo;
    }

    public final C600880Nal getShopDisplayName() {
        return this.shopDisplayName;
    }

    public final ECUrlModel getShopLogo() {
        return this.shopLogo;
    }

    public final List<ECShopSellingPointDTO> getShopSellingPoint() {
        return this.shopSellingPoint;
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

    public final void setFansInfo(FansClubInfo fansClubInfo) {
        this.fansInfo = fansClubInfo;
    }

    public final void setFollowStatus(Integer num) {
        this.followStatus = num;
    }

    public final void setHeaderStyleConfig(C600640NaN c600640NaN) {
        this.headerStyleConfig = c600640NaN;
    }

    public final void setHideFollowBtn(boolean z) {
        this.hideFollowBtn = z;
    }

    public final void setLiveInfo(C600670NaQ c600670NaQ) {
        this.liveInfo = c600670NaQ;
    }

    public final void setShopDisplayName(C600880Nal c600880Nal) {
        this.shopDisplayName = c600880Nal;
    }

    public final void setShopLogo(ECUrlModel eCUrlModel) {
        this.shopLogo = eCUrlModel;
    }

    public final void setShopSellingPoint(List<ECShopSellingPointDTO> list) {
        this.shopSellingPoint = list;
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
}
