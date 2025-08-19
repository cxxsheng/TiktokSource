package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.fragment;

import O.O;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ECShoppingGuideFragmentParams implements Serializable {
    public final String backgroundImage;

    @SerializedName("btm")
    public String btm;

    @SerializedName("disableLoadHistoryData")
    public final boolean disableLoadHistoryData;
    public final String enterBotMethod;
    public final String enterFrom;
    public final String enterFromSecond;
    public final String iconImage;
    public final String monitorKey;
    public final String previousPage;
    public final String queryExtra;
    public final String queryId;
    public final String queryText;
    public final boolean requestBizDynamicData;

    @SerializedName("showSwitchBtn")
    public boolean showSwitchBtn;

    @SerializedName("sourceBtmToken")
    public String sourceBtmToken;
    public final String tracker;

    public final ECShoppingGuideFragmentParams copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String monitorKey, boolean z, boolean z2, boolean z3, String str11, String str12) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        return new ECShoppingGuideFragmentParams(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, monitorKey, z, z2, z3, str11, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECShoppingGuideFragmentParams)) {
            return false;
        }
        ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams = (ECShoppingGuideFragmentParams) obj;
        return Intrinsics.areEqual(this.enterFrom, eCShoppingGuideFragmentParams.enterFrom) && Intrinsics.areEqual(this.previousPage, eCShoppingGuideFragmentParams.previousPage) && Intrinsics.areEqual(this.enterBotMethod, eCShoppingGuideFragmentParams.enterBotMethod) && Intrinsics.areEqual(this.enterFromSecond, eCShoppingGuideFragmentParams.enterFromSecond) && Intrinsics.areEqual(this.tracker, eCShoppingGuideFragmentParams.tracker) && Intrinsics.areEqual(this.queryText, eCShoppingGuideFragmentParams.queryText) && Intrinsics.areEqual(this.queryId, eCShoppingGuideFragmentParams.queryId) && Intrinsics.areEqual(this.backgroundImage, eCShoppingGuideFragmentParams.backgroundImage) && Intrinsics.areEqual(this.iconImage, eCShoppingGuideFragmentParams.iconImage) && Intrinsics.areEqual(this.queryExtra, eCShoppingGuideFragmentParams.queryExtra) && Intrinsics.areEqual(this.monitorKey, eCShoppingGuideFragmentParams.monitorKey) && this.requestBizDynamicData == eCShoppingGuideFragmentParams.requestBizDynamicData && this.disableLoadHistoryData == eCShoppingGuideFragmentParams.disableLoadHistoryData && this.showSwitchBtn == eCShoppingGuideFragmentParams.showSwitchBtn && Intrinsics.areEqual(this.btm, eCShoppingGuideFragmentParams.btm) && Intrinsics.areEqual(this.sourceBtmToken, eCShoppingGuideFragmentParams.sourceBtmToken);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.previousPage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterBotMethod;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.enterFromSecond;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tracker;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.queryText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.queryId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.backgroundImage;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.iconImage;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.queryExtra;
        int iHashCode10 = (((((((((iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.monitorKey.hashCode()) * 31) + (this.requestBizDynamicData ? 1231 : 1237)) * 31) + (this.disableLoadHistoryData ? 1231 : 1237)) * 31) + (this.showSwitchBtn ? 1231 : 1237)) * 31;
        String str11 = this.btm;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.sourceBtmToken;
        return iHashCode11 + (str12 != null ? str12.hashCode() : 0);
    }

    public String toString() {
        return O.C("ECShoppingGuideFragmentParams(enterFrom=", this.enterFrom, ", previousPage=", this.previousPage, ", enterBotMethod=", this.enterBotMethod, ", enterFromSecond=", this.enterFromSecond, ", tracker=", this.tracker, ", queryText=", this.queryText, ", queryId=", this.queryId, ", backgroundImage=", this.backgroundImage, ", iconImage=", this.iconImage, ", queryExtra=", this.queryExtra, ", monitorKey=", this.monitorKey, ", requestBizDynamicData=", Boolean.valueOf(this.requestBizDynamicData), ", disableLoadHistoryData=", Boolean.valueOf(this.disableLoadHistoryData), ", showSwitchBtn=", Boolean.valueOf(this.showSwitchBtn), ", btm=", this.btm, ", sourceBtmToken=", this.sourceBtmToken, ')');
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getBtm() {
        return this.btm;
    }

    public final boolean getDisableLoadHistoryData() {
        return this.disableLoadHistoryData;
    }

    public final String getEnterBotMethod() {
        return this.enterBotMethod;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromSecond() {
        return this.enterFromSecond;
    }

    public final String getIconImage() {
        return this.iconImage;
    }

    public final String getMonitorKey() {
        return this.monitorKey;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getQueryExtra() {
        return this.queryExtra;
    }

    public final String getQueryId() {
        return this.queryId;
    }

    public final String getQueryText() {
        return this.queryText;
    }

    public final boolean getRequestBizDynamicData() {
        return this.requestBizDynamicData;
    }

    public final boolean getShowSwitchBtn() {
        return this.showSwitchBtn;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final String getTracker() {
        return this.tracker;
    }

    public final void setBtm(String str) {
        this.btm = str;
    }

    public final void setShowSwitchBtn(boolean z) {
        this.showSwitchBtn = z;
    }

    public final void setSourceBtmToken(String str) {
        this.sourceBtmToken = str;
    }

    public ECShoppingGuideFragmentParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String monitorKey, boolean z, boolean z2, boolean z3, String str11, String str12) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        this.enterFrom = str;
        this.previousPage = str2;
        this.enterBotMethod = str3;
        this.enterFromSecond = str4;
        this.tracker = str5;
        this.queryText = str6;
        this.queryId = str7;
        this.backgroundImage = str8;
        this.iconImage = str9;
        this.queryExtra = str10;
        this.monitorKey = monitorKey;
        this.requestBizDynamicData = z;
        this.disableLoadHistoryData = z2;
        this.showSwitchBtn = z3;
        this.btm = str11;
        this.sourceBtmToken = str12;
    }
}
