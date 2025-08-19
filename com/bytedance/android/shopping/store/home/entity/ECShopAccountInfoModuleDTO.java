package com.bytedance.android.shopping.store.home.entity;

import X.C600900Nan;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.store.repository.dto.StoreFollowGiftConfig;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECShopAccountInfoModuleDTO implements Serializable {
    public static final C600900Nan Companion = new Object() { // from class: X.0Nan
    };
    public static final long serialVersionUID = 3;

    @SerializedName("avatar_medium")
    public ECUrlModel authorAvatar;

    @SerializedName("user_id")
    public String authorId;

    @SerializedName("nick_name")
    public String authorNickName;

    @SerializedName("entrance_information")
    public EntranceInformation entranceInformation;

    @SerializedName("fans_info")
    public FansClubInfo fansInfo;

    @SerializedName("follow_config")
    public StoreFollowGiftConfig followGiftConfig;

    @SerializedName("follow_icon_type")
    public Integer followIconType;

    @SerializedName("follow_status")
    public Integer followStatus;

    @SerializedName("follow_task_text")
    public String followTaskText;

    @SerializedName("hide_follow_button")
    public boolean hideFollowBtn;

    @SerializedName("sec_author_id")
    public String secAuthorId;

    @SerializedName("show_info_column")
    public final boolean showInfoColumn;

    public final ECUrlModel getAuthorAvatar() {
        return this.authorAvatar;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorNickName() {
        return this.authorNickName;
    }

    public final EntranceInformation getEntranceInformation() {
        return this.entranceInformation;
    }

    public final FansClubInfo getFansInfo() {
        return this.fansInfo;
    }

    public final StoreFollowGiftConfig getFollowGiftConfig() {
        return this.followGiftConfig;
    }

    public final Integer getFollowIconType() {
        return this.followIconType;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final String getFollowTaskText() {
        return this.followTaskText;
    }

    public final boolean getHideFollowBtn() {
        return this.hideFollowBtn;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final boolean getShowInfoColumn() {
        return this.showInfoColumn;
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

    public final void setEntranceInformation(EntranceInformation entranceInformation) {
        this.entranceInformation = entranceInformation;
    }

    public final void setFansInfo(FansClubInfo fansClubInfo) {
        this.fansInfo = fansClubInfo;
    }

    public final void setFollowGiftConfig(StoreFollowGiftConfig storeFollowGiftConfig) {
        this.followGiftConfig = storeFollowGiftConfig;
    }

    public final void setFollowIconType(Integer num) {
        this.followIconType = num;
    }

    public final void setFollowStatus(Integer num) {
        this.followStatus = num;
    }

    public final void setFollowTaskText(String str) {
        this.followTaskText = str;
    }

    public final void setHideFollowBtn(boolean z) {
        this.hideFollowBtn = z;
    }

    public final void setSecAuthorId(String str) {
        this.secAuthorId = str;
    }
}
