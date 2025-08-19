package com.ss.android.ugc.aweme.flashmob.detail;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobDetailCommonData implements Serializable {
    public final String activityFeedJson;
    public final String activityMobJson;
    public final String activityVideoType;
    public final String aid;
    public final String authorUid;
    public final Integer awemeType;
    public final Boolean backgroundDimEnable;
    public final Integer configRightButtonIconDrawableRes;
    public final String configRightButtonIconUrl;
    public final String configRightButtonSchema;
    public final String configRightButtonText;
    public final String configTitle;
    public final Long creatorUid;
    public final Integer defaultInsertVideoSource;
    public final Integer detailPageOnlyTitle;
    public final String enterFrom;
    public final String enterMethod;
    public final boolean fromCollectCell;
    public final String groupId;
    public final String id;
    public final boolean isCollected;
    public final boolean isFromPublishCard;
    public final boolean isFullPage;
    public final Boolean isMemeFlash;
    public final boolean isPlaying;
    public final String itemTrendsType;
    public final Long musicId;
    public final Boolean needInsertAweme;
    public final String needInsertAwemeIds;
    public final String relationTag;
    public String shootWay;
    public final String stickerId;
    public final String text;
    public final int type;
    public final Boolean withCollectButton;

    public final FlashMobDetailCommonData copy(String str, String str2, String str3, Integer num, String str4, String str5, int i, Long l, String str6, String str7, boolean z, String str8, String str9, Boolean bool, String str10, Integer num2, Boolean bool2, String str11, Integer num3, Long l2, String str12, String str13, String str14, Boolean bool3, String str15, String str16, String str17, String str18, Integer num4, boolean z2, boolean z3, Boolean bool4, boolean z4, boolean z5, String str19) {
        return new FlashMobDetailCommonData(str, str2, str3, num, str4, str5, i, l, str6, str7, z, str8, str9, bool, str10, num2, bool2, str11, num3, l2, str12, str13, str14, bool3, str15, str16, str17, str18, num4, z2, z3, bool4, z4, z5, str19);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashMobDetailCommonData)) {
            return false;
        }
        FlashMobDetailCommonData flashMobDetailCommonData = (FlashMobDetailCommonData) obj;
        return Intrinsics.areEqual(this.id, flashMobDetailCommonData.id) && Intrinsics.areEqual(this.groupId, flashMobDetailCommonData.groupId) && Intrinsics.areEqual(this.authorUid, flashMobDetailCommonData.authorUid) && Intrinsics.areEqual(this.awemeType, flashMobDetailCommonData.awemeType) && Intrinsics.areEqual(this.relationTag, flashMobDetailCommonData.relationTag) && Intrinsics.areEqual(this.text, flashMobDetailCommonData.text) && this.type == flashMobDetailCommonData.type && Intrinsics.areEqual(this.creatorUid, flashMobDetailCommonData.creatorUid) && Intrinsics.areEqual(this.activityVideoType, flashMobDetailCommonData.activityVideoType) && Intrinsics.areEqual(this.shootWay, flashMobDetailCommonData.shootWay) && this.isFromPublishCard == flashMobDetailCommonData.isFromPublishCard && Intrinsics.areEqual(this.aid, flashMobDetailCommonData.aid) && Intrinsics.areEqual(this.enterFrom, flashMobDetailCommonData.enterFrom) && Intrinsics.areEqual(this.needInsertAweme, flashMobDetailCommonData.needInsertAweme) && Intrinsics.areEqual(this.needInsertAwemeIds, flashMobDetailCommonData.needInsertAwemeIds) && Intrinsics.areEqual(this.defaultInsertVideoSource, flashMobDetailCommonData.defaultInsertVideoSource) && Intrinsics.areEqual(this.isMemeFlash, flashMobDetailCommonData.isMemeFlash) && Intrinsics.areEqual(this.enterMethod, flashMobDetailCommonData.enterMethod) && Intrinsics.areEqual(this.detailPageOnlyTitle, flashMobDetailCommonData.detailPageOnlyTitle) && Intrinsics.areEqual(this.musicId, flashMobDetailCommonData.musicId) && Intrinsics.areEqual(this.stickerId, flashMobDetailCommonData.stickerId) && Intrinsics.areEqual(this.activityMobJson, flashMobDetailCommonData.activityMobJson) && Intrinsics.areEqual(this.activityFeedJson, flashMobDetailCommonData.activityFeedJson) && Intrinsics.areEqual(this.backgroundDimEnable, flashMobDetailCommonData.backgroundDimEnable) && Intrinsics.areEqual(this.configTitle, flashMobDetailCommonData.configTitle) && Intrinsics.areEqual(this.configRightButtonText, flashMobDetailCommonData.configRightButtonText) && Intrinsics.areEqual(this.configRightButtonSchema, flashMobDetailCommonData.configRightButtonSchema) && Intrinsics.areEqual(this.configRightButtonIconUrl, flashMobDetailCommonData.configRightButtonIconUrl) && Intrinsics.areEqual(this.configRightButtonIconDrawableRes, flashMobDetailCommonData.configRightButtonIconDrawableRes) && this.isFullPage == flashMobDetailCommonData.isFullPage && this.isPlaying == flashMobDetailCommonData.isPlaying && Intrinsics.areEqual(this.withCollectButton, flashMobDetailCommonData.withCollectButton) && this.isCollected == flashMobDetailCommonData.isCollected && this.fromCollectCell == flashMobDetailCommonData.fromCollectCell && Intrinsics.areEqual(this.itemTrendsType, flashMobDetailCommonData.itemTrendsType);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.groupId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authorUid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.awemeType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.relationTag;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.text;
        int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.type) * 31;
        Long l = this.creatorUid;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        String str6 = this.activityVideoType;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.shootWay;
        int iHashCode9 = (((iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.isFromPublishCard ? 1231 : 1237)) * 31;
        String str8 = this.aid;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.enterFrom;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.needInsertAweme;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str10 = this.needInsertAwemeIds;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num2 = this.defaultInsertVideoSource;
        int iHashCode14 = (iHashCode13 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.isMemeFlash;
        int iHashCode15 = (iHashCode14 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str11 = this.enterMethod;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num3 = this.detailPageOnlyTitle;
        int iHashCode17 = (iHashCode16 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l2 = this.musicId;
        int iHashCode18 = (iHashCode17 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str12 = this.stickerId;
        int iHashCode19 = (iHashCode18 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.activityMobJson;
        int iHashCode20 = (iHashCode19 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.activityFeedJson;
        int iHashCode21 = (iHashCode20 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Boolean bool3 = this.backgroundDimEnable;
        int iHashCode22 = (iHashCode21 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str15 = this.configTitle;
        int iHashCode23 = (iHashCode22 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.configRightButtonText;
        int iHashCode24 = (iHashCode23 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.configRightButtonSchema;
        int iHashCode25 = (iHashCode24 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.configRightButtonIconUrl;
        int iHashCode26 = (iHashCode25 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Integer num4 = this.configRightButtonIconDrawableRes;
        int iHashCode27 = (((((iHashCode26 + (num4 == null ? 0 : num4.hashCode())) * 31) + (this.isFullPage ? 1231 : 1237)) * 31) + (this.isPlaying ? 1231 : 1237)) * 31;
        Boolean bool4 = this.withCollectButton;
        int iHashCode28 = (((((iHashCode27 + (bool4 == null ? 0 : bool4.hashCode())) * 31) + (this.isCollected ? 1231 : 1237)) * 31) + (this.fromCollectCell ? 1231 : 1237)) * 31;
        String str19 = this.itemTrendsType;
        return iHashCode28 + (str19 != null ? str19.hashCode() : 0);
    }

    public String toString() {
        return "FlashMobDetailCommonData(id=" + this.id + ", groupId=" + this.groupId + ", authorUid=" + this.authorUid + ", awemeType=" + this.awemeType + ", relationTag=" + this.relationTag + ", text=" + this.text + ", type=" + this.type + ", creatorUid=" + this.creatorUid + ", activityVideoType=" + this.activityVideoType + ", shootWay=" + this.shootWay + ", isFromPublishCard=" + this.isFromPublishCard + ", aid=" + this.aid + ", enterFrom=" + this.enterFrom + ", needInsertAweme=" + this.needInsertAweme + ", needInsertAwemeIds=" + this.needInsertAwemeIds + ", defaultInsertVideoSource=" + this.defaultInsertVideoSource + ", isMemeFlash=" + this.isMemeFlash + ", enterMethod=" + this.enterMethod + ", detailPageOnlyTitle=" + this.detailPageOnlyTitle + ", musicId=" + this.musicId + ", stickerId=" + this.stickerId + ", activityMobJson=" + this.activityMobJson + ", activityFeedJson=" + this.activityFeedJson + ", backgroundDimEnable=" + this.backgroundDimEnable + ", configTitle=" + this.configTitle + ", configRightButtonText=" + this.configRightButtonText + ", configRightButtonSchema=" + this.configRightButtonSchema + ", configRightButtonIconUrl=" + this.configRightButtonIconUrl + ", configRightButtonIconDrawableRes=" + this.configRightButtonIconDrawableRes + ", isFullPage=" + this.isFullPage + ", isPlaying=" + this.isPlaying + ", withCollectButton=" + this.withCollectButton + ", isCollected=" + this.isCollected + ", fromCollectCell=" + this.fromCollectCell + ", itemTrendsType=" + this.itemTrendsType + ')';
    }

    public final String getActivityFeedJson() {
        return this.activityFeedJson;
    }

    public final String getActivityMobJson() {
        return this.activityMobJson;
    }

    public final String getActivityVideoType() {
        return this.activityVideoType;
    }

    public final String getAid() {
        return this.aid;
    }

    public final String getAuthorUid() {
        return this.authorUid;
    }

    public final Integer getAwemeType() {
        return this.awemeType;
    }

    public final Boolean getBackgroundDimEnable() {
        return this.backgroundDimEnable;
    }

    public final Integer getConfigRightButtonIconDrawableRes() {
        return this.configRightButtonIconDrawableRes;
    }

    public final String getConfigRightButtonIconUrl() {
        return this.configRightButtonIconUrl;
    }

    public final String getConfigRightButtonSchema() {
        return this.configRightButtonSchema;
    }

    public final String getConfigRightButtonText() {
        return this.configRightButtonText;
    }

    public final String getConfigTitle() {
        return this.configTitle;
    }

    public final Long getCreatorUid() {
        return this.creatorUid;
    }

    public final Integer getDefaultInsertVideoSource() {
        return this.defaultInsertVideoSource;
    }

    public final Integer getDetailPageOnlyTitle() {
        return this.detailPageOnlyTitle;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final boolean getFromCollectCell() {
        return this.fromCollectCell;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getItemTrendsType() {
        return this.itemTrendsType;
    }

    public final Long getMusicId() {
        return this.musicId;
    }

    public final Boolean getNeedInsertAweme() {
        return this.needInsertAweme;
    }

    public final String getNeedInsertAwemeIds() {
        return this.needInsertAwemeIds;
    }

    public final String getRelationTag() {
        return this.relationTag;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public final Boolean getWithCollectButton() {
        return this.withCollectButton;
    }

    public final boolean isCollected() {
        return this.isCollected;
    }

    public final boolean isFromPublishCard() {
        return this.isFromPublishCard;
    }

    public final boolean isFullPage() {
        return this.isFullPage;
    }

    public final Boolean isMemeFlash() {
        return this.isMemeFlash;
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public FlashMobDetailCommonData(String str, String str2, String str3, Integer num, String str4, String str5, int i, Long l, String str6, String str7, boolean z, String str8, String str9, Boolean bool, String str10, Integer num2, Boolean bool2, String str11, Integer num3, Long l2, String str12, String str13, String str14, Boolean bool3, String str15, String str16, String str17, String str18, Integer num4, boolean z2, boolean z3, Boolean bool4, boolean z4, boolean z5, String str19) {
        this.id = str;
        this.groupId = str2;
        this.authorUid = str3;
        this.awemeType = num;
        this.relationTag = str4;
        this.text = str5;
        this.type = i;
        this.creatorUid = l;
        this.activityVideoType = str6;
        this.shootWay = str7;
        this.isFromPublishCard = z;
        this.aid = str8;
        this.enterFrom = str9;
        this.needInsertAweme = bool;
        this.needInsertAwemeIds = str10;
        this.defaultInsertVideoSource = num2;
        this.isMemeFlash = bool2;
        this.enterMethod = str11;
        this.detailPageOnlyTitle = num3;
        this.musicId = l2;
        this.stickerId = str12;
        this.activityMobJson = str13;
        this.activityFeedJson = str14;
        this.backgroundDimEnable = bool3;
        this.configTitle = str15;
        this.configRightButtonText = str16;
        this.configRightButtonSchema = str17;
        this.configRightButtonIconUrl = str18;
        this.configRightButtonIconDrawableRes = num4;
        this.isFullPage = z2;
        this.isPlaying = z3;
        this.withCollectButton = bool4;
        this.isCollected = z4;
        this.fromCollectCell = z5;
        this.itemTrendsType = str19;
    }
}
