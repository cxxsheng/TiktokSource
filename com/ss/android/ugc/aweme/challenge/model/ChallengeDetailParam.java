package com.ss.android.ugc.aweme.challenge.model;

import com.ss.android.ugc.aweme.discover.model.SimpleAdInfo;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeDetailParam implements Serializable {
    public String activityExtraJsonStr;
    public long activityStartTime;
    public int activityVideoType;
    public SimpleAdInfo adInfo;
    public String authorId;
    public String awemeId;
    public int challengeType;
    public String cid;
    public int clickReason;
    public Integer dialogHeightPx;
    public String enterFrom;
    public String enterpriseUid;
    public Map<String, String> extraParams;
    public String fromToken;
    public String fromUgcHashtagBank;
    public Integer fromUgcHashtagPage;
    public boolean isCommerce;
    public boolean isFormat;
    public boolean isFromHashtagSticker;
    public boolean isHashTag;
    public boolean isInDialog;
    public MagicReportData magicReportData;
    public String passThroughExtras;
    public String popUpSchema;
    public boolean popUpSharePanel;
    public String previewId;
    public String previousPage;
    public String processId;
    public int showTabIndex;
    public String structureEnterMethod;

    public final ChallengeDetailParam copy(String str, String str2, String str3, String str4, boolean z, int i, int i2, String str5, int i3, boolean z2, boolean z3, boolean z4, Integer num, String str6, MagicReportData magicReportData, long j, SimpleAdInfo simpleAdInfo, int i4, String str7, String str8, String str9, String str10, String str11, String str12, boolean z5, String str13, Integer num2, boolean z6, Map<String, String> map, String str14) {
        return new ChallengeDetailParam(str, str2, str3, str4, z, i, i2, str5, i3, z2, z3, z4, num, str6, magicReportData, j, simpleAdInfo, i4, str7, str8, str9, str10, str11, str12, z5, str13, num2, z6, map, str14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChallengeDetailParam)) {
            return false;
        }
        ChallengeDetailParam challengeDetailParam = (ChallengeDetailParam) obj;
        return Intrinsics.areEqual(this.cid, challengeDetailParam.cid) && Intrinsics.areEqual(this.awemeId, challengeDetailParam.awemeId) && Intrinsics.areEqual(this.enterFrom, challengeDetailParam.enterFrom) && Intrinsics.areEqual(this.fromToken, challengeDetailParam.fromToken) && this.isHashTag == challengeDetailParam.isHashTag && this.challengeType == challengeDetailParam.challengeType && this.clickReason == challengeDetailParam.clickReason && Intrinsics.areEqual(this.enterpriseUid, challengeDetailParam.enterpriseUid) && this.showTabIndex == challengeDetailParam.showTabIndex && this.isCommerce == challengeDetailParam.isCommerce && this.isFormat == challengeDetailParam.isFormat && this.isInDialog == challengeDetailParam.isInDialog && Intrinsics.areEqual(this.dialogHeightPx, challengeDetailParam.dialogHeightPx) && Intrinsics.areEqual(this.processId, challengeDetailParam.processId) && Intrinsics.areEqual(this.magicReportData, challengeDetailParam.magicReportData) && this.activityStartTime == challengeDetailParam.activityStartTime && Intrinsics.areEqual(this.adInfo, challengeDetailParam.adInfo) && this.activityVideoType == challengeDetailParam.activityVideoType && Intrinsics.areEqual(this.activityExtraJsonStr, challengeDetailParam.activityExtraJsonStr) && Intrinsics.areEqual(this.structureEnterMethod, challengeDetailParam.structureEnterMethod) && Intrinsics.areEqual(this.previousPage, challengeDetailParam.previousPage) && Intrinsics.areEqual(this.authorId, challengeDetailParam.authorId) && Intrinsics.areEqual(this.previewId, challengeDetailParam.previewId) && Intrinsics.areEqual(this.popUpSchema, challengeDetailParam.popUpSchema) && this.popUpSharePanel == challengeDetailParam.popUpSharePanel && Intrinsics.areEqual(this.fromUgcHashtagBank, challengeDetailParam.fromUgcHashtagBank) && Intrinsics.areEqual(this.fromUgcHashtagPage, challengeDetailParam.fromUgcHashtagPage) && this.isFromHashtagSticker == challengeDetailParam.isFromHashtagSticker && Intrinsics.areEqual(this.extraParams, challengeDetailParam.extraParams) && Intrinsics.areEqual(this.passThroughExtras, challengeDetailParam.passThroughExtras);
    }

    public int hashCode() {
        String str = this.cid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.awemeId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterFrom;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fromToken;
        int iHashCode4 = (((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.isHashTag ? 1231 : 1237)) * 31) + this.challengeType) * 31) + this.clickReason) * 31;
        String str5 = this.enterpriseUid;
        int iHashCode5 = (((((((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.showTabIndex) * 31) + (this.isCommerce ? 1231 : 1237)) * 31) + (this.isFormat ? 1231 : 1237)) * 31) + (this.isInDialog ? 1231 : 1237)) * 31;
        Integer num = this.dialogHeightPx;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.processId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        MagicReportData magicReportData = this.magicReportData;
        int iHashCode8 = magicReportData == null ? 0 : magicReportData.hashCode();
        long j = this.activityStartTime;
        int i = (((iHashCode7 + iHashCode8) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        SimpleAdInfo simpleAdInfo = this.adInfo;
        int iHashCode9 = (((i + (simpleAdInfo == null ? 0 : simpleAdInfo.hashCode())) * 31) + this.activityVideoType) * 31;
        String str7 = this.activityExtraJsonStr;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.structureEnterMethod;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.previousPage;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.authorId;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.previewId;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.popUpSchema;
        int iHashCode15 = (((iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31) + (this.popUpSharePanel ? 1231 : 1237)) * 31;
        String str13 = this.fromUgcHashtagBank;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Integer num2 = this.fromUgcHashtagPage;
        int iHashCode17 = (((iHashCode16 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.isFromHashtagSticker ? 1231 : 1237)) * 31;
        Map<String, String> map = this.extraParams;
        int iHashCode18 = (iHashCode17 + (map == null ? 0 : map.hashCode())) * 31;
        String str14 = this.passThroughExtras;
        return iHashCode18 + (str14 != null ? str14.hashCode() : 0);
    }

    public String toString() {
        return "ChallengeDetailParam(cid=" + this.cid + ", awemeId=" + this.awemeId + ", enterFrom=" + this.enterFrom + ", fromToken=" + this.fromToken + ", isHashTag=" + this.isHashTag + ", challengeType=" + this.challengeType + ", clickReason=" + this.clickReason + ", enterpriseUid=" + this.enterpriseUid + ", showTabIndex=" + this.showTabIndex + ", isCommerce=" + this.isCommerce + ", isFormat=" + this.isFormat + ", isInDialog=" + this.isInDialog + ", dialogHeightPx=" + this.dialogHeightPx + ", processId=" + this.processId + ", magicReportData=" + this.magicReportData + ", activityStartTime=" + this.activityStartTime + ", adInfo=" + this.adInfo + ", activityVideoType=" + this.activityVideoType + ", activityExtraJsonStr=" + this.activityExtraJsonStr + ", structureEnterMethod=" + this.structureEnterMethod + ", previousPage=" + this.previousPage + ", authorId=" + this.authorId + ", previewId=" + this.previewId + ", popUpSchema=" + this.popUpSchema + ", popUpSharePanel=" + this.popUpSharePanel + ", fromUgcHashtagBank=" + this.fromUgcHashtagBank + ", fromUgcHashtagPage=" + this.fromUgcHashtagPage + ", isFromHashtagSticker=" + this.isFromHashtagSticker + ", extraParams=" + this.extraParams + ", passThroughExtras=" + this.passThroughExtras + ')';
    }

    public final String getActivityExtraJsonStr() {
        return this.activityExtraJsonStr;
    }

    public final long getActivityStartTime() {
        return this.activityStartTime;
    }

    public final int getActivityVideoType() {
        return this.activityVideoType;
    }

    public final SimpleAdInfo getAdInfo() {
        return this.adInfo;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final int getChallengeType() {
        return this.challengeType;
    }

    public final String getCid() {
        return this.cid;
    }

    public final int getClickReason() {
        return this.clickReason;
    }

    public final Integer getDialogHeightPx() {
        return this.dialogHeightPx;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterpriseUid() {
        return this.enterpriseUid;
    }

    public final Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    public final String getFromToken() {
        return this.fromToken;
    }

    public final String getFromUgcHashtagBank() {
        return this.fromUgcHashtagBank;
    }

    public final Integer getFromUgcHashtagPage() {
        return this.fromUgcHashtagPage;
    }

    public final MagicReportData getMagicReportData() {
        return this.magicReportData;
    }

    public final String getPassThroughExtras() {
        return this.passThroughExtras;
    }

    public final String getPopUpSchema() {
        return this.popUpSchema;
    }

    public final boolean getPopUpSharePanel() {
        return this.popUpSharePanel;
    }

    public final String getPreviewId() {
        return this.previewId;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getProcessId() {
        return this.processId;
    }

    public final int getShowTabIndex() {
        return this.showTabIndex;
    }

    public final String getStructureEnterMethod() {
        return this.structureEnterMethod;
    }

    public final boolean isCommerce() {
        return this.isCommerce;
    }

    public final boolean isFormat() {
        return this.isFormat;
    }

    public final boolean isFromHashtagSticker() {
        return this.isFromHashtagSticker;
    }

    public final boolean isHashTag() {
        return this.isHashTag;
    }

    public final boolean isInDialog() {
        return this.isInDialog;
    }

    public ChallengeDetailParam() {
        this("", "", "", "", false, 0, 0, "", 0, false, false, false, null, "", null, -1L, null, -1, "", "", "", "", null, null, false, null, null, false, null, null);
    }

    public final void setActivityExtraJsonStr(String str) {
        this.activityExtraJsonStr = str;
    }

    public final void setActivityStartTime(long j) {
        this.activityStartTime = j;
    }

    public final void setActivityVideoType(int i) {
        this.activityVideoType = i;
    }

    public final void setAdInfo(SimpleAdInfo simpleAdInfo) {
        this.adInfo = simpleAdInfo;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setChallengeType(int i) {
        this.challengeType = i;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setClickReason(int i) {
        this.clickReason = i;
    }

    public final void setCommerce(boolean z) {
        this.isCommerce = z;
    }

    public final void setDialogHeightPx(Integer num) {
        this.dialogHeightPx = num;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterpriseUid(String str) {
        this.enterpriseUid = str;
    }

    public final void setExtraParams(Map<String, String> map) {
        this.extraParams = map;
    }

    public final void setFormat(boolean z) {
        this.isFormat = z;
    }

    public final void setFromHashtagSticker(boolean z) {
        this.isFromHashtagSticker = z;
    }

    public final void setFromToken(String str) {
        this.fromToken = str;
    }

    public final void setFromUgcHashtagBank(String str) {
        this.fromUgcHashtagBank = str;
    }

    public final void setFromUgcHashtagPage(Integer num) {
        this.fromUgcHashtagPage = num;
    }

    public final void setHashTag(boolean z) {
        this.isHashTag = z;
    }

    public final void setInDialog(boolean z) {
        this.isInDialog = z;
    }

    public final void setMagicReportData(MagicReportData magicReportData) {
        this.magicReportData = magicReportData;
    }

    public final void setPassThroughExtras(String str) {
        this.passThroughExtras = str;
    }

    public final void setPopUpSchema(String str) {
        this.popUpSchema = str;
    }

    public final void setPopUpSharePanel(boolean z) {
        this.popUpSharePanel = z;
    }

    public final void setPreviewId(String str) {
        this.previewId = str;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setProcessId(String str) {
        this.processId = str;
    }

    public final void setShowTabIndex(int i) {
        this.showTabIndex = i;
    }

    public final void setStructureEnterMethod(String str) {
        this.structureEnterMethod = str;
    }

    public ChallengeDetailParam(String str, String str2, String str3, String str4, boolean z, int i, int i2, String str5, int i3, boolean z2, boolean z3, boolean z4, Integer num, String str6, MagicReportData magicReportData, long j, SimpleAdInfo simpleAdInfo, int i4, String str7, String str8, String str9, String str10, String str11, String str12, boolean z5, String str13, Integer num2, boolean z6, Map<String, String> map, String str14) {
        this.cid = str;
        this.awemeId = str2;
        this.enterFrom = str3;
        this.fromToken = str4;
        this.isHashTag = z;
        this.challengeType = i;
        this.clickReason = i2;
        this.enterpriseUid = str5;
        this.showTabIndex = i3;
        this.isCommerce = z2;
        this.isFormat = z3;
        this.isInDialog = z4;
        this.dialogHeightPx = num;
        this.processId = str6;
        this.magicReportData = magicReportData;
        this.activityStartTime = j;
        this.adInfo = simpleAdInfo;
        this.activityVideoType = i4;
        this.activityExtraJsonStr = str7;
        this.structureEnterMethod = str8;
        this.previousPage = str9;
        this.authorId = str10;
        this.previewId = str11;
        this.popUpSchema = str12;
        this.popUpSharePanel = z5;
        this.fromUgcHashtagBank = str13;
        this.fromUgcHashtagPage = num2;
        this.isFromHashtagSticker = z6;
        this.extraParams = map;
        this.passThroughExtras = str14;
    }
}
