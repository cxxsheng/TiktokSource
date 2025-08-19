package com.ss.android.ugc.aweme.discover.model.global;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class BottomBarConfig implements Serializable {

    @SerializedName("button_info")
    public final ButtonInfo buttonInfo;

    @SerializedName("button_text")
    public final String buttonText;

    @SerializedName("challenge_id")
    public final String challengeId;

    @SerializedName("challenge_id_list")
    public final List<String> challengeIdList;

    @SerializedName("challenge_info")
    public final ChallengeInfo challengeInfo;

    @SerializedName("from_ugc_hashtag_bank")
    public final String fromUgcHashtagBank;

    @SerializedName("hashtag_album_cell_camera_icon")
    public final String hashtagAlbumCellCameraIcon;

    @SerializedName("hashtag_shoot_icon_style")
    public final Integer hashtagShootIconStyle;

    @SerializedName("hide_voice_search")
    public final boolean hideVoiceSearch;

    @SerializedName("hotspot_sentence")
    public final String hotspotSentence;

    @SerializedName("interaction_style")
    public final int interactionStyle;

    @SerializedName("is_from_interaction_stickers")
    public final boolean isFromInteractionStickers;

    @SerializedName("is_show")
    public final boolean isShow;

    @SerializedName("publish_optimize")
    public final Integer publishOptimize;

    @SerializedName("publish_page_enable")
    public final Integer publishPageEnable;

    @SerializedName("publish_type")
    public final Integer publishType;

    @SerializedName("record_title")
    public final String recordTitle;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String scene;

    @SerializedName("style")
    public final int style;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final BottomBarConfig copy(String str, int i, String str2, boolean z, String str3, ButtonInfo buttonInfo, String str4, List<String> list, int i2, ChallengeInfo challengeInfo, String str5, boolean z2, Integer num, Integer num2, Integer num3, String str6, Integer num4, boolean z3, String str7, String str8) {
        return new BottomBarConfig(str, i, str2, z, str3, buttonInfo, str4, list, i2, challengeInfo, str5, z2, num, num2, num3, str6, num4, z3, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomBarConfig)) {
            return false;
        }
        BottomBarConfig bottomBarConfig = (BottomBarConfig) obj;
        return Intrinsics.areEqual(this.title, bottomBarConfig.title) && this.style == bottomBarConfig.style && Intrinsics.areEqual(this.buttonText, bottomBarConfig.buttonText) && this.isShow == bottomBarConfig.isShow && Intrinsics.areEqual(this.challengeId, bottomBarConfig.challengeId) && Intrinsics.areEqual(this.buttonInfo, bottomBarConfig.buttonInfo) && Intrinsics.areEqual(this.hotspotSentence, bottomBarConfig.hotspotSentence) && Intrinsics.areEqual(this.challengeIdList, bottomBarConfig.challengeIdList) && this.interactionStyle == bottomBarConfig.interactionStyle && Intrinsics.areEqual(this.challengeInfo, bottomBarConfig.challengeInfo) && Intrinsics.areEqual(this.scene, bottomBarConfig.scene) && this.hideVoiceSearch == bottomBarConfig.hideVoiceSearch && Intrinsics.areEqual(this.publishType, bottomBarConfig.publishType) && Intrinsics.areEqual(this.publishOptimize, bottomBarConfig.publishOptimize) && Intrinsics.areEqual(this.publishPageEnable, bottomBarConfig.publishPageEnable) && Intrinsics.areEqual(this.hashtagAlbumCellCameraIcon, bottomBarConfig.hashtagAlbumCellCameraIcon) && Intrinsics.areEqual(this.hashtagShootIconStyle, bottomBarConfig.hashtagShootIconStyle) && this.isFromInteractionStickers == bottomBarConfig.isFromInteractionStickers && Intrinsics.areEqual(this.recordTitle, bottomBarConfig.recordTitle) && Intrinsics.areEqual(this.fromUgcHashtagBank, bottomBarConfig.fromUgcHashtagBank);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.style) * 31;
        String str2 = this.buttonText;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isShow ? 1231 : 1237)) * 31;
        String str3 = this.challengeId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ButtonInfo buttonInfo = this.buttonInfo;
        int iHashCode4 = (iHashCode3 + (buttonInfo == null ? 0 : buttonInfo.hashCode())) * 31;
        String str4 = this.hotspotSentence;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.challengeIdList;
        int iHashCode6 = (((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + this.interactionStyle) * 31;
        ChallengeInfo challengeInfo = this.challengeInfo;
        int iHashCode7 = (iHashCode6 + (challengeInfo == null ? 0 : challengeInfo.hashCode())) * 31;
        String str5 = this.scene;
        int iHashCode8 = (((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.hideVoiceSearch ? 1231 : 1237)) * 31;
        Integer num = this.publishType;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.publishOptimize;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.publishPageEnable;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.hashtagAlbumCellCameraIcon;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num4 = this.hashtagShootIconStyle;
        int iHashCode13 = (((iHashCode12 + (num4 == null ? 0 : num4.hashCode())) * 31) + (this.isFromInteractionStickers ? 1231 : 1237)) * 31;
        String str7 = this.recordTitle;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.fromUgcHashtagBank;
        return iHashCode14 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "BottomBarConfig(title=" + this.title + ", style=" + this.style + ", buttonText=" + this.buttonText + ", isShow=" + this.isShow + ", challengeId=" + this.challengeId + ", buttonInfo=" + this.buttonInfo + ", hotspotSentence=" + this.hotspotSentence + ", challengeIdList=" + this.challengeIdList + ", interactionStyle=" + this.interactionStyle + ", challengeInfo=" + this.challengeInfo + ", scene=" + this.scene + ", hideVoiceSearch=" + this.hideVoiceSearch + ", publishType=" + this.publishType + ", publishOptimize=" + this.publishOptimize + ", publishPageEnable=" + this.publishPageEnable + ", hashtagAlbumCellCameraIcon=" + this.hashtagAlbumCellCameraIcon + ", hashtagShootIconStyle=" + this.hashtagShootIconStyle + ", isFromInteractionStickers=" + this.isFromInteractionStickers + ", recordTitle=" + this.recordTitle + ", fromUgcHashtagBank=" + this.fromUgcHashtagBank + ')';
    }

    public final ButtonInfo getButtonInfo() {
        return this.buttonInfo;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final List<String> getChallengeIdList() {
        return this.challengeIdList;
    }

    public final ChallengeInfo getChallengeInfo() {
        return this.challengeInfo;
    }

    public final String getFromUgcHashtagBank() {
        return this.fromUgcHashtagBank;
    }

    public final String getHashtagAlbumCellCameraIcon() {
        return this.hashtagAlbumCellCameraIcon;
    }

    public final Integer getHashtagShootIconStyle() {
        return this.hashtagShootIconStyle;
    }

    public final boolean getHideVoiceSearch() {
        return this.hideVoiceSearch;
    }

    public final String getHotspotSentence() {
        return this.hotspotSentence;
    }

    public final int getInteractionStyle() {
        return this.interactionStyle;
    }

    public final Integer getPublishOptimize() {
        return this.publishOptimize;
    }

    public final Integer getPublishPageEnable() {
        return this.publishPageEnable;
    }

    public final Integer getPublishType() {
        return this.publishType;
    }

    public final String getRecordTitle() {
        return this.recordTitle;
    }

    public final String getScene() {
        return this.scene;
    }

    public final int getStyle() {
        return this.style;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isFromInteractionStickers() {
        return this.isFromInteractionStickers;
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public BottomBarConfig() {
        this(null, 0, null, false, null, null, null, null, 0, null, null, false, null, null, null, null, null, false, null, null);
    }

    public BottomBarConfig(String str, int i, String str2, boolean z, String str3, ButtonInfo buttonInfo, String str4, List<String> list, int i2, ChallengeInfo challengeInfo, String str5, boolean z2, Integer num, Integer num2, Integer num3, String str6, Integer num4, boolean z3, String str7, String str8) {
        this.title = str;
        this.style = i;
        this.buttonText = str2;
        this.isShow = z;
        this.challengeId = str3;
        this.buttonInfo = buttonInfo;
        this.hotspotSentence = str4;
        this.challengeIdList = list;
        this.interactionStyle = i2;
        this.challengeInfo = challengeInfo;
        this.scene = str5;
        this.hideVoiceSearch = z2;
        this.publishType = num;
        this.publishOptimize = num2;
        this.publishPageEnable = num3;
        this.hashtagAlbumCellCameraIcon = str6;
        this.hashtagShootIconStyle = num4;
        this.isFromInteractionStickers = z3;
        this.recordTitle = str7;
        this.fromUgcHashtagBank = str8;
    }
}
