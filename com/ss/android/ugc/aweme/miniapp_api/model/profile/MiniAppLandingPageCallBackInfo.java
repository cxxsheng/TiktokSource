package com.ss.android.ugc.aweme.miniapp_api.model.profile;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MiniAppLandingPageCallBackInfo {

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("card_id")
    public String cardId;

    @SerializedName("card_type")
    public String cardType;

    @SerializedName("extra_data")
    public String extraData;

    @SerializedName("is_clicked")
    public Boolean isClicked;

    @SerializedName("is_showed")
    public Boolean isShowed;

    @SerializedName("undertake")
    public Boolean underTake;

    public MiniAppLandingPageCallBackInfo() {
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getExtraData() {
        return this.extraData;
    }

    public final Boolean getUnderTake() {
        return this.underTake;
    }

    public final Boolean isClicked() {
        return this.isClicked;
    }

    public final Boolean isShowed() {
        return this.isShowed;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setCardType(String str) {
        this.cardType = str;
    }

    public final void setClicked(Boolean bool) {
        this.isClicked = bool;
    }

    public final void setExtraData(String str) {
        this.extraData = str;
    }

    public final void setShowed(Boolean bool) {
        this.isShowed = bool;
    }

    public final void setUnderTake(Boolean bool) {
        this.underTake = bool;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniAppLandingPageCallBackInfo(String cardId, boolean z, String appId, boolean z2, boolean z3, String cardType, String extraData) {
        this();
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        this.cardId = cardId;
        this.underTake = Boolean.valueOf(z);
        this.appId = appId;
        this.isShowed = Boolean.valueOf(z2);
        this.isClicked = Boolean.valueOf(z3);
        this.cardType = cardType;
        this.extraData = extraData;
    }
}
