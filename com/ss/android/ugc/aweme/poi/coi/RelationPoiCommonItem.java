package com.ss.android.ugc.aweme.poi.coi;

import X.C0H86;
import X.C166H;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.model.poi.resp.SimpleAwemeInfo;
import com.bytedance.locallife.model.poi.resp.SimplePoiInfoStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class RelationPoiCommonItem implements Serializable {
    public static final C166H Companion = new Object() { // from class: X.166H
    };

    @SerializedName("ad_info")
    public final ADInfoData adInfo;

    @SerializedName("aweme_info")
    public SimpleAwemeInfo aweme;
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

    public final RelationPoiCommonItem copy(SimplePoiInfoStruct simplePoiInfoStruct, PoiSpuListModuleStruct poiSpuListModuleStruct, SimpleAwemeInfo simpleAwemeInfo, RecommendInformation recommendInformation, RelationInfo relationInfo, Integer num, int i, String str, CoiDisplayInfo coiDisplayInfo, String str2, Boolean bool, ADInfoData aDInfoData, List<String> list, int i2, String dividerDesc, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(dividerDesc, "dividerDesc");
        return new RelationPoiCommonItem(simplePoiInfoStruct, poiSpuListModuleStruct, simpleAwemeInfo, recommendInformation, relationInfo, num, i, str, coiDisplayInfo, str2, bool, aDInfoData, list, i2, dividerDesc, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RelationPoiCommonItem)) {
            return false;
        }
        RelationPoiCommonItem relationPoiCommonItem = (RelationPoiCommonItem) obj;
        return Intrinsics.areEqual(this.poiInfo, relationPoiCommonItem.poiInfo) && Intrinsics.areEqual(this.productInfo, relationPoiCommonItem.productInfo) && Intrinsics.areEqual(this.aweme, relationPoiCommonItem.aweme) && Intrinsics.areEqual(this.recInfo, relationPoiCommonItem.recInfo) && Intrinsics.areEqual(this.relationInfo, relationPoiCommonItem.relationInfo) && Intrinsics.areEqual(this.displayMode, relationPoiCommonItem.displayMode) && this.cardType == relationPoiCommonItem.cardType && Intrinsics.areEqual(this.sortId, relationPoiCommonItem.sortId) && Intrinsics.areEqual(this.displayInfo, relationPoiCommonItem.displayInfo) && Intrinsics.areEqual(this.coiReqId, relationPoiCommonItem.coiReqId) && Intrinsics.areEqual(this.isAd, relationPoiCommonItem.isAd) && Intrinsics.areEqual(this.adInfo, relationPoiCommonItem.adInfo) && Intrinsics.areEqual(this.barrages, relationPoiCommonItem.barrages) && this.itemType == relationPoiCommonItem.itemType && Intrinsics.areEqual(this.dividerDesc, relationPoiCommonItem.dividerDesc) && this.isRecommendCard == relationPoiCommonItem.isRecommendCard && this.needGradientBg == relationPoiCommonItem.needGradientBg;
    }

    public int hashCode() {
        SimplePoiInfoStruct simplePoiInfoStruct = this.poiInfo;
        int iHashCode = (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode()) * 31;
        PoiSpuListModuleStruct poiSpuListModuleStruct = this.productInfo;
        int iHashCode2 = (iHashCode + (poiSpuListModuleStruct == null ? 0 : poiSpuListModuleStruct.hashCode())) * 31;
        SimpleAwemeInfo simpleAwemeInfo = this.aweme;
        int iHashCode3 = (iHashCode2 + (simpleAwemeInfo == null ? 0 : simpleAwemeInfo.hashCode())) * 31;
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
        List<String> list = this.barrages;
        return ((((((((iHashCode11 + (list != null ? list.hashCode() : 0)) * 31) + this.itemType) * 31) + this.dividerDesc.hashCode()) * 31) + (this.isRecommendCard ? 1231 : 1237)) * 31) + (this.needGradientBg ? 1231 : 1237);
    }

    public String toString() {
        return "RelationPoiCommonItem(poiInfo=" + this.poiInfo + ", productInfo=" + this.productInfo + ", aweme=" + this.aweme + ", recInfo=" + this.recInfo + ", relationInfo=" + this.relationInfo + ", displayMode=" + this.displayMode + ", cardType=" + this.cardType + ", sortId=" + this.sortId + ", displayInfo=" + this.displayInfo + ", coiReqId=" + this.coiReqId + ", isAd=" + this.isAd + ", adInfo=" + this.adInfo + ", barrages=" + this.barrages + ", itemType=" + this.itemType + ", dividerDesc=" + this.dividerDesc + ", isRecommendCard=" + this.isRecommendCard + ", needGradientBg=" + this.needGradientBg + ')';
    }

    public enum CardType {
        CARD_TYPE_VIDEO(0),
        CARD_TYPE_IMG(1);

        public final int type;

        public final int getType() {
            return this.type;
        }

        CardType(int i) {
            this.type = i;
        }
    }

    public final ADInfoData getAdInfo() {
        return this.adInfo;
    }

    public final SimpleAwemeInfo getAweme() {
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
        this(null, null, null, null, null, null, CardType.CARD_TYPE_VIDEO.getType(), null, null, null, Boolean.FALSE, null, null, 0, "", false, false);
    }

    public final void setAweme(SimpleAwemeInfo simpleAwemeInfo) {
        this.aweme = simpleAwemeInfo;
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

    public final String getSortId(String str) {
        boolean z;
        String poiId;
        String poiName;
        String str2 = this.sortId;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            SimplePoiInfoStruct simplePoiInfoStruct = this.poiInfo;
            String strLIZ = null;
            if (simplePoiInfoStruct != null) {
                poiId = simplePoiInfoStruct.getPoiId();
            } else {
                poiId = null;
            }
            sb.append(poiId);
            SimplePoiInfoStruct simplePoiInfoStruct2 = this.poiInfo;
            if (simplePoiInfoStruct2 != null) {
                poiName = simplePoiInfoStruct2.getPoiName();
            } else {
                poiName = null;
            }
            sb.append(poiName);
            sb.append(this.cardType);
            sb.append(str);
            sb.append(SystemClock.elapsedRealtimeNanos());
            sb.append(UUID.randomUUID());
            try {
                strLIZ = C0H86.LIZ(StringBuilderCache.release(sb).getBytes());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.md51", "hexdig2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.sortId = strLIZ;
            return "";
        }
        return this.sortId;
    }

    public RelationPoiCommonItem(SimplePoiInfoStruct simplePoiInfoStruct, PoiSpuListModuleStruct poiSpuListModuleStruct, SimpleAwemeInfo simpleAwemeInfo, RecommendInformation recommendInformation, RelationInfo relationInfo, Integer num, int i, String str, CoiDisplayInfo coiDisplayInfo, String str2, Boolean bool, ADInfoData aDInfoData, List<String> list, int i2, String dividerDesc, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(dividerDesc, "dividerDesc");
        this.poiInfo = simplePoiInfoStruct;
        this.productInfo = poiSpuListModuleStruct;
        this.aweme = simpleAwemeInfo;
        this.recInfo = recommendInformation;
        this.relationInfo = relationInfo;
        this.displayMode = num;
        this.cardType = i;
        this.sortId = str;
        this.displayInfo = coiDisplayInfo;
        this.coiReqId = str2;
        this.isAd = bool;
        this.adInfo = aDInfoData;
        this.barrages = list;
        this.itemType = i2;
        this.dividerDesc = dividerDesc;
        this.isRecommendCard = z;
        this.needGradientBg = z2;
    }
}
