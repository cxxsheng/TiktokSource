package com.ss.android.ugc.aweme.im;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FacialGuessShootInfo implements Serializable {

    @SerializedName("album_face_model_fail_btn")
    public final String albumFaceModelFailBtn;

    @SerializedName("album_face_model_fail_title")
    public final String albumFaceModelFailTitle;

    @SerializedName("album_face_recognize_fail_subtitle")
    public final String albumFaceRecognizeFailSubtitle;

    @SerializedName("album_face_recognize_fail_title")
    public final String albumFaceRecognizeFailTitle;

    @SerializedName("beauty_adjust_pop_text")
    public final String beautyPopText;

    @SerializedName("camera_beauty_adjust_value")
    public final Float beautyValue;

    @SerializedName("edit_page_face_model_check_fail_notice")
    public final String editFaceModelFail;

    @SerializedName("edit_page_face_recognize_fail_notice")
    public final String editFaceRecognizeFail;

    @SerializedName("edit_page_pic_legal_tips")
    public final String editPicLegalTips;

    @SerializedName("edit_page_retry_btn")
    public final String editRetryBtn;

    @SerializedName("edit_page_time_out_retry_btn")
    public final String editTimeOutRetryBtn;

    @SerializedName("face_detect_effect_timeout_second")
    public final Float faceCheckTimeOutThreshold;

    @SerializedName("answer_stage_effect_timeout_second")
    public final Float faceMergeTimeOutThreshold;

    @SerializedName("split_effect_timeout_second")
    public final Float faceSplitTimeOutThreshold;

    @SerializedName("edit_page_generate_exercise_btn")
    public final String generateExerciseBtn;

    @SerializedName("merge_face_effect_id")
    public final String mergeFaceEffectId;

    @SerializedName("question_not_exist_alert_confirm_text")
    public final String notExistDialogBtnText;

    @SerializedName("question_not_exist_alert_title")
    public final String notExistDialogTitle;

    @SerializedName("shoot_page_dark_title")
    public final String shootPageDarkTitle;

    @SerializedName("shoot_page_normal_title")
    public final String shootPageNormalTitle;

    @SerializedName("shoot_page_top_subtitle")
    public final String shootPageSubTitle;

    @SerializedName("split_face_effect_id")
    public final String splitFaceEffectId;

    public final FacialGuessShootInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Float f, Float f2, Float f3, Float f4, String str16, String str17, String str18) {
        return new FacialGuessShootInfo(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, f, f2, f3, f4, str16, str17, str18);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FacialGuessShootInfo)) {
            return false;
        }
        FacialGuessShootInfo facialGuessShootInfo = (FacialGuessShootInfo) obj;
        return Intrinsics.areEqual(this.shootPageNormalTitle, facialGuessShootInfo.shootPageNormalTitle) && Intrinsics.areEqual(this.shootPageDarkTitle, facialGuessShootInfo.shootPageDarkTitle) && Intrinsics.areEqual(this.shootPageSubTitle, facialGuessShootInfo.shootPageSubTitle) && Intrinsics.areEqual(this.albumFaceRecognizeFailTitle, facialGuessShootInfo.albumFaceRecognizeFailTitle) && Intrinsics.areEqual(this.albumFaceRecognizeFailSubtitle, facialGuessShootInfo.albumFaceRecognizeFailSubtitle) && Intrinsics.areEqual(this.albumFaceModelFailTitle, facialGuessShootInfo.albumFaceModelFailTitle) && Intrinsics.areEqual(this.albumFaceModelFailBtn, facialGuessShootInfo.albumFaceModelFailBtn) && Intrinsics.areEqual(this.generateExerciseBtn, facialGuessShootInfo.generateExerciseBtn) && Intrinsics.areEqual(this.editPicLegalTips, facialGuessShootInfo.editPicLegalTips) && Intrinsics.areEqual(this.editFaceRecognizeFail, facialGuessShootInfo.editFaceRecognizeFail) && Intrinsics.areEqual(this.editFaceModelFail, facialGuessShootInfo.editFaceModelFail) && Intrinsics.areEqual(this.editRetryBtn, facialGuessShootInfo.editRetryBtn) && Intrinsics.areEqual(this.editTimeOutRetryBtn, facialGuessShootInfo.editTimeOutRetryBtn) && Intrinsics.areEqual(this.splitFaceEffectId, facialGuessShootInfo.splitFaceEffectId) && Intrinsics.areEqual(this.mergeFaceEffectId, facialGuessShootInfo.mergeFaceEffectId) && Intrinsics.areEqual((Object) this.faceCheckTimeOutThreshold, (Object) facialGuessShootInfo.faceCheckTimeOutThreshold) && Intrinsics.areEqual((Object) this.faceSplitTimeOutThreshold, (Object) facialGuessShootInfo.faceSplitTimeOutThreshold) && Intrinsics.areEqual((Object) this.faceMergeTimeOutThreshold, (Object) facialGuessShootInfo.faceMergeTimeOutThreshold) && Intrinsics.areEqual((Object) this.beautyValue, (Object) facialGuessShootInfo.beautyValue) && Intrinsics.areEqual(this.beautyPopText, facialGuessShootInfo.beautyPopText) && Intrinsics.areEqual(this.notExistDialogTitle, facialGuessShootInfo.notExistDialogTitle) && Intrinsics.areEqual(this.notExistDialogBtnText, facialGuessShootInfo.notExistDialogBtnText);
    }

    public int hashCode() {
        String str = this.shootPageNormalTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shootPageDarkTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shootPageSubTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.albumFaceRecognizeFailTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.albumFaceRecognizeFailSubtitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.albumFaceModelFailTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.albumFaceModelFailBtn;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.generateExerciseBtn;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.editPicLegalTips;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.editFaceRecognizeFail;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.editFaceModelFail;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.editRetryBtn;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.editTimeOutRetryBtn;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.splitFaceEffectId;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.mergeFaceEffectId;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Float f = this.faceCheckTimeOutThreshold;
        int iHashCode16 = (iHashCode15 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.faceSplitTimeOutThreshold;
        int iHashCode17 = (iHashCode16 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.faceMergeTimeOutThreshold;
        int iHashCode18 = (iHashCode17 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.beautyValue;
        int iHashCode19 = (iHashCode18 + (f4 == null ? 0 : f4.hashCode())) * 31;
        String str16 = this.beautyPopText;
        int iHashCode20 = (iHashCode19 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.notExistDialogTitle;
        int iHashCode21 = (iHashCode20 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.notExistDialogBtnText;
        return iHashCode21 + (str18 != null ? str18.hashCode() : 0);
    }

    public String toString() {
        return "FacialGuessShootInfo(shootPageNormalTitle=" + this.shootPageNormalTitle + ", shootPageDarkTitle=" + this.shootPageDarkTitle + ", shootPageSubTitle=" + this.shootPageSubTitle + ", albumFaceRecognizeFailTitle=" + this.albumFaceRecognizeFailTitle + ", albumFaceRecognizeFailSubtitle=" + this.albumFaceRecognizeFailSubtitle + ", albumFaceModelFailTitle=" + this.albumFaceModelFailTitle + ", albumFaceModelFailBtn=" + this.albumFaceModelFailBtn + ", generateExerciseBtn=" + this.generateExerciseBtn + ", editPicLegalTips=" + this.editPicLegalTips + ", editFaceRecognizeFail=" + this.editFaceRecognizeFail + ", editFaceModelFail=" + this.editFaceModelFail + ", editRetryBtn=" + this.editRetryBtn + ", editTimeOutRetryBtn=" + this.editTimeOutRetryBtn + ", splitFaceEffectId=" + this.splitFaceEffectId + ", mergeFaceEffectId=" + this.mergeFaceEffectId + ", faceCheckTimeOutThreshold=" + this.faceCheckTimeOutThreshold + ", faceSplitTimeOutThreshold=" + this.faceSplitTimeOutThreshold + ", faceMergeTimeOutThreshold=" + this.faceMergeTimeOutThreshold + ", beautyValue=" + this.beautyValue + ", beautyPopText=" + this.beautyPopText + ", notExistDialogTitle=" + this.notExistDialogTitle + ", notExistDialogBtnText=" + this.notExistDialogBtnText + ')';
    }

    public final String getAlbumFaceModelFailBtn() {
        return this.albumFaceModelFailBtn;
    }

    public final String getAlbumFaceModelFailTitle() {
        return this.albumFaceModelFailTitle;
    }

    public final String getAlbumFaceRecognizeFailSubtitle() {
        return this.albumFaceRecognizeFailSubtitle;
    }

    public final String getAlbumFaceRecognizeFailTitle() {
        return this.albumFaceRecognizeFailTitle;
    }

    public final String getBeautyPopText() {
        return this.beautyPopText;
    }

    public final Float getBeautyValue() {
        return this.beautyValue;
    }

    public final String getEditFaceModelFail() {
        return this.editFaceModelFail;
    }

    public final String getEditFaceRecognizeFail() {
        return this.editFaceRecognizeFail;
    }

    public final String getEditPicLegalTips() {
        return this.editPicLegalTips;
    }

    public final String getEditRetryBtn() {
        return this.editRetryBtn;
    }

    public final String getEditTimeOutRetryBtn() {
        return this.editTimeOutRetryBtn;
    }

    public final Float getFaceCheckTimeOutThreshold() {
        return this.faceCheckTimeOutThreshold;
    }

    public final Float getFaceMergeTimeOutThreshold() {
        return this.faceMergeTimeOutThreshold;
    }

    public final Float getFaceSplitTimeOutThreshold() {
        return this.faceSplitTimeOutThreshold;
    }

    public final String getGenerateExerciseBtn() {
        return this.generateExerciseBtn;
    }

    public final String getMergeFaceEffectId() {
        return this.mergeFaceEffectId;
    }

    public final String getNotExistDialogBtnText() {
        return this.notExistDialogBtnText;
    }

    public final String getNotExistDialogTitle() {
        return this.notExistDialogTitle;
    }

    public final String getShootPageDarkTitle() {
        return this.shootPageDarkTitle;
    }

    public final String getShootPageNormalTitle() {
        return this.shootPageNormalTitle;
    }

    public final String getShootPageSubTitle() {
        return this.shootPageSubTitle;
    }

    public final String getSplitFaceEffectId() {
        return this.splitFaceEffectId;
    }

    public FacialGuessShootInfo() {
        this("请拍摄一张清晰人脸", "请确保光线充足", "确保正对手机，脸部无遮挡，光照充足", "未识别到清晰人脸", "请确保图片仅包含单人且正脸清晰可见", "人脸审核不通过", "重新选择", "确认并生成测试题", "请确保所使用的图片具有合法授权", "未识别到清晰人脸\n请确保单人且正脸清晰可见", "人脸审核不通过\n请重新拍摄或上传", "重新拍摄", "重试", "92915515", "92915514", Float.valueOf(10.0f), Float.valueOf(20.0f), Float.valueOf(20.0f), Float.valueOf(0.7f), "点击这里调整美颜参数", "测试题不存在或被删除", "我知道了");
    }

    public FacialGuessShootInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Float f, Float f2, Float f3, Float f4, String str16, String str17, String str18) {
        this.shootPageNormalTitle = str;
        this.shootPageDarkTitle = str2;
        this.shootPageSubTitle = str3;
        this.albumFaceRecognizeFailTitle = str4;
        this.albumFaceRecognizeFailSubtitle = str5;
        this.albumFaceModelFailTitle = str6;
        this.albumFaceModelFailBtn = str7;
        this.generateExerciseBtn = str8;
        this.editPicLegalTips = str9;
        this.editFaceRecognizeFail = str10;
        this.editFaceModelFail = str11;
        this.editRetryBtn = str12;
        this.editTimeOutRetryBtn = str13;
        this.splitFaceEffectId = str14;
        this.mergeFaceEffectId = str15;
        this.faceCheckTimeOutThreshold = f;
        this.faceSplitTimeOutThreshold = f2;
        this.faceMergeTimeOutThreshold = f3;
        this.beautyValue = f4;
        this.beautyPopText = str16;
        this.notExistDialogTitle = str17;
        this.notExistDialogBtnText = str18;
    }
}
