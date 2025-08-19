package com.ss.android.ugc.aweme.im.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FacialGuessGameData implements Serializable {

    @SerializedName("active_rule_url")
    public final String activeRuleUrl;

    @SerializedName("audio_url")
    public final String audioUrl;

    @SerializedName("click_audio_url")
    public final String clickAudioUrl;

    @SerializedName("enable_alert_message")
    public final String closeAlertMessage;

    @SerializedName("enable_alert_title")
    public final String closeAlertTitle;

    @SerializedName("enable_close_music")
    public final boolean enableCloseMusic;

    @SerializedName("enable_retry")
    public final boolean enableRetry;

    @SerializedName("enable_rule")
    public final boolean enableRule;

    @SerializedName("facial_guess_answer_close_view")
    public final String facialGuessAnswerCloseView;

    @SerializedName("facial_guess_answer_more_view")
    public final String facialGuessAnswerMoreView;

    @SerializedName("facial_guess_content_bg")
    public final String facialGuessContentBg;

    @SerializedName("facial_guess_desc_map")
    public final Map<String, String> facialGuessDescMap;

    @SerializedName("facial_guess_error_text")
    public final String facialGuessErrorText;

    @SerializedName("facial_guess_exit_dialog_max_count")
    public final int facialGuessExitDialogMaxCount;

    @SerializedName("facial_guess_loading_sub_title")
    public final String facialGuessLoadingSubTitle;

    @SerializedName("facial_guess_loading_title")
    public final String facialGuessLoadingTitle;

    @SerializedName("facial_guess_result_sub_title")
    public final String facialGuessResultSubTitle;

    @SerializedName("facial_guess_result_title")
    public final String facialGuessResultTitle;

    @SerializedName("facial_guess_title")
    public final String facialGuessTitle;

    @SerializedName("facial_guess_video_bottom_tips")
    public final String facialGuessVideoBottomTips;

    @SerializedName("facial_guess_video_close_view")
    public final String facialGuessVideoCloseView;

    @SerializedName("facial_guess_video_content")
    public final String facialGuessVideoContent1;

    @SerializedName("facial_guess_video_content_2")
    public final String facialGuessVideoContent2;

    @SerializedName("facial_guess_video_error_text")
    public final String facialGuessVideoErrorText;

    @SerializedName("facial_guess_video_title")
    public final String facialGuessVideoTitle;

    @SerializedName("over_time_audio_url")
    public final String overTimeAudioUrl;

    @SerializedName("video_url")
    public final String videoUrl;

    @SerializedName("video_wide_screen_url")
    public final String videoWideScreenUrl;

    public final FacialGuessGameData copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Map<String, String> map, String str18, String str19, String str20, String str21, int i, boolean z, boolean z2, boolean z3, String str22, String str23) {
        return new FacialGuessGameData(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, map, str18, str19, str20, str21, i, z, z2, z3, str22, str23);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FacialGuessGameData)) {
            return false;
        }
        FacialGuessGameData facialGuessGameData = (FacialGuessGameData) obj;
        return Intrinsics.areEqual(this.activeRuleUrl, facialGuessGameData.activeRuleUrl) && Intrinsics.areEqual(this.videoUrl, facialGuessGameData.videoUrl) && Intrinsics.areEqual(this.videoWideScreenUrl, facialGuessGameData.videoWideScreenUrl) && Intrinsics.areEqual(this.audioUrl, facialGuessGameData.audioUrl) && Intrinsics.areEqual(this.clickAudioUrl, facialGuessGameData.clickAudioUrl) && Intrinsics.areEqual(this.overTimeAudioUrl, facialGuessGameData.overTimeAudioUrl) && Intrinsics.areEqual(this.facialGuessContentBg, facialGuessGameData.facialGuessContentBg) && Intrinsics.areEqual(this.facialGuessVideoCloseView, facialGuessGameData.facialGuessVideoCloseView) && Intrinsics.areEqual(this.facialGuessAnswerCloseView, facialGuessGameData.facialGuessAnswerCloseView) && Intrinsics.areEqual(this.facialGuessAnswerMoreView, facialGuessGameData.facialGuessAnswerMoreView) && Intrinsics.areEqual(this.facialGuessErrorText, facialGuessGameData.facialGuessErrorText) && Intrinsics.areEqual(this.facialGuessVideoErrorText, facialGuessGameData.facialGuessVideoErrorText) && Intrinsics.areEqual(this.facialGuessVideoBottomTips, facialGuessGameData.facialGuessVideoBottomTips) && Intrinsics.areEqual(this.facialGuessVideoTitle, facialGuessGameData.facialGuessVideoTitle) && Intrinsics.areEqual(this.facialGuessVideoContent1, facialGuessGameData.facialGuessVideoContent1) && Intrinsics.areEqual(this.facialGuessVideoContent2, facialGuessGameData.facialGuessVideoContent2) && Intrinsics.areEqual(this.facialGuessTitle, facialGuessGameData.facialGuessTitle) && Intrinsics.areEqual(this.facialGuessDescMap, facialGuessGameData.facialGuessDescMap) && Intrinsics.areEqual(this.facialGuessLoadingTitle, facialGuessGameData.facialGuessLoadingTitle) && Intrinsics.areEqual(this.facialGuessLoadingSubTitle, facialGuessGameData.facialGuessLoadingSubTitle) && Intrinsics.areEqual(this.facialGuessResultTitle, facialGuessGameData.facialGuessResultTitle) && Intrinsics.areEqual(this.facialGuessResultSubTitle, facialGuessGameData.facialGuessResultSubTitle) && this.facialGuessExitDialogMaxCount == facialGuessGameData.facialGuessExitDialogMaxCount && this.enableCloseMusic == facialGuessGameData.enableCloseMusic && this.enableRule == facialGuessGameData.enableRule && this.enableRetry == facialGuessGameData.enableRetry && Intrinsics.areEqual(this.closeAlertTitle, facialGuessGameData.closeAlertTitle) && Intrinsics.areEqual(this.closeAlertMessage, facialGuessGameData.closeAlertMessage);
    }

    public int hashCode() {
        String str = this.activeRuleUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.videoUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.videoWideScreenUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.audioUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.clickAudioUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.overTimeAudioUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.facialGuessContentBg;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.facialGuessVideoCloseView;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.facialGuessAnswerCloseView;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.facialGuessAnswerMoreView;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.facialGuessErrorText;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.facialGuessVideoErrorText;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.facialGuessVideoBottomTips;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.facialGuessVideoTitle;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.facialGuessVideoContent1;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.facialGuessVideoContent2;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.facialGuessTitle;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Map<String, String> map = this.facialGuessDescMap;
        int iHashCode18 = (iHashCode17 + (map == null ? 0 : map.hashCode())) * 31;
        String str18 = this.facialGuessLoadingTitle;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.facialGuessLoadingSubTitle;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.facialGuessResultTitle;
        int iHashCode21 = (iHashCode20 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.facialGuessResultSubTitle;
        int iHashCode22 = (((((((((iHashCode21 + (str21 == null ? 0 : str21.hashCode())) * 31) + this.facialGuessExitDialogMaxCount) * 31) + (this.enableCloseMusic ? 1231 : 1237)) * 31) + (this.enableRule ? 1231 : 1237)) * 31) + (this.enableRetry ? 1231 : 1237)) * 31;
        String str22 = this.closeAlertTitle;
        int iHashCode23 = (iHashCode22 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.closeAlertMessage;
        return iHashCode23 + (str23 != null ? str23.hashCode() : 0);
    }

    public String toString() {
        return "FacialGuessGameData(activeRuleUrl=" + this.activeRuleUrl + ", videoUrl=" + this.videoUrl + ", videoWideScreenUrl=" + this.videoWideScreenUrl + ", audioUrl=" + this.audioUrl + ", clickAudioUrl=" + this.clickAudioUrl + ", overTimeAudioUrl=" + this.overTimeAudioUrl + ", facialGuessContentBg=" + this.facialGuessContentBg + ", facialGuessVideoCloseView=" + this.facialGuessVideoCloseView + ", facialGuessAnswerCloseView=" + this.facialGuessAnswerCloseView + ", facialGuessAnswerMoreView=" + this.facialGuessAnswerMoreView + ", facialGuessErrorText=" + this.facialGuessErrorText + ", facialGuessVideoErrorText=" + this.facialGuessVideoErrorText + ", facialGuessVideoBottomTips=" + this.facialGuessVideoBottomTips + ", facialGuessVideoTitle=" + this.facialGuessVideoTitle + ", facialGuessVideoContent1=" + this.facialGuessVideoContent1 + ", facialGuessVideoContent2=" + this.facialGuessVideoContent2 + ", facialGuessTitle=" + this.facialGuessTitle + ", facialGuessDescMap=" + this.facialGuessDescMap + ", facialGuessLoadingTitle=" + this.facialGuessLoadingTitle + ", facialGuessLoadingSubTitle=" + this.facialGuessLoadingSubTitle + ", facialGuessResultTitle=" + this.facialGuessResultTitle + ", facialGuessResultSubTitle=" + this.facialGuessResultSubTitle + ", facialGuessExitDialogMaxCount=" + this.facialGuessExitDialogMaxCount + ", enableCloseMusic=" + this.enableCloseMusic + ", enableRule=" + this.enableRule + ", enableRetry=" + this.enableRetry + ", closeAlertTitle=" + this.closeAlertTitle + ", closeAlertMessage=" + this.closeAlertMessage + ')';
    }

    public final String getActiveRuleUrl() {
        return this.activeRuleUrl;
    }

    public final String getAudioUrl() {
        return this.audioUrl;
    }

    public final String getClickAudioUrl() {
        return this.clickAudioUrl;
    }

    public final String getCloseAlertMessage() {
        return this.closeAlertMessage;
    }

    public final String getCloseAlertTitle() {
        return this.closeAlertTitle;
    }

    public final boolean getEnableCloseMusic() {
        return this.enableCloseMusic;
    }

    public final boolean getEnableRetry() {
        return this.enableRetry;
    }

    public final boolean getEnableRule() {
        return this.enableRule;
    }

    public final String getFacialGuessAnswerCloseView() {
        return this.facialGuessAnswerCloseView;
    }

    public final String getFacialGuessAnswerMoreView() {
        return this.facialGuessAnswerMoreView;
    }

    public final String getFacialGuessContentBg() {
        return this.facialGuessContentBg;
    }

    public final Map<String, String> getFacialGuessDescMap() {
        return this.facialGuessDescMap;
    }

    public final String getFacialGuessErrorText() {
        return this.facialGuessErrorText;
    }

    public final int getFacialGuessExitDialogMaxCount() {
        return this.facialGuessExitDialogMaxCount;
    }

    public final String getFacialGuessLoadingSubTitle() {
        return this.facialGuessLoadingSubTitle;
    }

    public final String getFacialGuessLoadingTitle() {
        return this.facialGuessLoadingTitle;
    }

    public final String getFacialGuessResultSubTitle() {
        return this.facialGuessResultSubTitle;
    }

    public final String getFacialGuessResultTitle() {
        return this.facialGuessResultTitle;
    }

    public final String getFacialGuessTitle() {
        return this.facialGuessTitle;
    }

    public final String getFacialGuessVideoBottomTips() {
        return this.facialGuessVideoBottomTips;
    }

    public final String getFacialGuessVideoCloseView() {
        return this.facialGuessVideoCloseView;
    }

    public final String getFacialGuessVideoContent1() {
        return this.facialGuessVideoContent1;
    }

    public final String getFacialGuessVideoContent2() {
        return this.facialGuessVideoContent2;
    }

    public final String getFacialGuessVideoErrorText() {
        return this.facialGuessVideoErrorText;
    }

    public final String getFacialGuessVideoTitle() {
        return this.facialGuessVideoTitle;
    }

    public final String getOverTimeAudioUrl() {
        return this.overTimeAudioUrl;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final String getVideoWideScreenUrl() {
        return this.videoWideScreenUrl;
    }

    public FacialGuessGameData() {
        this("https://api.amemv.com/magic/eco/runtime/beta/674578123fa0b3073ac6d0fb?should_full_screen=1&hide_nav_bar=1&disable_pop_gesture=true&auto_play_bgm=1&container_bg_color=%23e5f6ff&loading_bg_color=%23e5f6ff&_pia_=1&loader_name=forest&disable_all_bounces=1&appType=douyin&magic_page_no=1&activity=67456aa66aad5404b64b7578", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/face_puzzle_video_3.mp4", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/face_puzzle_wide_screen_video_3.mp4", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_mango_audio_3_1.m4a", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/face_puzzle_click_3.m4a", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/face_puzzle_over_time_audio_3.m4a", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_game_bg_3.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_facial_guess_video_left_icon_5.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_facial_guess_left_icon_5.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_facial_guess_right_icon_5.png", "服务器出小差，请点击重试", "服务器出小差了，请重试", "", "邀请你参与挑战", "限时找五官", "一眼认出我", "当前题目 剩余时间", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(ProfileManager.VERSION, "的眼睛"), TuplesKt.to("2", "的眉毛"), TuplesKt.to("3", "的鼻子"), TuplesKt.to("4", "的嘴巴"), TuplesKt.to("5", "的脸型")), "一眼认出我", "是否真朋友，找出五官见分晓", "题目已完成", "测试结果火速生成中", 1, true, true, true, "确定要退出吗", "现在退出不保留已有的挑战进度");
    }

    public FacialGuessGameData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Map<String, String> map, String str18, String str19, String str20, String str21, int i, boolean z, boolean z2, boolean z3, String str22, String str23) {
        this.activeRuleUrl = str;
        this.videoUrl = str2;
        this.videoWideScreenUrl = str3;
        this.audioUrl = str4;
        this.clickAudioUrl = str5;
        this.overTimeAudioUrl = str6;
        this.facialGuessContentBg = str7;
        this.facialGuessVideoCloseView = str8;
        this.facialGuessAnswerCloseView = str9;
        this.facialGuessAnswerMoreView = str10;
        this.facialGuessErrorText = str11;
        this.facialGuessVideoErrorText = str12;
        this.facialGuessVideoBottomTips = str13;
        this.facialGuessVideoTitle = str14;
        this.facialGuessVideoContent1 = str15;
        this.facialGuessVideoContent2 = str16;
        this.facialGuessTitle = str17;
        this.facialGuessDescMap = map;
        this.facialGuessLoadingTitle = str18;
        this.facialGuessLoadingSubTitle = str19;
        this.facialGuessResultTitle = str20;
        this.facialGuessResultSubTitle = str21;
        this.facialGuessExitDialogMaxCount = i;
        this.enableCloseMusic = z;
        this.enableRule = z2;
        this.enableRetry = z3;
        this.closeAlertTitle = str22;
        this.closeAlertMessage = str23;
    }
}
