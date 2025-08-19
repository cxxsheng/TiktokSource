package com.bytedance.android.shopping.api.anchorv3;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECLogExtraData implements Serializable {
    public String adType;
    public final String baseVerifiedCategory;
    public final String eComEntranceForm;
    public String ecomShareTrackParams;
    public final String enterFrom;
    public final String enterMethod;
    public final String inflowRecommendType;
    public final String labelNameFromLive;
    public final String labelNameLive;
    public String moduleLabel;
    public String productSourcePage;
    public final String recommendInfo;
    public final String requestId;
    public final String shareGroupInfo;
    public final String threeDLogData;
    public final String transitionTrackerData;
    public final String v3EventsAdditions;
    public final String whichAccount;

    public final String getAdType() {
        return this.adType;
    }

    public final String getBaseVerifiedCategory() {
        return this.baseVerifiedCategory;
    }

    public final String getEComEntranceForm() {
        return this.eComEntranceForm;
    }

    public final String getEcomShareTrackParams() {
        return this.ecomShareTrackParams;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getInflowRecommendType() {
        return this.inflowRecommendType;
    }

    public final String getLabelNameFromLive() {
        return this.labelNameFromLive;
    }

    public final String getLabelNameLive() {
        return this.labelNameLive;
    }

    public final String getModuleLabel() {
        return this.moduleLabel;
    }

    public final String getProductSourcePage() {
        return this.productSourcePage;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getShareGroupInfo() {
        return this.shareGroupInfo;
    }

    public final String getThreeDLogData() {
        return this.threeDLogData;
    }

    public final String getTransitionTrackerData() {
        return this.transitionTrackerData;
    }

    public final String getV3EventsAdditions() {
        return this.v3EventsAdditions;
    }

    public final String getWhichAccount() {
        return this.whichAccount;
    }

    public ECLogExtraData() {
        this("", "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAdType(String str) {
        this.adType = str;
    }

    public final void setEcomShareTrackParams(String str) {
        this.ecomShareTrackParams = str;
    }

    public final void setModuleLabel(String str) {
        this.moduleLabel = str;
    }

    public final void setProductSourcePage(String str) {
        this.productSourcePage = str;
    }

    public ECLogExtraData(String enterFrom, String enterMethod, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.enterFrom = enterFrom;
        this.enterMethod = enterMethod;
        this.eComEntranceForm = str;
        this.v3EventsAdditions = str2;
        this.whichAccount = str3;
        this.recommendInfo = str4;
        this.requestId = str5;
        this.productSourcePage = str6;
        this.moduleLabel = str7;
        this.labelNameFromLive = str8;
        this.baseVerifiedCategory = str9;
        this.labelNameLive = str10;
        this.transitionTrackerData = str11;
        this.threeDLogData = str12;
        this.inflowRecommendType = str13;
        this.adType = str14;
        this.ecomShareTrackParams = str15;
        this.shareGroupInfo = str16;
    }
}
