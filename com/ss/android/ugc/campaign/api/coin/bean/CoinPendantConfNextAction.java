package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantConfNextAction {

    @SerializedName("action_type")
    public final Integer actionType;

    @SerializedName("bubble")
    public final CoinPendantConfBubble bubble;

    @SerializedName("center_lottie")
    public CoinPendantConfCenterLottie centerLottie;

    @SerializedName("center_picture")
    public final CoinPendantConfCenterPicture centerPicture;

    @SerializedName("center_text")
    public final CoinPendantCenterText centerText;

    @SerializedName("dialog_schema")
    public final String dialogSchema;

    @SerializedName("log_extra")
    public final Map<String, Object> logExtra;

    public final CoinPendantConfNextAction copy(Integer num, CoinPendantConfBubble coinPendantConfBubble, String str, CoinPendantCenterText coinPendantCenterText, Map<String, ? extends Object> map, CoinPendantConfCenterPicture coinPendantConfCenterPicture, CoinPendantConfCenterLottie coinPendantConfCenterLottie) {
        return new CoinPendantConfNextAction(num, coinPendantConfBubble, str, coinPendantCenterText, map, coinPendantConfCenterPicture, coinPendantConfCenterLottie);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantConfNextAction)) {
            return false;
        }
        CoinPendantConfNextAction coinPendantConfNextAction = (CoinPendantConfNextAction) obj;
        return Intrinsics.areEqual(this.actionType, coinPendantConfNextAction.actionType) && Intrinsics.areEqual(this.bubble, coinPendantConfNextAction.bubble) && Intrinsics.areEqual(this.dialogSchema, coinPendantConfNextAction.dialogSchema) && Intrinsics.areEqual(this.centerText, coinPendantConfNextAction.centerText) && Intrinsics.areEqual(this.logExtra, coinPendantConfNextAction.logExtra) && Intrinsics.areEqual(this.centerPicture, coinPendantConfNextAction.centerPicture) && Intrinsics.areEqual(this.centerLottie, coinPendantConfNextAction.centerLottie);
    }

    public int hashCode() {
        Integer num = this.actionType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        CoinPendantConfBubble coinPendantConfBubble = this.bubble;
        int iHashCode2 = (iHashCode + (coinPendantConfBubble == null ? 0 : coinPendantConfBubble.hashCode())) * 31;
        String str = this.dialogSchema;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        CoinPendantCenterText coinPendantCenterText = this.centerText;
        int iHashCode4 = (iHashCode3 + (coinPendantCenterText == null ? 0 : coinPendantCenterText.hashCode())) * 31;
        Map<String, Object> map = this.logExtra;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        CoinPendantConfCenterPicture coinPendantConfCenterPicture = this.centerPicture;
        int iHashCode6 = (iHashCode5 + (coinPendantConfCenterPicture == null ? 0 : coinPendantConfCenterPicture.hashCode())) * 31;
        CoinPendantConfCenterLottie coinPendantConfCenterLottie = this.centerLottie;
        return iHashCode6 + (coinPendantConfCenterLottie != null ? coinPendantConfCenterLottie.hashCode() : 0);
    }

    public final Integer getActionType() {
        return this.actionType;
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

    public final String getDialogSchema() {
        return this.dialogSchema;
    }

    public final Map<String, Object> getLogExtra() {
        return this.logExtra;
    }

    public CoinPendantConfNextAction() {
        this(null, null, null, null, null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantConfNextAction(actionType=");
        sb.append(this.actionType);
        sb.append(", bubble=");
        sb.append(this.bubble);
        sb.append(", dialogSchema=");
        sb.append(this.dialogSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCenterLottie(CoinPendantConfCenterLottie coinPendantConfCenterLottie) {
        this.centerLottie = coinPendantConfCenterLottie;
    }

    public CoinPendantConfNextAction(Integer num, CoinPendantConfBubble coinPendantConfBubble, String str, CoinPendantCenterText coinPendantCenterText, Map<String, ? extends Object> map, CoinPendantConfCenterPicture coinPendantConfCenterPicture, CoinPendantConfCenterLottie coinPendantConfCenterLottie) {
        this.actionType = num;
        this.bubble = coinPendantConfBubble;
        this.dialogSchema = str;
        this.centerText = coinPendantCenterText;
        this.logExtra = map;
        this.centerPicture = coinPendantConfCenterPicture;
        this.centerLottie = coinPendantConfCenterLottie;
    }
}
