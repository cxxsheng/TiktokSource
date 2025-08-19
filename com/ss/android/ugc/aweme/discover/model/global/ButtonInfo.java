package com.ss.android.ugc.aweme.discover.model.global;

import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.ChallengeTemplate;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ButtonInfo implements Serializable {

    @SerializedName("button_bg_type")
    public final int buttonBgType;

    @SerializedName("button_copywriting")
    public final String buttonCopyWriting;

    @SerializedName("click_track_params")
    public final Map<String, String> clickTrackParams;

    @SerializedName("common_info")
    public final String commonInfo;

    @SerializedName("effect")
    public final Effect effect;

    @SerializedName("interaction_style")
    public final int interactionStyle;

    @SerializedName("is_show")
    public final boolean isShow;

    @SerializedName("log_params")
    public final String logParams;

    @SerializedName("module_id")
    public final String moduleId;

    @SerializedName("module_type")
    public final int moduleType;

    @SerializedName("music_id")
    public final String musicId;

    @SerializedName("publish_type_force")
    public final Integer publishTypeForce;

    @SerializedName("sentence")
    public final String sentence;

    @SerializedName("shoot_mob_extras")
    public final Map<String, String> shootMobExtras;

    @SerializedName("sticker_id")
    public final String stickerId;

    @SerializedName("ugc_template")
    public final ChallengeTemplate ugcTemplate;

    public final ButtonInfo copy(String str, boolean z, int i, String str2, String str3, String str4, int i2, Effect effect, Map<String, String> map, String str5, int i3, String str6, String str7, ChallengeTemplate challengeTemplate, Map<String, String> map2, Integer num) {
        return new ButtonInfo(str, z, i, str2, str3, str4, i2, effect, map, str5, i3, str6, str7, challengeTemplate, map2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonInfo)) {
            return false;
        }
        ButtonInfo buttonInfo = (ButtonInfo) obj;
        return Intrinsics.areEqual(this.sentence, buttonInfo.sentence) && this.isShow == buttonInfo.isShow && this.interactionStyle == buttonInfo.interactionStyle && Intrinsics.areEqual(this.buttonCopyWriting, buttonInfo.buttonCopyWriting) && Intrinsics.areEqual(this.musicId, buttonInfo.musicId) && Intrinsics.areEqual(this.stickerId, buttonInfo.stickerId) && this.buttonBgType == buttonInfo.buttonBgType && Intrinsics.areEqual(this.effect, buttonInfo.effect) && Intrinsics.areEqual(this.clickTrackParams, buttonInfo.clickTrackParams) && Intrinsics.areEqual(this.moduleId, buttonInfo.moduleId) && this.moduleType == buttonInfo.moduleType && Intrinsics.areEqual(this.logParams, buttonInfo.logParams) && Intrinsics.areEqual(this.commonInfo, buttonInfo.commonInfo) && Intrinsics.areEqual(this.ugcTemplate, buttonInfo.ugcTemplate) && Intrinsics.areEqual(this.shootMobExtras, buttonInfo.shootMobExtras) && Intrinsics.areEqual(this.publishTypeForce, buttonInfo.publishTypeForce);
    }

    public int hashCode() {
        String str = this.sentence;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + (this.isShow ? 1231 : 1237)) * 31) + this.interactionStyle) * 31;
        String str2 = this.buttonCopyWriting;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.musicId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.stickerId;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.buttonBgType) * 31;
        Effect effect = this.effect;
        int iHashCode5 = (iHashCode4 + (effect == null ? 0 : effect.hashCode())) * 31;
        Map<String, String> map = this.clickTrackParams;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        String str5 = this.moduleId;
        int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.moduleType) * 31;
        String str6 = this.logParams;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.commonInfo;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ChallengeTemplate challengeTemplate = this.ugcTemplate;
        int iHashCode10 = (iHashCode9 + (challengeTemplate == null ? 0 : challengeTemplate.hashCode())) * 31;
        Map<String, String> map2 = this.shootMobExtras;
        int iHashCode11 = (iHashCode10 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Integer num = this.publishTypeForce;
        return iHashCode11 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "ButtonInfo(sentence=" + this.sentence + ", isShow=" + this.isShow + ", interactionStyle=" + this.interactionStyle + ", buttonCopyWriting=" + this.buttonCopyWriting + ", musicId=" + this.musicId + ", stickerId=" + this.stickerId + ", buttonBgType=" + this.buttonBgType + ", effect=" + this.effect + ", clickTrackParams=" + this.clickTrackParams + ", moduleId=" + this.moduleId + ", moduleType=" + this.moduleType + ", logParams=" + this.logParams + ", commonInfo=" + this.commonInfo + ", ugcTemplate=" + this.ugcTemplate + ", shootMobExtras=" + this.shootMobExtras + ", publishTypeForce=" + this.publishTypeForce + ')';
    }

    public final int getButtonBgType() {
        return this.buttonBgType;
    }

    public final String getButtonCopyWriting() {
        return this.buttonCopyWriting;
    }

    public final Map<String, String> getClickTrackParams() {
        return this.clickTrackParams;
    }

    public final String getCommonInfo() {
        return this.commonInfo;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final int getInteractionStyle() {
        return this.interactionStyle;
    }

    public final String getLogParams() {
        return this.logParams;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final int getModuleType() {
        return this.moduleType;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final Integer getPublishTypeForce() {
        return this.publishTypeForce;
    }

    public final String getSentence() {
        return this.sentence;
    }

    public final Map<String, String> getShootMobExtras() {
        return this.shootMobExtras;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final ChallengeTemplate getUgcTemplate() {
        return this.ugcTemplate;
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public ButtonInfo() {
        this(null, false, 0, null, null, null, 0, null, null, null, 0, null, null, null, null, null);
    }

    public ButtonInfo(String str, boolean z, int i, String str2, String str3, String str4, int i2, Effect effect, Map<String, String> map, String str5, int i3, String str6, String str7, ChallengeTemplate challengeTemplate, Map<String, String> map2, Integer num) {
        this.sentence = str;
        this.isShow = z;
        this.interactionStyle = i;
        this.buttonCopyWriting = str2;
        this.musicId = str3;
        this.stickerId = str4;
        this.buttonBgType = i2;
        this.effect = effect;
        this.clickTrackParams = map;
        this.moduleId = str5;
        this.moduleType = i3;
        this.logParams = str6;
        this.commonInfo = str7;
        this.ugcTemplate = challengeTemplate;
        this.shootMobExtras = map2;
        this.publishTypeForce = num;
    }
}
