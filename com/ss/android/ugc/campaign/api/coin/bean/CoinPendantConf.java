package com.ss.android.ugc.campaign.api.coin.bean;

import X.C964640b6J;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantConf {

    @SerializedName("amount")
    public final CoinPendantConfAmount amount;

    @SerializedName("amount_detail")
    public final List<Object> amountDetail;

    @SerializedName("android_slide_config_boolean")
    public final boolean androidSlideConfigBoolean;

    @SerializedName("animation_type")
    public Integer animationType;

    @SerializedName("assistant_guide")
    public final C964640b6J assistantGuide;

    @SerializedName("bottom_area")
    public final CoinPendantConfBottomArea bottomArea;

    @SerializedName("bubble")
    public CoinPendantConfBubble bubble;

    @SerializedName("center_lottie")
    public CoinPendantConfCenterLottie centerLottie;

    @SerializedName("center_picture")
    public final CoinPendantConfCenterPicture centerPicture;

    @SerializedName("center_text")
    public final CoinPendantCenterText centerText;

    @SerializedName("count_down_task")
    public CoinCountDownTask countDownTask;

    @SerializedName("count_video_task")
    public final CoinCountVideoTask countVideoTask;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("guide_type")
    public final String guideType;

    @SerializedName("log_extra")
    public Map<String, ? extends Object> logExtra;

    @SerializedName("next_action")
    public CoinPendantConfNextAction nextAction;

    @SerializedName("not_show_done_pre_loading")
    public final boolean notShowPreloading;

    @SerializedName("pendant_capsule")
    public CoinPendantCapsule pendantCapsule;

    @SerializedName("pendant_common_capsule")
    public final CoinPendantCapsule pendantCommonCapsule;

    @SerializedName("pendant_schema")
    public final String pendantSchema;

    @SerializedName("questionnaire")
    public final Questionnaire questionnaire;

    @SerializedName("android_guide_trigger_type")
    public String triggerType;

    @SerializedName("unique_key")
    public final String uniqueKey;

    public final CoinPendantConf copy(Integer num, CoinPendantConfCenterPicture coinPendantConfCenterPicture, CoinPendantConfCenterLottie coinPendantConfCenterLottie, CoinPendantConfBubble coinPendantConfBubble, CoinPendantConfAmount coinPendantConfAmount, List<Object> list, CoinPendantCenterText coinPendantCenterText, CoinPendantConfNextAction coinPendantConfNextAction, CoinPendantConfBottomArea coinPendantConfBottomArea, CoinCountVideoTask coinCountVideoTask, CoinCountDownTask coinCountDownTask, CoinPendantCapsule coinPendantCapsule, CoinPendantCapsule coinPendantCapsule2, boolean z, Questionnaire questionnaire, String str, Map<String, ? extends Object> map, String str2, String str3, C964640b6J c964640b6J, String str4, boolean z2, String str5) {
        return new CoinPendantConf(num, coinPendantConfCenterPicture, coinPendantConfCenterLottie, coinPendantConfBubble, coinPendantConfAmount, list, coinPendantCenterText, coinPendantConfNextAction, coinPendantConfBottomArea, coinCountVideoTask, coinCountDownTask, coinPendantCapsule, coinPendantCapsule2, z, questionnaire, str, map, str2, str3, c964640b6J, str4, z2, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantConf)) {
            return false;
        }
        CoinPendantConf coinPendantConf = (CoinPendantConf) obj;
        return Intrinsics.areEqual(this.animationType, coinPendantConf.animationType) && Intrinsics.areEqual(this.centerPicture, coinPendantConf.centerPicture) && Intrinsics.areEqual(this.centerLottie, coinPendantConf.centerLottie) && Intrinsics.areEqual(this.bubble, coinPendantConf.bubble) && Intrinsics.areEqual(this.amount, coinPendantConf.amount) && Intrinsics.areEqual(this.amountDetail, coinPendantConf.amountDetail) && Intrinsics.areEqual(this.centerText, coinPendantConf.centerText) && Intrinsics.areEqual(this.nextAction, coinPendantConf.nextAction) && Intrinsics.areEqual(this.bottomArea, coinPendantConf.bottomArea) && Intrinsics.areEqual(this.countVideoTask, coinPendantConf.countVideoTask) && Intrinsics.areEqual(this.countDownTask, coinPendantConf.countDownTask) && Intrinsics.areEqual(this.pendantCapsule, coinPendantConf.pendantCapsule) && Intrinsics.areEqual(this.pendantCommonCapsule, coinPendantConf.pendantCommonCapsule) && this.notShowPreloading == coinPendantConf.notShowPreloading && Intrinsics.areEqual(this.questionnaire, coinPendantConf.questionnaire) && Intrinsics.areEqual(this.extra, coinPendantConf.extra) && Intrinsics.areEqual(this.logExtra, coinPendantConf.logExtra) && Intrinsics.areEqual(this.guideType, coinPendantConf.guideType) && Intrinsics.areEqual(this.uniqueKey, coinPendantConf.uniqueKey) && Intrinsics.areEqual(this.assistantGuide, coinPendantConf.assistantGuide) && Intrinsics.areEqual(this.pendantSchema, coinPendantConf.pendantSchema) && this.androidSlideConfigBoolean == coinPendantConf.androidSlideConfigBoolean && Intrinsics.areEqual(this.triggerType, coinPendantConf.triggerType);
    }

    public int hashCode() {
        Integer num = this.animationType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        CoinPendantConfCenterPicture coinPendantConfCenterPicture = this.centerPicture;
        int iHashCode2 = (iHashCode + (coinPendantConfCenterPicture == null ? 0 : coinPendantConfCenterPicture.hashCode())) * 31;
        CoinPendantConfCenterLottie coinPendantConfCenterLottie = this.centerLottie;
        int iHashCode3 = (iHashCode2 + (coinPendantConfCenterLottie == null ? 0 : coinPendantConfCenterLottie.hashCode())) * 31;
        CoinPendantConfBubble coinPendantConfBubble = this.bubble;
        int iHashCode4 = (iHashCode3 + (coinPendantConfBubble == null ? 0 : coinPendantConfBubble.hashCode())) * 31;
        CoinPendantConfAmount coinPendantConfAmount = this.amount;
        int iHashCode5 = (iHashCode4 + (coinPendantConfAmount == null ? 0 : coinPendantConfAmount.hashCode())) * 31;
        List<Object> list = this.amountDetail;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        CoinPendantCenterText coinPendantCenterText = this.centerText;
        int iHashCode7 = (iHashCode6 + (coinPendantCenterText == null ? 0 : coinPendantCenterText.hashCode())) * 31;
        CoinPendantConfNextAction coinPendantConfNextAction = this.nextAction;
        int iHashCode8 = (iHashCode7 + (coinPendantConfNextAction == null ? 0 : coinPendantConfNextAction.hashCode())) * 31;
        CoinPendantConfBottomArea coinPendantConfBottomArea = this.bottomArea;
        int iHashCode9 = (iHashCode8 + (coinPendantConfBottomArea == null ? 0 : coinPendantConfBottomArea.hashCode())) * 31;
        CoinCountVideoTask coinCountVideoTask = this.countVideoTask;
        int iHashCode10 = (iHashCode9 + (coinCountVideoTask == null ? 0 : coinCountVideoTask.hashCode())) * 31;
        CoinCountDownTask coinCountDownTask = this.countDownTask;
        int iHashCode11 = (iHashCode10 + (coinCountDownTask == null ? 0 : coinCountDownTask.hashCode())) * 31;
        CoinPendantCapsule coinPendantCapsule = this.pendantCapsule;
        int iHashCode12 = (iHashCode11 + (coinPendantCapsule == null ? 0 : coinPendantCapsule.hashCode())) * 31;
        CoinPendantCapsule coinPendantCapsule2 = this.pendantCommonCapsule;
        int iHashCode13 = (((iHashCode12 + (coinPendantCapsule2 == null ? 0 : coinPendantCapsule2.hashCode())) * 31) + (this.notShowPreloading ? 1231 : 1237)) * 31;
        Questionnaire questionnaire = this.questionnaire;
        int iHashCode14 = (iHashCode13 + (questionnaire == null ? 0 : questionnaire.hashCode())) * 31;
        String str = this.extra;
        int iHashCode15 = (iHashCode14 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, ? extends Object> map = this.logExtra;
        int iHashCode16 = (iHashCode15 + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.guideType;
        int iHashCode17 = (iHashCode16 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uniqueKey;
        int iHashCode18 = (iHashCode17 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C964640b6J c964640b6J = this.assistantGuide;
        int iHashCode19 = (iHashCode18 + (c964640b6J == null ? 0 : c964640b6J.hashCode())) * 31;
        String str4 = this.pendantSchema;
        int iHashCode20 = (((iHashCode19 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.androidSlideConfigBoolean ? 1231 : 1237)) * 31;
        String str5 = this.triggerType;
        return iHashCode20 + (str5 != null ? str5.hashCode() : 0);
    }

    public final CoinPendantConfAmount getAmount() {
        return this.amount;
    }

    public final List<Object> getAmountDetail() {
        return this.amountDetail;
    }

    public final boolean getAndroidSlideConfigBoolean() {
        return this.androidSlideConfigBoolean;
    }

    public final Integer getAnimationType() {
        return this.animationType;
    }

    public final C964640b6J getAssistantGuide() {
        return this.assistantGuide;
    }

    public final CoinPendantConfBottomArea getBottomArea() {
        return this.bottomArea;
    }

    public final CoinPendantConfBubble getBubble() {
        return this.bubble;
    }

    public final CoinPendantConfCenterLottie getCenterLottie() {
        return this.centerLottie;
    }

    public final CoinPendantConfCenterPicture getCenterPicture() {
        return this.centerPicture;
    }

    public final CoinPendantCenterText getCenterText() {
        return this.centerText;
    }

    public final CoinCountDownTask getCountDownTask() {
        return this.countDownTask;
    }

    public final CoinCountVideoTask getCountVideoTask() {
        return this.countVideoTask;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getGuideType() {
        return this.guideType;
    }

    public final Map<String, Object> getLogExtra() {
        return this.logExtra;
    }

    public final CoinPendantConfNextAction getNextAction() {
        return this.nextAction;
    }

    public final boolean getNotShowPreloading() {
        return this.notShowPreloading;
    }

    public final CoinPendantCapsule getPendantCapsule() {
        return this.pendantCapsule;
    }

    public final CoinPendantCapsule getPendantCommonCapsule() {
        return this.pendantCommonCapsule;
    }

    public final String getPendantSchema() {
        return this.pendantSchema;
    }

    public final Questionnaire getQuestionnaire() {
        return this.questionnaire;
    }

    public final String getTriggerType() {
        return this.triggerType;
    }

    public final String getUniqueKey() {
        return this.uniqueKey;
    }

    public CoinPendantConf() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, "");
    }

    public String toString() {
        try {
            String json = new Gson().toJson(this);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.api.coi.be.coi20", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("CoinPendantConf", "toString e:" + th);
            return "";
        }
    }

    public final void setAnimationType(Integer num) {
        this.animationType = num;
    }

    public final void setBubble(CoinPendantConfBubble coinPendantConfBubble) {
        this.bubble = coinPendantConfBubble;
    }

    public final void setCenterLottie(CoinPendantConfCenterLottie coinPendantConfCenterLottie) {
        this.centerLottie = coinPendantConfCenterLottie;
    }

    public final void setCountDownTask(CoinCountDownTask coinCountDownTask) {
        this.countDownTask = coinCountDownTask;
    }

    public final void setLogExtra(Map<String, ? extends Object> map) {
        this.logExtra = map;
    }

    public final void setNextAction(CoinPendantConfNextAction coinPendantConfNextAction) {
        this.nextAction = coinPendantConfNextAction;
    }

    public final void setPendantCapsule(CoinPendantCapsule coinPendantCapsule) {
        this.pendantCapsule = coinPendantCapsule;
    }

    public final void setTriggerType(String str) {
        this.triggerType = str;
    }

    public CoinPendantConf(Integer num, CoinPendantConfCenterPicture coinPendantConfCenterPicture, CoinPendantConfCenterLottie coinPendantConfCenterLottie, CoinPendantConfBubble coinPendantConfBubble, CoinPendantConfAmount coinPendantConfAmount, List<Object> list, CoinPendantCenterText coinPendantCenterText, CoinPendantConfNextAction coinPendantConfNextAction, CoinPendantConfBottomArea coinPendantConfBottomArea, CoinCountVideoTask coinCountVideoTask, CoinCountDownTask coinCountDownTask, CoinPendantCapsule coinPendantCapsule, CoinPendantCapsule coinPendantCapsule2, boolean z, Questionnaire questionnaire, String str, Map<String, ? extends Object> map, String str2, String str3, C964640b6J c964640b6J, String str4, boolean z2, String str5) {
        this.animationType = num;
        this.centerPicture = coinPendantConfCenterPicture;
        this.centerLottie = coinPendantConfCenterLottie;
        this.bubble = coinPendantConfBubble;
        this.amount = coinPendantConfAmount;
        this.amountDetail = list;
        this.centerText = coinPendantCenterText;
        this.nextAction = coinPendantConfNextAction;
        this.bottomArea = coinPendantConfBottomArea;
        this.countVideoTask = coinCountVideoTask;
        this.countDownTask = coinCountDownTask;
        this.pendantCapsule = coinPendantCapsule;
        this.pendantCommonCapsule = coinPendantCapsule2;
        this.notShowPreloading = z;
        this.questionnaire = questionnaire;
        this.extra = str;
        this.logExtra = map;
        this.guideType = str2;
        this.uniqueKey = str3;
        this.assistantGuide = c964640b6J;
        this.pendantSchema = str4;
        this.androidSlideConfigBoolean = z2;
        this.triggerType = str5;
    }
}
