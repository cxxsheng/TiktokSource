package com.ss.android.ugc.aweme.poi.coi.model;

import X.AnonymousClass1668;
import X.C10W6;
import X.C166I;
import android.os.SystemClock;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.io.Serializable;
import java.util.List;
import java.util.UUID;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class RelationPoiCommonItem implements Serializable {
    public static final C166I Companion = new Object() { // from class: X.166I
    };

    @SerializedName("ad_info")
    public final ADInfoData adInfo;

    @SerializedName("aweme_info")
    public Aweme aweme;
    public final List<String> barrages;

    @SerializedName("card_type")
    public final int cardType;

    @SerializedName("coi_req_id")
    public final String coiReqId;

    @SerializedName("coi_display_info")
    public CoiDisplayInfo displayInfo;

    @SerializedName("display_mode")
    public final Integer displayMode;
    public String dividerDesc;

    @SerializedName("feedbacks")
    public final List<AnonymousClass1668> feedbackInfo;

    @SerializedName("is_ad")
    public final Boolean isAd;
    public boolean isRecommendCard;
    public int itemType;
    public boolean needGradientBg;

    @SerializedName("poi_info")
    public final SimplePoiInfoStruct poiInfo;

    @SerializedName("product_info")
    public final PoiSpuListModuleStruct productInfo;

    @SerializedName("rec_info")
    public final RecommendInformation recInfo;

    @SerializedName("relation_info")
    public final RelationInfo relationInfo;

    @SerializedName("sort_id")
    public String sortId;

    public final RelationPoiCommonItem copy(SimplePoiInfoStruct simplePoiInfoStruct, PoiSpuListModuleStruct poiSpuListModuleStruct, Aweme aweme, RecommendInformation recommendInformation, RelationInfo relationInfo, Integer num, int i, String str, CoiDisplayInfo coiDisplayInfo, String str2, Boolean bool, ADInfoData aDInfoData, List<AnonymousClass1668> list, List<String> list2, int i2, String dividerDesc, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(dividerDesc, "dividerDesc");
        return new RelationPoiCommonItem(simplePoiInfoStruct, poiSpuListModuleStruct, aweme, recommendInformation, relationInfo, num, i, str, coiDisplayInfo, str2, bool, aDInfoData, list, list2, i2, dividerDesc, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RelationPoiCommonItem)) {
            return false;
        }
        RelationPoiCommonItem relationPoiCommonItem = (RelationPoiCommonItem) obj;
        return Intrinsics.areEqual(this.poiInfo, relationPoiCommonItem.poiInfo) && Intrinsics.areEqual(this.productInfo, relationPoiCommonItem.productInfo) && Intrinsics.areEqual(this.aweme, relationPoiCommonItem.aweme) && Intrinsics.areEqual(this.recInfo, relationPoiCommonItem.recInfo) && Intrinsics.areEqual(this.relationInfo, relationPoiCommonItem.relationInfo) && Intrinsics.areEqual(this.displayMode, relationPoiCommonItem.displayMode) && this.cardType == relationPoiCommonItem.cardType && Intrinsics.areEqual(this.sortId, relationPoiCommonItem.sortId) && Intrinsics.areEqual(this.displayInfo, relationPoiCommonItem.displayInfo) && Intrinsics.areEqual(this.coiReqId, relationPoiCommonItem.coiReqId) && Intrinsics.areEqual(this.isAd, relationPoiCommonItem.isAd) && Intrinsics.areEqual(this.adInfo, relationPoiCommonItem.adInfo) && Intrinsics.areEqual(this.feedbackInfo, relationPoiCommonItem.feedbackInfo) && Intrinsics.areEqual(this.barrages, relationPoiCommonItem.barrages) && this.itemType == relationPoiCommonItem.itemType && Intrinsics.areEqual(this.dividerDesc, relationPoiCommonItem.dividerDesc) && this.isRecommendCard == relationPoiCommonItem.isRecommendCard && this.needGradientBg == relationPoiCommonItem.needGradientBg;
    }

    public int hashCode() {
        SimplePoiInfoStruct simplePoiInfoStruct = this.poiInfo;
        int iHashCode = (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode()) * 31;
        PoiSpuListModuleStruct poiSpuListModuleStruct = this.productInfo;
        int iHashCode2 = (iHashCode + (poiSpuListModuleStruct == null ? 0 : poiSpuListModuleStruct.hashCode())) * 31;
        Aweme aweme = this.aweme;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        RecommendInformation recommendInformation = this.recInfo;
        int iHashCode4 = (iHashCode3 + (recommendInformation == null ? 0 : recommendInformation.hashCode())) * 31;
        RelationInfo relationInfo = this.relationInfo;
        int iHashCode5 = (iHashCode4 + (relationInfo == null ? 0 : relationInfo.hashCode())) * 31;
        Integer num = this.displayMode;
        int iHashCode6 = (((iHashCode5 + (num == null ? 0 : num.hashCode())) * 31) + this.cardType) * 31;
        String str = this.sortId;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        CoiDisplayInfo coiDisplayInfo = this.displayInfo;
        int iHashCode8 = (iHashCode7 + (coiDisplayInfo == null ? 0 : coiDisplayInfo.hashCode())) * 31;
        String str2 = this.coiReqId;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isAd;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        ADInfoData aDInfoData = this.adInfo;
        int iHashCode11 = (iHashCode10 + (aDInfoData == null ? 0 : aDInfoData.hashCode())) * 31;
        List<AnonymousClass1668> list = this.feedbackInfo;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.barrages;
        return ((((((((iHashCode12 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.itemType) * 31) + this.dividerDesc.hashCode()) * 31) + (this.isRecommendCard ? 1231 : 1237)) * 31) + (this.needGradientBg ? 1231 : 1237);
    }

    public String toString() {
        return "RelationPoiCommonItem(poiInfo=" + this.poiInfo + ", productInfo=" + this.productInfo + ", aweme=" + this.aweme + ", recInfo=" + this.recInfo + ", relationInfo=" + this.relationInfo + ", displayMode=" + this.displayMode + ", cardType=" + this.cardType + ", sortId=" + this.sortId + ", displayInfo=" + this.displayInfo + ", coiReqId=" + this.coiReqId + ", isAd=" + this.isAd + ", adInfo=" + this.adInfo + ", feedbackInfo=" + this.feedbackInfo + ", barrages=" + this.barrages + ", itemType=" + this.itemType + ", dividerDesc=" + this.dividerDesc + ", isRecommendCard=" + this.isRecommendCard + ", needGradientBg=" + this.needGradientBg + ')';
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CardType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CardType[] $VALUES;
        public static final CardType CARD_TYPE_IMG;
        public static final CardType CARD_TYPE_VIDEO;
        public final int type;

        public static EnumEntries<CardType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static CardType[] values() {
            return (CardType[]) $VALUES.clone();
        }

        static {
            CardType cardType = new CardType("CARD_TYPE_VIDEO", 0, 0);
            CARD_TYPE_VIDEO = cardType;
            CardType cardType2 = new CardType("CARD_TYPE_IMG", 1, 1);
            CARD_TYPE_IMG = cardType2;
            CardType[] cardTypeArr = {cardType, cardType2};
            $VALUES = cardTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cardTypeArr);
        }

        public static CardType valueOf(String str) {
            return (CardType) Enum.valueOf(CardType.class, str);
        }

        public CardType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public final ADInfoData getAdInfo() {
        return this.adInfo;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final List<String> getBarrages() {
        return this.barrages;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final String getCoiReqId() {
        return this.coiReqId;
    }

    public final CoiDisplayInfo getDisplayInfo() {
        return this.displayInfo;
    }

    public final Integer getDisplayMode() {
        return this.displayMode;
    }

    public final String getDividerDesc() {
        return this.dividerDesc;
    }

    public final List<AnonymousClass1668> getFeedbackInfo() {
        return this.feedbackInfo;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final boolean getNeedGradientBg() {
        return this.needGradientBg;
    }

    public final SimplePoiInfoStruct getPoiInfo() {
        return this.poiInfo;
    }

    public final PoiSpuListModuleStruct getProductInfo() {
        return this.productInfo;
    }

    public final RecommendInformation getRecInfo() {
        return this.recInfo;
    }

    public final RelationInfo getRelationInfo() {
        return this.relationInfo;
    }

    public final Boolean isAd() {
        return this.isAd;
    }

    public final boolean isRecommendCard() {
        return this.isRecommendCard;
    }

    public RelationPoiCommonItem() {
        this(null, null, null, null, null, null, CardType.CARD_TYPE_VIDEO.getType(), null, null, null, Boolean.FALSE, null, null, null, 0, "", false, false);
    }

    public final String getSortId() {
        String poiId;
        String str = this.sortId;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            return this.sortId;
        }
        StringBuilder sb = StringBuilderCache.get();
        SimplePoiInfoStruct simplePoiInfoStruct = this.poiInfo;
        String poiName = null;
        if (simplePoiInfoStruct != null) {
            poiId = simplePoiInfoStruct.getPoiId();
        } else {
            poiId = null;
        }
        sb.append(poiId);
        SimplePoiInfoStruct simplePoiInfoStruct2 = this.poiInfo;
        if (simplePoiInfoStruct2 != null) {
            poiName = simplePoiInfoStruct2.getPoiName();
        }
        sb.append(poiName);
        sb.append(this.cardType);
        sb.append(DeviceidManager.INSTANCE.tryGetDeviceId());
        sb.append(C10W6.LJII(C10W6.LIZJ()));
        sb.append(SystemClock.elapsedRealtimeNanos());
        sb.append(UUID.randomUUID());
        String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
        this.sortId = strHexDigest;
        return strHexDigest;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setDisplayInfo(CoiDisplayInfo coiDisplayInfo) {
        this.displayInfo = coiDisplayInfo;
    }

    public final void setItemType(int i) {
        this.itemType = i;
    }

    public final void setNeedGradientBg(boolean z) {
        this.needGradientBg = z;
    }

    public final void setRecommendCard(boolean z) {
        this.isRecommendCard = z;
    }

    public final void setDividerDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dividerDesc = str;
    }

    public RelationPoiCommonItem(SimplePoiInfoStruct simplePoiInfoStruct, PoiSpuListModuleStruct poiSpuListModuleStruct, Aweme aweme, RecommendInformation recommendInformation, RelationInfo relationInfo, Integer num, int i, String str, CoiDisplayInfo coiDisplayInfo, String str2, Boolean bool, ADInfoData aDInfoData, List<AnonymousClass1668> list, List<String> list2, int i2, String dividerDesc, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(dividerDesc, "dividerDesc");
        this.poiInfo = simplePoiInfoStruct;
        this.productInfo = poiSpuListModuleStruct;
        this.aweme = aweme;
        this.recInfo = recommendInformation;
        this.relationInfo = relationInfo;
        this.displayMode = num;
        this.cardType = i;
        this.sortId = str;
        this.displayInfo = coiDisplayInfo;
        this.coiReqId = str2;
        this.isAd = bool;
        this.adInfo = aDInfoData;
        this.feedbackInfo = list;
        this.barrages = list2;
        this.itemType = i2;
        this.dividerDesc = dividerDesc;
        this.isRecommendCard = z;
        this.needGradientBg = z2;
    }
}
