package com.ss.android.ugc.aweme.im.setting;

import O.O;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FacialGuessCardData implements Serializable {

    @SerializedName("alpha")
    public final float alpha;

    @SerializedName("alpha_dark")
    public final float alphaDark;

    @SerializedName("alpha_light")
    public final float alphaLight;

    @SerializedName("card_answer_again_btn_text")
    public final String cardAnswerAgainBtnText;

    @SerializedName("card_answer_start_btn_text")
    public final String cardAnswerStartBtnText;

    @SerializedName("card_btn_bg")
    public final String cardBtnBg;

    @SerializedName("card_btn_bg_again_dark")
    public final String cardBtnBgAgainDark;

    @SerializedName("card_btn_bg_again_light")
    public final String cardBtnBgAgainLight;

    @SerializedName("card_btn_bg_answer_again_dark")
    public final String cardBtnBgAnswerAgainDark;

    @SerializedName("card_btn_bg_answer_again_light")
    public final String cardBtnBgAnswerAgainLight;

    @SerializedName("card_btn_bg_answer_start_dark")
    public final String cardBtnBgAnswerStartDark;

    @SerializedName("card_btn_bg_answer_start_light")
    public final String cardBtnBgAnswerStartLight;

    @SerializedName("card_btn_bg_dark")
    public final String cardBtnBgDark;

    @SerializedName("card_btn_bg_exercise_dark")
    public final String cardBtnBgExerciseDark;

    @SerializedName("card_btn_bg_exercise_light")
    public final String cardBtnBgExerciseLight;

    @SerializedName("card_btn_bg_invalid")
    public final String cardBtnBgInvalid;

    @SerializedName("card_btn_down_invalid_text")
    public final String cardBtnDownInvalidText;

    @SerializedName("card_btn_invalid_text")
    public final String cardBtnInvalidText;

    @SerializedName("card_btn_text")
    public final String cardBtnText;

    @SerializedName("card_cache_timestamp")
    public final long cardCacheTimestamp;

    @SerializedName("card_content_bg")
    public final String cardContentBg;

    @SerializedName("card_content_bg_dark")
    public final String cardContentBgDark;

    @SerializedName("card_exercise_finished_btn_text")
    public final String cardExerciseFinishedBtnText;

    @SerializedName("card_exercise_wait_btn_text")
    public final String cardExerciseWaitBtnText;

    @SerializedName("card_master_group_chat_btn_text1")
    public final String cardMasterGroupChatBtnText1;

    @SerializedName("card_master_group_chat_btn_text2")
    public final String cardMasterGroupChatBtnText2;

    @SerializedName("card_schema")
    public final String cardSchema;

    @SerializedName("card_sub_title")
    public final String cardSubTitle;

    @SerializedName("card_title")
    public final String cardTitle;

    @SerializedName("default_card_icon")
    public final String defaultCardIcon;

    @SerializedName("enable_request")
    public final boolean enableRequest;

    public final FacialGuessCardData copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, long j, boolean z, float f, float f2, float f3) {
        return new FacialGuessCardData(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, j, z, f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FacialGuessCardData)) {
            return false;
        }
        FacialGuessCardData facialGuessCardData = (FacialGuessCardData) obj;
        return Intrinsics.areEqual(this.cardContentBg, facialGuessCardData.cardContentBg) && Intrinsics.areEqual(this.cardContentBgDark, facialGuessCardData.cardContentBgDark) && Intrinsics.areEqual(this.defaultCardIcon, facialGuessCardData.defaultCardIcon) && Intrinsics.areEqual(this.cardTitle, facialGuessCardData.cardTitle) && Intrinsics.areEqual(this.cardSubTitle, facialGuessCardData.cardSubTitle) && Intrinsics.areEqual(this.cardBtnText, facialGuessCardData.cardBtnText) && Intrinsics.areEqual(this.cardBtnBg, facialGuessCardData.cardBtnBg) && Intrinsics.areEqual(this.cardBtnBgDark, facialGuessCardData.cardBtnBgDark) && Intrinsics.areEqual(this.cardBtnBgInvalid, facialGuessCardData.cardBtnBgInvalid) && Intrinsics.areEqual(this.cardBtnInvalidText, facialGuessCardData.cardBtnInvalidText) && Intrinsics.areEqual(this.cardBtnDownInvalidText, facialGuessCardData.cardBtnDownInvalidText) && Intrinsics.areEqual(this.cardSchema, facialGuessCardData.cardSchema) && Intrinsics.areEqual(this.cardExerciseWaitBtnText, facialGuessCardData.cardExerciseWaitBtnText) && Intrinsics.areEqual(this.cardExerciseFinishedBtnText, facialGuessCardData.cardExerciseFinishedBtnText) && Intrinsics.areEqual(this.cardMasterGroupChatBtnText1, facialGuessCardData.cardMasterGroupChatBtnText1) && Intrinsics.areEqual(this.cardMasterGroupChatBtnText2, facialGuessCardData.cardMasterGroupChatBtnText2) && Intrinsics.areEqual(this.cardAnswerStartBtnText, facialGuessCardData.cardAnswerStartBtnText) && Intrinsics.areEqual(this.cardAnswerAgainBtnText, facialGuessCardData.cardAnswerAgainBtnText) && Intrinsics.areEqual(this.cardBtnBgExerciseLight, facialGuessCardData.cardBtnBgExerciseLight) && Intrinsics.areEqual(this.cardBtnBgExerciseDark, facialGuessCardData.cardBtnBgExerciseDark) && Intrinsics.areEqual(this.cardBtnBgAnswerStartLight, facialGuessCardData.cardBtnBgAnswerStartLight) && Intrinsics.areEqual(this.cardBtnBgAnswerStartDark, facialGuessCardData.cardBtnBgAnswerStartDark) && Intrinsics.areEqual(this.cardBtnBgAnswerAgainLight, facialGuessCardData.cardBtnBgAnswerAgainLight) && Intrinsics.areEqual(this.cardBtnBgAnswerAgainDark, facialGuessCardData.cardBtnBgAnswerAgainDark) && Intrinsics.areEqual(this.cardBtnBgAgainLight, facialGuessCardData.cardBtnBgAgainLight) && Intrinsics.areEqual(this.cardBtnBgAgainDark, facialGuessCardData.cardBtnBgAgainDark) && this.cardCacheTimestamp == facialGuessCardData.cardCacheTimestamp && this.enableRequest == facialGuessCardData.enableRequest && Float.compare(this.alpha, facialGuessCardData.alpha) == 0 && Float.compare(this.alphaLight, facialGuessCardData.alphaLight) == 0 && Float.compare(this.alphaDark, facialGuessCardData.alphaDark) == 0;
    }

    public int hashCode() {
        String str = this.cardContentBg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardContentBgDark;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.defaultCardIcon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cardTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cardSubTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cardBtnText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.cardBtnBg;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cardBtnBgDark;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.cardBtnBgInvalid;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.cardBtnInvalidText;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.cardBtnDownInvalidText;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.cardSchema;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.cardExerciseWaitBtnText;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.cardExerciseFinishedBtnText;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.cardMasterGroupChatBtnText1;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.cardMasterGroupChatBtnText2;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.cardAnswerStartBtnText;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.cardAnswerAgainBtnText;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.cardBtnBgExerciseLight;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.cardBtnBgExerciseDark;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.cardBtnBgAnswerStartLight;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.cardBtnBgAnswerStartDark;
        int iHashCode22 = (iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.cardBtnBgAnswerAgainLight;
        int iHashCode23 = (iHashCode22 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.cardBtnBgAnswerAgainDark;
        int iHashCode24 = (iHashCode23 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.cardBtnBgAgainLight;
        int iHashCode25 = (iHashCode24 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.cardBtnBgAgainDark;
        int iHashCode26 = (iHashCode25 + (str26 != null ? str26.hashCode() : 0)) * 31;
        long j = this.cardCacheTimestamp;
        return ((((((((iHashCode26 + ((int) (j ^ (j >>> 32)))) * 31) + (this.enableRequest ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.alpha)) * 31) + Float.floatToIntBits(this.alphaLight)) * 31) + Float.floatToIntBits(this.alphaDark);
    }

    public String toString() {
        return O.C("FacialGuessCardData(cardContentBg=", this.cardContentBg, ", cardContentBgDark=", this.cardContentBgDark, ", defaultCardIcon=", this.defaultCardIcon, ", cardTitle=", this.cardTitle, ", cardSubTitle=", this.cardSubTitle, ", cardBtnText=", this.cardBtnText, ", cardBtnBg=", this.cardBtnBg, ", cardBtnBgDark=", this.cardBtnBgDark, ", cardBtnBgInvalid=", this.cardBtnBgInvalid, ", cardBtnInvalidText=", this.cardBtnInvalidText, ", cardBtnDownInvalidText=", this.cardBtnDownInvalidText, ", cardSchema=", this.cardSchema, ", cardExerciseWaitBtnText=", this.cardExerciseWaitBtnText, ", cardExerciseFinishedBtnText=", this.cardExerciseFinishedBtnText, ", cardMasterGroupChatBtnText1=", this.cardMasterGroupChatBtnText1, ", cardMasterGroupChatBtnText2=", this.cardMasterGroupChatBtnText2, ", cardAnswerStartBtnText=", this.cardAnswerStartBtnText, ", cardAnswerAgainBtnText=", this.cardAnswerAgainBtnText, ", cardBtnBgExerciseLight=", this.cardBtnBgExerciseLight, ", cardBtnBgExerciseDark=", this.cardBtnBgExerciseDark, ", cardBtnBgAnswerStartLight=", this.cardBtnBgAnswerStartLight, ", cardBtnBgAnswerStartDark=", this.cardBtnBgAnswerStartDark, ", cardBtnBgAnswerAgainLight=", this.cardBtnBgAnswerAgainLight, ", cardBtnBgAnswerAgainDark=", this.cardBtnBgAnswerAgainDark, ", cardBtnBgAgainLight=", this.cardBtnBgAgainLight, ", cardBtnBgAgainDark=", this.cardBtnBgAgainDark, ", cardCacheTimestamp=", Long.valueOf(this.cardCacheTimestamp), ", enableRequest=", Boolean.valueOf(this.enableRequest), ", alpha=", Float.valueOf(this.alpha), ", alphaLight=", Float.valueOf(this.alphaLight), ", alphaDark=", Float.valueOf(this.alphaDark), ')');
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final float getAlphaDark() {
        return this.alphaDark;
    }

    public final float getAlphaLight() {
        return this.alphaLight;
    }

    public final String getCardAnswerAgainBtnText() {
        return this.cardAnswerAgainBtnText;
    }

    public final String getCardAnswerStartBtnText() {
        return this.cardAnswerStartBtnText;
    }

    public final String getCardBtnBg() {
        return this.cardBtnBg;
    }

    public final String getCardBtnBgAgainDark() {
        return this.cardBtnBgAgainDark;
    }

    public final String getCardBtnBgAgainLight() {
        return this.cardBtnBgAgainLight;
    }

    public final String getCardBtnBgAnswerAgainDark() {
        return this.cardBtnBgAnswerAgainDark;
    }

    public final String getCardBtnBgAnswerAgainLight() {
        return this.cardBtnBgAnswerAgainLight;
    }

    public final String getCardBtnBgAnswerStartDark() {
        return this.cardBtnBgAnswerStartDark;
    }

    public final String getCardBtnBgAnswerStartLight() {
        return this.cardBtnBgAnswerStartLight;
    }

    public final String getCardBtnBgDark() {
        return this.cardBtnBgDark;
    }

    public final String getCardBtnBgExerciseDark() {
        return this.cardBtnBgExerciseDark;
    }

    public final String getCardBtnBgExerciseLight() {
        return this.cardBtnBgExerciseLight;
    }

    public final String getCardBtnBgInvalid() {
        return this.cardBtnBgInvalid;
    }

    public final String getCardBtnDownInvalidText() {
        return this.cardBtnDownInvalidText;
    }

    public final String getCardBtnInvalidText() {
        return this.cardBtnInvalidText;
    }

    public final String getCardBtnText() {
        return this.cardBtnText;
    }

    public final long getCardCacheTimestamp() {
        return this.cardCacheTimestamp;
    }

    public final String getCardContentBg() {
        return this.cardContentBg;
    }

    public final String getCardContentBgDark() {
        return this.cardContentBgDark;
    }

    public final String getCardExerciseFinishedBtnText() {
        return this.cardExerciseFinishedBtnText;
    }

    public final String getCardExerciseWaitBtnText() {
        return this.cardExerciseWaitBtnText;
    }

    public final String getCardMasterGroupChatBtnText1() {
        return this.cardMasterGroupChatBtnText1;
    }

    public final String getCardMasterGroupChatBtnText2() {
        return this.cardMasterGroupChatBtnText2;
    }

    public final String getCardSchema() {
        return this.cardSchema;
    }

    public final String getCardSubTitle() {
        return this.cardSubTitle;
    }

    public final String getCardTitle() {
        return this.cardTitle;
    }

    public final String getDefaultCardIcon() {
        return this.defaultCardIcon;
    }

    public final boolean getEnableRequest() {
        return this.enableRequest;
    }

    public FacialGuessCardData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ImSdkSlowDbOpCostLimitSettings.DEFAULT, true, 0.66f, 1.0f, 0.15f);
    }

    public FacialGuessCardData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, long j, boolean z, float f, float f2, float f3) {
        this.cardContentBg = str;
        this.cardContentBgDark = str2;
        this.defaultCardIcon = str3;
        this.cardTitle = str4;
        this.cardSubTitle = str5;
        this.cardBtnText = str6;
        this.cardBtnBg = str7;
        this.cardBtnBgDark = str8;
        this.cardBtnBgInvalid = str9;
        this.cardBtnInvalidText = str10;
        this.cardBtnDownInvalidText = str11;
        this.cardSchema = str12;
        this.cardExerciseWaitBtnText = str13;
        this.cardExerciseFinishedBtnText = str14;
        this.cardMasterGroupChatBtnText1 = str15;
        this.cardMasterGroupChatBtnText2 = str16;
        this.cardAnswerStartBtnText = str17;
        this.cardAnswerAgainBtnText = str18;
        this.cardBtnBgExerciseLight = str19;
        this.cardBtnBgExerciseDark = str20;
        this.cardBtnBgAnswerStartLight = str21;
        this.cardBtnBgAnswerStartDark = str22;
        this.cardBtnBgAnswerAgainLight = str23;
        this.cardBtnBgAnswerAgainDark = str24;
        this.cardBtnBgAgainLight = str25;
        this.cardBtnBgAgainDark = str26;
        this.cardCacheTimestamp = j;
        this.enableRequest = z;
        this.alpha = f;
        this.alphaLight = f2;
        this.alphaDark = f3;
    }
}
