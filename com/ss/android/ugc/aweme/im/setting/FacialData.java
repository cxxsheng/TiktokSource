package com.ss.android.ugc.aweme.im.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.FacialGuessShootInfo;
import java.io.Serializable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FacialData implements Serializable {

    @SerializedName("active_enable")
    public final boolean active_enable;

    @SerializedName("download_img_by_subthread")
    public final boolean downloadImgBySubThread;

    @SerializedName("enable_error_mob")
    public final boolean enableErrorMob;

    @SerializedName("facial_guess_card")
    public final FacialGuessMessageCard facialGuessCardData;

    @SerializedName("answering_setting")
    public final FacialGuessGameData facialGuessGameData;

    @SerializedName("facial_guess_shoot_info")
    public final FacialGuessShootInfo facialGuessShootInfo;

    @SerializedName("nle_send_msg_global_fix")
    public final boolean fixGlobalEnable;

    @SerializedName("game_hint_text")
    public final String gameHintText;

    @SerializedName("game_push_text")
    public final String gamePushText;

    @SerializedName("game_ref_content")
    public final String gameRefContent;

    @SerializedName("keva_enable")
    public final boolean kevaEnable;

    @SerializedName("max_file_size")
    public final int maxFileSize;

    @SerializedName("nle_destroy_in_main_thread")
    public final boolean nleDestroyInMainThread;

    @SerializedName("oom_fix_enable")
    public final boolean oomFixEnable;

    @SerializedName("pre_download_enable")
    public final boolean preDownloadEnable;

    @SerializedName("result_hint_text")
    public final String resultHintText;

    @SerializedName("result_push_text")
    public final String resultPushText;

    @SerializedName("result_ref_content")
    public final String resultRefContent;

    @SerializedName("retry_fix_enable")
    public final boolean retryFixEnable;

    @SerializedName("schema_fix_enable")
    public final boolean schemaFixEnable;

    @SerializedName("share_hint_text")
    public final String shareHintText;

    @SerializedName("share_push_text")
    public final String sharePushText;

    @SerializedName("share_ref_content")
    public final String shareRefContent;

    @SerializedName("wide_screen_bias")
    public final double wideScreenBias;

    public final FacialData copy(boolean z, boolean z2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, double d, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, FacialGuessMessageCard facialGuessMessageCard, FacialGuessGameData facialGuessGameData, FacialGuessShootInfo facialGuessShootInfo) {
        return new FacialData(z, z2, str, str2, str3, str4, str5, str6, str7, str8, str9, i, d, z3, z4, z5, z6, z7, z8, z9, z10, facialGuessMessageCard, facialGuessGameData, facialGuessShootInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FacialData)) {
            return false;
        }
        FacialData facialData = (FacialData) obj;
        return this.active_enable == facialData.active_enable && this.enableErrorMob == facialData.enableErrorMob && Intrinsics.areEqual(this.sharePushText, facialData.sharePushText) && Intrinsics.areEqual(this.shareHintText, facialData.shareHintText) && Intrinsics.areEqual(this.gamePushText, facialData.gamePushText) && Intrinsics.areEqual(this.gameHintText, facialData.gameHintText) && Intrinsics.areEqual(this.resultPushText, facialData.resultPushText) && Intrinsics.areEqual(this.resultHintText, facialData.resultHintText) && Intrinsics.areEqual(this.shareRefContent, facialData.shareRefContent) && Intrinsics.areEqual(this.gameRefContent, facialData.gameRefContent) && Intrinsics.areEqual(this.resultRefContent, facialData.resultRefContent) && this.maxFileSize == facialData.maxFileSize && Double.compare(this.wideScreenBias, facialData.wideScreenBias) == 0 && this.preDownloadEnable == facialData.preDownloadEnable && this.downloadImgBySubThread == facialData.downloadImgBySubThread && this.nleDestroyInMainThread == facialData.nleDestroyInMainThread && this.kevaEnable == facialData.kevaEnable && this.schemaFixEnable == facialData.schemaFixEnable && this.retryFixEnable == facialData.retryFixEnable && this.oomFixEnable == facialData.oomFixEnable && this.fixGlobalEnable == facialData.fixGlobalEnable && Intrinsics.areEqual(this.facialGuessCardData, facialData.facialGuessCardData) && Intrinsics.areEqual(this.facialGuessGameData, facialData.facialGuessGameData) && Intrinsics.areEqual(this.facialGuessShootInfo, facialData.facialGuessShootInfo);
    }

    public int hashCode() {
        int i = (((this.active_enable ? 1231 : 1237) * 31) + (this.enableErrorMob ? 1231 : 1237)) * 31;
        String str = this.sharePushText;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shareHintText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gamePushText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.gameHintText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.resultPushText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.resultHintText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.shareRefContent;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.gameRefContent;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.resultRefContent;
        int iHashCode9 = (((iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.maxFileSize) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.wideScreenBias);
        int i2 = (((((((((((((((((iHashCode9 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + (this.preDownloadEnable ? 1231 : 1237)) * 31) + (this.downloadImgBySubThread ? 1231 : 1237)) * 31) + (this.nleDestroyInMainThread ? 1231 : 1237)) * 31) + (this.kevaEnable ? 1231 : 1237)) * 31) + (this.schemaFixEnable ? 1231 : 1237)) * 31) + (this.retryFixEnable ? 1231 : 1237)) * 31) + (this.oomFixEnable ? 1231 : 1237)) * 31) + (this.fixGlobalEnable ? 1231 : 1237)) * 31;
        FacialGuessMessageCard facialGuessMessageCard = this.facialGuessCardData;
        int iHashCode10 = (i2 + (facialGuessMessageCard == null ? 0 : facialGuessMessageCard.hashCode())) * 31;
        FacialGuessGameData facialGuessGameData = this.facialGuessGameData;
        int iHashCode11 = (iHashCode10 + (facialGuessGameData == null ? 0 : facialGuessGameData.hashCode())) * 31;
        FacialGuessShootInfo facialGuessShootInfo = this.facialGuessShootInfo;
        return iHashCode11 + (facialGuessShootInfo != null ? facialGuessShootInfo.hashCode() : 0);
    }

    public String toString() {
        return "FacialData(active_enable=" + this.active_enable + ", enableErrorMob=" + this.enableErrorMob + ", sharePushText=" + this.sharePushText + ", shareHintText=" + this.shareHintText + ", gamePushText=" + this.gamePushText + ", gameHintText=" + this.gameHintText + ", resultPushText=" + this.resultPushText + ", resultHintText=" + this.resultHintText + ", shareRefContent=" + this.shareRefContent + ", gameRefContent=" + this.gameRefContent + ", resultRefContent=" + this.resultRefContent + ", maxFileSize=" + this.maxFileSize + ", wideScreenBias=" + this.wideScreenBias + ", preDownloadEnable=" + this.preDownloadEnable + ", downloadImgBySubThread=" + this.downloadImgBySubThread + ", nleDestroyInMainThread=" + this.nleDestroyInMainThread + ", kevaEnable=" + this.kevaEnable + ", schemaFixEnable=" + this.schemaFixEnable + ", retryFixEnable=" + this.retryFixEnable + ", oomFixEnable=" + this.oomFixEnable + ", fixGlobalEnable=" + this.fixGlobalEnable + ", facialGuessCardData=" + this.facialGuessCardData + ", facialGuessGameData=" + this.facialGuessGameData + ", facialGuessShootInfo=" + this.facialGuessShootInfo + ')';
    }

    public final boolean getActive_enable() {
        return this.active_enable;
    }

    public final boolean getDownloadImgBySubThread() {
        return this.downloadImgBySubThread;
    }

    public final boolean getEnableErrorMob() {
        return this.enableErrorMob;
    }

    public final FacialGuessMessageCard getFacialGuessCardData() {
        return this.facialGuessCardData;
    }

    public final FacialGuessGameData getFacialGuessGameData() {
        return this.facialGuessGameData;
    }

    public final FacialGuessShootInfo getFacialGuessShootInfo() {
        return this.facialGuessShootInfo;
    }

    public final boolean getFixGlobalEnable() {
        return this.fixGlobalEnable;
    }

    public final String getGameHintText() {
        return this.gameHintText;
    }

    public final String getGamePushText() {
        return this.gamePushText;
    }

    public final String getGameRefContent() {
        return this.gameRefContent;
    }

    public final boolean getKevaEnable() {
        return this.kevaEnable;
    }

    public final int getMaxFileSize() {
        return this.maxFileSize;
    }

    public final boolean getNleDestroyInMainThread() {
        return this.nleDestroyInMainThread;
    }

    public final boolean getOomFixEnable() {
        return this.oomFixEnable;
    }

    public final boolean getPreDownloadEnable() {
        return this.preDownloadEnable;
    }

    public final String getResultHintText() {
        return this.resultHintText;
    }

    public final String getResultPushText() {
        return this.resultPushText;
    }

    public final String getResultRefContent() {
        return this.resultRefContent;
    }

    public final boolean getRetryFixEnable() {
        return this.retryFixEnable;
    }

    public final boolean getSchemaFixEnable() {
        return this.schemaFixEnable;
    }

    public final String getShareHintText() {
        return this.shareHintText;
    }

    public final String getSharePushText() {
        return this.sharePushText;
    }

    public final String getShareRefContent() {
        return this.shareRefContent;
    }

    public final double getWideScreenBias() {
        return this.wideScreenBias;
    }

    public FacialData() {
        this(true, true, "分享「一眼认出我」挑战", "分享「一眼认出我」挑战", "邀请你参与「一眼认出我」挑战", "参与「一眼认出我」挑战", "查看「一眼认出我」挑战结果", "查看「一眼认出我」挑战结果", "[一眼认出我 · 发起挑战]", "[一眼认出我 · 参与挑战]", "[一眼认出我 · 查看结果]", 5, 0.8d, true, true, true, true, true, true, true, true, new FacialGuessMessageCard("https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_result_ref_bg_light.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_facial_guess_ref_bg_dark_3.png", "一眼认出我", new FacialGuessCardData("https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_card_bg_light_3.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_card_bg_dark_3.png", null, "一眼认出我", "是否是真朋友，找出五官见分晓", "去看看", null, null, null, "活动已结束", "暂无参与资格", "sslocal://annie_redirect?entry=page_face_question_entry&default_schema=aweme%3A%2F%2Fhunter_lynxview%2F%3Fchannel%3Dim_commerce_reactlynx%26bundle%3Dpage_face_question_entry%2Ftemplate.js%26surl%3Dhttps%253A%252F%252Flf-dy-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252Ffe%252Fdouyin%252Fim%252Fim_commerce_reactlynx%252Fpage_face_question_entry%252Ftemplate.js%26hide_nav_bar%3D1%26should_full_screen%3D1%26enable_font_scale%3D1%26ab_params%3Dmango_face_question_fe%252Cim_mango25_recognize_sense_reverse", null, null, null, null, null, null, null, null, null, null, null, null, null, null, ImSdkSlowDbOpCostLimitSettings.DEFAULT, true, 0.66f, 1.0f, 0.15f), new FacialGuessCardData("https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_card_bg_light_3.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_card_bg_dark_3.png", null, "一眼认出我", "是否是真朋友，找出五官见分晓", "去看看", null, null, null, "挑战已失效", null, "sslocal://annie_redirect?entry=page_face_question_preview&default_schema=aweme%3A%2F%2Fhunter_lynxview%2F%3Fchannel%3Dim_commerce_reactlynx%26bundle%3Dpage_face_question_preview%2Ftemplate.js%26surl%3Dhttps%253A%252F%252Flf-dy-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252Ffe%252Fdouyin%252Fim%252Fim_commerce_reactlynx%252Fpage_face_question_preview%252Ftemplate.js%26hide_nav_bar%3D1%26should_full_screen%3D1%26enable_font_scale%3D1%26ab_params%3Dmango_face_question_fe%252Cim_mango25_recognize_sense_reverse", "待挑战", "已挑战", "群内", "人已挑战", "开始挑战", "再次挑战", null, null, null, null, null, null, null, null, ImSdkSlowDbOpCostLimitSettings.DEFAULT, true, 0.66f, 1.0f, 0.15f), new FacialGuessCardData("https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_pure_card_bg_light_3.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_pure_card_bg_dark_3.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_facial_guess_card_icon_default_3.png", "一眼认出我", "完成了挑战", "查看挑战结果", null, null, null, "结果已失效", null, "sslocal://annie_redirect?entry=page_face_question_result&default_schema=aweme%3A%2F%2Fhunter_lynxview%2F%3Fchannel%3Dim_commerce_reactlynx%26bundle%3Dpage_face_question_result%2Ftemplate.js%26surl%3Dhttps%253A%252F%252Flf-dy-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252Ffe%252Fdouyin%252Fim%252Fim_commerce_reactlynx%252Fpage_face_question_result%252Ftemplate.js%26hide_nav_bar%3D1%26should_full_screen%3D1%26enable_font_scale%3D1%26block_back_press%3D1%26ab_params%3Dmango_face_question_fe%252Cim_mango25_recognize_sense_reverse", null, null, null, null, null, null, null, null, null, null, null, null, null, null, ImSdkSlowDbOpCostLimitSettings.DEFAULT, true, 0.66f, 1.0f, 0.15f)), new FacialGuessGameData("https://api.amemv.com/magic/eco/runtime/beta/674578123fa0b3073ac6d0fb?should_full_screen=1&hide_nav_bar=1&disable_pop_gesture=true&auto_play_bgm=1&container_bg_color=%23e5f6ff&loading_bg_color=%23e5f6ff&_pia_=1&loader_name=forest&disable_all_bounces=1&appType=douyin&magic_page_no=1&activity=67456aa66aad5404b64b7578", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/face_puzzle_video_3.mp4", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/face_puzzle_wide_screen_video_3.mp4", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_mango_audio_3_1.m4a", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/face_puzzle_click_3.m4a", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/face_puzzle_over_time_audio_3.m4a", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_game_bg_3.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_facial_guess_video_left_icon_5.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_facial_guess_left_icon_5.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_facial_guess_right_icon_5.png", "服务器出小差，请点击重试", "服务器出小差了，请重试", "", "邀请你参与挑战", "限时找五官", "一眼认出我", "当前题目 剩余时间", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(ProfileManager.VERSION, "的眼睛"), TuplesKt.to("2", "的眉毛"), TuplesKt.to("3", "的鼻子"), TuplesKt.to("4", "的嘴巴"), TuplesKt.to("5", "的脸型")), "一眼认出我", "是否真朋友，找出五官见分晓", "题目已完成", "测试结果火速生成中", 1, true, true, true, "确定要退出吗", "现在退出不保留已有的挑战进度"), new FacialGuessShootInfo("请拍摄一张清晰人脸", "请确保光线充足", "确保正对手机，脸部无遮挡，光照充足", "未识别到清晰人脸", "请确保图片仅包含单人且正脸清晰可见", "人脸审核不通过", "重新选择", "确认并生成测试题", "请确保所使用的图片具有合法授权", "未识别到清晰人脸\n请确保单人且正脸清晰可见", "人脸审核不通过\n请重新拍摄或上传", "重新拍摄", "重试", "92915515", "92915514", Float.valueOf(10.0f), Float.valueOf(20.0f), Float.valueOf(20.0f), Float.valueOf(0.7f), "点击这里调整美颜参数", "测试题不存在或被删除", "我知道了"));
    }

    public FacialData(boolean z, boolean z2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, double d, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, FacialGuessMessageCard facialGuessMessageCard, FacialGuessGameData facialGuessGameData, FacialGuessShootInfo facialGuessShootInfo) {
        this.active_enable = z;
        this.enableErrorMob = z2;
        this.sharePushText = str;
        this.shareHintText = str2;
        this.gamePushText = str3;
        this.gameHintText = str4;
        this.resultPushText = str5;
        this.resultHintText = str6;
        this.shareRefContent = str7;
        this.gameRefContent = str8;
        this.resultRefContent = str9;
        this.maxFileSize = i;
        this.wideScreenBias = d;
        this.preDownloadEnable = z3;
        this.downloadImgBySubThread = z4;
        this.nleDestroyInMainThread = z5;
        this.kevaEnable = z6;
        this.schemaFixEnable = z7;
        this.retryFixEnable = z8;
        this.oomFixEnable = z9;
        this.fixGlobalEnable = z10;
        this.facialGuessCardData = facialGuessMessageCard;
        this.facialGuessGameData = facialGuessGameData;
        this.facialGuessShootInfo = facialGuessShootInfo;
    }
}
