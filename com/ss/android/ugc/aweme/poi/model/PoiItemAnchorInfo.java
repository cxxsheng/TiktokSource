package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiItemAnchorInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiItemAnchorInfo> CREATOR = new C445510HSg(PoiItemAnchorInfo.class);

    @SerializedName("anchor_bottom_button")
    public final AnchorAlienationButton alienationBottomBt;

    @SerializedName("anchor_transform")
    public final AnchorAlienationInfo alienationInfo;

    @SerializedName("anchor_button")
    public final AnchorAlienationButton alienationRightBtn;

    @SerializedName("anchor_content_json")
    public final String anchorContentJson;

    @SerializedName("btm_stand_data")
    public final String btmStandData;

    @SerializedName("card_data_expire_time")
    public final Long cardDataExpireTs;

    @SerializedName("card_min_show_time")
    public final Long cardMinShowTime;

    @SerializedName("card_params")
    public final Map<String, String> cardParams;

    @SerializedName("city_poi_landing_page_icon")
    public final com.ss.android.ugc.aweme.share.command.UrlStruct cityPoiLandingIconUrl;

    @SerializedName("exist_relation_poi")
    public final Boolean existRelationPoi;

    @SerializedName("minor_tag_extend_time")
    public final int extendTime;

    @SerializedName("has_mp_spu")
    public final boolean hasMpSpu;

    @SerializedName("intention_open")
    public final List<Integer> intentionOpen;

    @SerializedName("is_commerce_intention")
    public final boolean isCommerceIntention;

    @SerializedName("log_extra")
    public final Map<String, String> logExtra;

    @SerializedName("minor_tags")
    public final List<PoiAnchorContentStruct> minorTags;

    @SerializedName("poi_detail_modal_view")
    public final PoiDetailModalView modalView;

    @SerializedName("need_req_card")
    public final boolean needRequestCard;

    @SerializedName("icon_light")
    public final com.ss.android.ugc.aweme.share.command.UrlStruct poiIconLightUrl;

    @SerializedName("icon")
    public final com.ss.android.ugc.aweme.share.command.UrlStruct poiIconUrl;

    @SerializedName("type_name")
    public final String poiType;

    @SerializedName("video_anchor_margin")
    public final PoiVideoAnchorMargin poiVideoAnchorMargin;

    @SerializedName("req_card_timeout")
    public final Long reqCardTimeout;

    @SerializedName("request_id")
    public final String requestId;

    @SerializedName("schema")
    public final PoiSchema schema;

    @SerializedName("service_icon")
    public final com.ss.android.ugc.aweme.share.command.UrlStruct serviceIconUrl;

    @SerializedName("anchor_exploration_style")
    public int styleType;

    @SerializedName("suffix")
    public final PoiItemAnchorTag suffix;

    public final PoiItemAnchorInfo copy(Boolean bool, PoiItemAnchorTag poiItemAnchorTag, List<PoiAnchorContentStruct> list, int i, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct2, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct3, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct4, List<Integer> list2, String str, String str2, String str3, PoiSchema poiSchema, boolean z, PoiDetailModalView poiDetailModalView, Map<String, String> map, int i2, AnchorAlienationInfo anchorAlienationInfo, AnchorAlienationButton anchorAlienationButton, AnchorAlienationButton anchorAlienationButton2, boolean z2, Map<String, String> map2, Long l, Long l2, Long l3, boolean z3, PoiVideoAnchorMargin poiVideoAnchorMargin, String str4) {
        return new PoiItemAnchorInfo(bool, poiItemAnchorTag, list, i, urlStruct, urlStruct2, urlStruct3, urlStruct4, list2, str, str2, str3, poiSchema, z, poiDetailModalView, map, i2, anchorAlienationInfo, anchorAlienationButton, anchorAlienationButton2, z2, map2, l, l2, l3, z3, poiVideoAnchorMargin, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiItemAnchorInfo)) {
            return false;
        }
        PoiItemAnchorInfo poiItemAnchorInfo = (PoiItemAnchorInfo) obj;
        return Intrinsics.areEqual(this.existRelationPoi, poiItemAnchorInfo.existRelationPoi) && Intrinsics.areEqual(this.suffix, poiItemAnchorInfo.suffix) && Intrinsics.areEqual(this.minorTags, poiItemAnchorInfo.minorTags) && this.extendTime == poiItemAnchorInfo.extendTime && Intrinsics.areEqual(this.poiIconUrl, poiItemAnchorInfo.poiIconUrl) && Intrinsics.areEqual(this.poiIconLightUrl, poiItemAnchorInfo.poiIconLightUrl) && Intrinsics.areEqual(this.serviceIconUrl, poiItemAnchorInfo.serviceIconUrl) && Intrinsics.areEqual(this.cityPoiLandingIconUrl, poiItemAnchorInfo.cityPoiLandingIconUrl) && Intrinsics.areEqual(this.intentionOpen, poiItemAnchorInfo.intentionOpen) && Intrinsics.areEqual(this.requestId, poiItemAnchorInfo.requestId) && Intrinsics.areEqual(this.anchorContentJson, poiItemAnchorInfo.anchorContentJson) && Intrinsics.areEqual(this.poiType, poiItemAnchorInfo.poiType) && Intrinsics.areEqual(this.schema, poiItemAnchorInfo.schema) && this.hasMpSpu == poiItemAnchorInfo.hasMpSpu && Intrinsics.areEqual(this.modalView, poiItemAnchorInfo.modalView) && Intrinsics.areEqual(this.logExtra, poiItemAnchorInfo.logExtra) && this.styleType == poiItemAnchorInfo.styleType && Intrinsics.areEqual(this.alienationInfo, poiItemAnchorInfo.alienationInfo) && Intrinsics.areEqual(this.alienationRightBtn, poiItemAnchorInfo.alienationRightBtn) && Intrinsics.areEqual(this.alienationBottomBt, poiItemAnchorInfo.alienationBottomBt) && this.needRequestCard == poiItemAnchorInfo.needRequestCard && Intrinsics.areEqual(this.cardParams, poiItemAnchorInfo.cardParams) && Intrinsics.areEqual(this.reqCardTimeout, poiItemAnchorInfo.reqCardTimeout) && Intrinsics.areEqual(this.cardDataExpireTs, poiItemAnchorInfo.cardDataExpireTs) && Intrinsics.areEqual(this.cardMinShowTime, poiItemAnchorInfo.cardMinShowTime) && this.isCommerceIntention == poiItemAnchorInfo.isCommerceIntention && Intrinsics.areEqual(this.poiVideoAnchorMargin, poiItemAnchorInfo.poiVideoAnchorMargin) && Intrinsics.areEqual(this.btmStandData, poiItemAnchorInfo.btmStandData);
    }

    public int hashCode() {
        Boolean bool = this.existRelationPoi;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        PoiItemAnchorTag poiItemAnchorTag = this.suffix;
        int iHashCode2 = (iHashCode + (poiItemAnchorTag == null ? 0 : poiItemAnchorTag.hashCode())) * 31;
        List<PoiAnchorContentStruct> list = this.minorTags;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.extendTime) * 31;
        com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct = this.poiIconUrl;
        int iHashCode4 = (iHashCode3 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct2 = this.poiIconLightUrl;
        int iHashCode5 = (iHashCode4 + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct3 = this.serviceIconUrl;
        int iHashCode6 = (iHashCode5 + (urlStruct3 == null ? 0 : urlStruct3.hashCode())) * 31;
        com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct4 = this.cityPoiLandingIconUrl;
        int iHashCode7 = (iHashCode6 + (urlStruct4 == null ? 0 : urlStruct4.hashCode())) * 31;
        List<Integer> list2 = this.intentionOpen;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.requestId;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.anchorContentJson;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.poiType;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PoiSchema poiSchema = this.schema;
        int iHashCode12 = (((iHashCode11 + (poiSchema == null ? 0 : poiSchema.hashCode())) * 31) + (this.hasMpSpu ? 1231 : 1237)) * 31;
        PoiDetailModalView poiDetailModalView = this.modalView;
        int iHashCode13 = (iHashCode12 + (poiDetailModalView == null ? 0 : poiDetailModalView.hashCode())) * 31;
        Map<String, String> map = this.logExtra;
        int iHashCode14 = (((iHashCode13 + (map == null ? 0 : map.hashCode())) * 31) + this.styleType) * 31;
        AnchorAlienationInfo anchorAlienationInfo = this.alienationInfo;
        int iHashCode15 = (iHashCode14 + (anchorAlienationInfo == null ? 0 : anchorAlienationInfo.hashCode())) * 31;
        AnchorAlienationButton anchorAlienationButton = this.alienationRightBtn;
        int iHashCode16 = (iHashCode15 + (anchorAlienationButton == null ? 0 : anchorAlienationButton.hashCode())) * 31;
        AnchorAlienationButton anchorAlienationButton2 = this.alienationBottomBt;
        int iHashCode17 = (((iHashCode16 + (anchorAlienationButton2 == null ? 0 : anchorAlienationButton2.hashCode())) * 31) + (this.needRequestCard ? 1231 : 1237)) * 31;
        Map<String, String> map2 = this.cardParams;
        int iHashCode18 = (iHashCode17 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Long l = this.reqCardTimeout;
        int iHashCode19 = (iHashCode18 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.cardDataExpireTs;
        int iHashCode20 = (iHashCode19 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.cardMinShowTime;
        int iHashCode21 = (((iHashCode20 + (l3 == null ? 0 : l3.hashCode())) * 31) + (this.isCommerceIntention ? 1231 : 1237)) * 31;
        PoiVideoAnchorMargin poiVideoAnchorMargin = this.poiVideoAnchorMargin;
        int iHashCode22 = (iHashCode21 + (poiVideoAnchorMargin == null ? 0 : poiVideoAnchorMargin.hashCode())) * 31;
        String str4 = this.btmStandData;
        return iHashCode22 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "PoiItemAnchorInfo(existRelationPoi=" + this.existRelationPoi + ", suffix=" + this.suffix + ", minorTags=" + this.minorTags + ", extendTime=" + this.extendTime + ", poiIconUrl=" + this.poiIconUrl + ", poiIconLightUrl=" + this.poiIconLightUrl + ", serviceIconUrl=" + this.serviceIconUrl + ", cityPoiLandingIconUrl=" + this.cityPoiLandingIconUrl + ", intentionOpen=" + this.intentionOpen + ", requestId=" + this.requestId + ", anchorContentJson=" + this.anchorContentJson + ", poiType=" + this.poiType + ", schema=" + this.schema + ", hasMpSpu=" + this.hasMpSpu + ", modalView=" + this.modalView + ", logExtra=" + this.logExtra + ", styleType=" + this.styleType + ", alienationInfo=" + this.alienationInfo + ", alienationRightBtn=" + this.alienationRightBtn + ", alienationBottomBt=" + this.alienationBottomBt + ", needRequestCard=" + this.needRequestCard + ", cardParams=" + this.cardParams + ", reqCardTimeout=" + this.reqCardTimeout + ", cardDataExpireTs=" + this.cardDataExpireTs + ", cardMinShowTime=" + this.cardMinShowTime + ", isCommerceIntention=" + this.isCommerceIntention + ", poiVideoAnchorMargin=" + this.poiVideoAnchorMargin + ", btmStandData=" + this.btmStandData + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.existRelationPoi == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.existRelationPoi.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.suffix, i);
        parcel.writeTypedList(this.minorTags);
        parcel.writeInt(this.extendTime);
        parcel.writeParcelable(this.poiIconUrl, i);
        parcel.writeParcelable(this.poiIconLightUrl, i);
        parcel.writeParcelable(this.serviceIconUrl, i);
        parcel.writeParcelable(this.cityPoiLandingIconUrl, i);
        parcel.writeList(this.intentionOpen);
        parcel.writeString(this.requestId);
        parcel.writeString(this.anchorContentJson);
        parcel.writeString(this.poiType);
        parcel.writeParcelable(this.schema, i);
        parcel.writeByte(this.hasMpSpu ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.modalView, i);
        parcel.writeMap(this.logExtra);
        parcel.writeInt(this.styleType);
        parcel.writeParcelable(this.alienationInfo, i);
        parcel.writeParcelable(this.alienationRightBtn, i);
        parcel.writeParcelable(this.alienationBottomBt, i);
        parcel.writeByte(this.needRequestCard ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.cardParams);
        if (this.reqCardTimeout == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.reqCardTimeout.longValue());
        }
        if (this.cardDataExpireTs == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.cardDataExpireTs.longValue());
        }
        if (this.cardMinShowTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.cardMinShowTime.longValue());
        }
        parcel.writeByte(this.isCommerceIntention ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.poiVideoAnchorMargin, i);
        parcel.writeString(this.btmStandData);
    }

    public final AnchorAlienationButton getAlienationBottomBt() {
        return this.alienationBottomBt;
    }

    public final AnchorAlienationInfo getAlienationInfo() {
        return this.alienationInfo;
    }

    public final AnchorAlienationButton getAlienationRightBtn() {
        return this.alienationRightBtn;
    }

    public final String getAnchorContentJson() {
        return this.anchorContentJson;
    }

    public final String getBtmStandData() {
        return this.btmStandData;
    }

    public final Long getCardDataExpireTs() {
        return this.cardDataExpireTs;
    }

    public final Long getCardMinShowTime() {
        return this.cardMinShowTime;
    }

    public final Map<String, String> getCardParams() {
        return this.cardParams;
    }

    public final com.ss.android.ugc.aweme.share.command.UrlStruct getCityPoiLandingIconUrl() {
        return this.cityPoiLandingIconUrl;
    }

    public final Boolean getExistRelationPoi() {
        return this.existRelationPoi;
    }

    public final int getExtendTime() {
        return this.extendTime;
    }

    public final boolean getHasMpSpu() {
        return this.hasMpSpu;
    }

    public final List<Integer> getIntentionOpen() {
        return this.intentionOpen;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final List<PoiAnchorContentStruct> getMinorTags() {
        return this.minorTags;
    }

    public final PoiDetailModalView getModalView() {
        return this.modalView;
    }

    public final boolean getNeedRequestCard() {
        return this.needRequestCard;
    }

    public final com.ss.android.ugc.aweme.share.command.UrlStruct getPoiIconLightUrl() {
        return this.poiIconLightUrl;
    }

    public final com.ss.android.ugc.aweme.share.command.UrlStruct getPoiIconUrl() {
        return this.poiIconUrl;
    }

    public final String getPoiType() {
        return this.poiType;
    }

    public final PoiVideoAnchorMargin getPoiVideoAnchorMargin() {
        return this.poiVideoAnchorMargin;
    }

    public final Long getReqCardTimeout() {
        return this.reqCardTimeout;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final PoiSchema getSchema() {
        return this.schema;
    }

    public final com.ss.android.ugc.aweme.share.command.UrlStruct getServiceIconUrl() {
        return this.serviceIconUrl;
    }

    public final int getStyleType() {
        return this.styleType;
    }

    public final PoiItemAnchorTag getSuffix() {
        return this.suffix;
    }

    public final boolean isCommerceIntention() {
        return this.isCommerceIntention;
    }

    public final boolean enableExpandForCloseComment() {
        List<Integer> list = this.intentionOpen;
        if (list != null) {
            return list.contains(2);
        }
        return false;
    }

    public final boolean enableExpandForCollectItem() {
        List<Integer> list = this.intentionOpen;
        if (list != null) {
            return list.contains(3);
        }
        return false;
    }

    public final boolean enableExpandForFocusOnAuthor() {
        List<Integer> list = this.intentionOpen;
        if (list != null) {
            return list.contains(5);
        }
        return false;
    }

    public final boolean enableExpandForLike() {
        List<Integer> list = this.intentionOpen;
        if (list != null) {
            return list.contains(1);
        }
        return false;
    }

    public final boolean enableExpandForShareItem() {
        List<Integer> list = this.intentionOpen;
        if (list != null) {
            return list.contains(4);
        }
        return false;
    }

    public final String getMinorTagsString() {
        StringBuilder sb = new StringBuilder();
        List<PoiAnchorContentStruct> list = this.minorTags;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append(list.get(i).getType());
                if (i != CollectionsKt__CollectionsKt.getLastIndex(list)) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public PoiItemAnchorInfo() {
        this(Boolean.FALSE, null, CollectionsKt__CollectionsKt.emptyList(), -1, null, null, null, null, new ArrayList(), "", "", "", null, false, null, null, -1, null, null, null, false, null, 0L, 0L, 0L, false, null, null);
    }

    public final void setStyleType(int i) {
        this.styleType = i;
    }

    public PoiItemAnchorInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this(Boolean.FALSE, null, CollectionsKt__CollectionsKt.emptyList(), -1, null, null, null, null, new ArrayList(), "", "", "", null, false, null, null, -1, null, null, null, false, null, 0L, 0L, 0L, false, null, null);
        if (parcel.readByte() == 0) {
            this.existRelationPoi = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.existRelationPoi = Boolean.valueOf(z);
        }
        this.suffix = (PoiItemAnchorTag) parcel.readParcelable(PoiItemAnchorTag.class.getClassLoader());
        this.minorTags = parcel.createTypedArrayList(PoiAnchorContentStruct.CREATOR);
        this.extendTime = parcel.readInt();
        this.poiIconUrl = (com.ss.android.ugc.aweme.share.command.UrlStruct) parcel.readParcelable(com.ss.android.ugc.aweme.share.command.UrlStruct.class.getClassLoader());
        this.poiIconLightUrl = (com.ss.android.ugc.aweme.share.command.UrlStruct) parcel.readParcelable(com.ss.android.ugc.aweme.share.command.UrlStruct.class.getClassLoader());
        this.serviceIconUrl = (com.ss.android.ugc.aweme.share.command.UrlStruct) parcel.readParcelable(com.ss.android.ugc.aweme.share.command.UrlStruct.class.getClassLoader());
        this.cityPoiLandingIconUrl = (com.ss.android.ugc.aweme.share.command.UrlStruct) parcel.readParcelable(com.ss.android.ugc.aweme.share.command.UrlStruct.class.getClassLoader());
        this.intentionOpen = parcel.readArrayList(PoiItemAnchorInfo.class.getClassLoader());
        this.requestId = parcel.readString();
        this.anchorContentJson = parcel.readString();
        this.poiType = parcel.readString();
        this.schema = (PoiSchema) parcel.readParcelable(PoiSchema.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.hasMpSpu = z2;
        this.modalView = (PoiDetailModalView) parcel.readParcelable(PoiDetailModalView.class.getClassLoader());
        this.logExtra = parcel.readHashMap(PoiItemAnchorInfo.class.getClassLoader());
        this.styleType = parcel.readInt();
        this.alienationInfo = (AnchorAlienationInfo) parcel.readParcelable(AnchorAlienationInfo.class.getClassLoader());
        this.alienationRightBtn = (AnchorAlienationButton) parcel.readParcelable(AnchorAlienationButton.class.getClassLoader());
        this.alienationBottomBt = (AnchorAlienationButton) parcel.readParcelable(AnchorAlienationButton.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.needRequestCard = z3;
        this.cardParams = parcel.readHashMap(PoiItemAnchorInfo.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.reqCardTimeout = null;
        } else {
            this.reqCardTimeout = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.cardDataExpireTs = null;
        } else {
            this.cardDataExpireTs = Long.valueOf(parcel.readLong());
        }
        this.cardMinShowTime = parcel.readByte() != 0 ? Long.valueOf(parcel.readLong()) : null;
        this.isCommerceIntention = parcel.readByte() != 0;
        this.poiVideoAnchorMargin = (PoiVideoAnchorMargin) parcel.readParcelable(PoiVideoAnchorMargin.class.getClassLoader());
        this.btmStandData = parcel.readString();
    }

    public PoiItemAnchorInfo(Boolean bool, PoiItemAnchorTag poiItemAnchorTag, List<PoiAnchorContentStruct> list, int i, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct2, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct3, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct4, List<Integer> list2, String str, String str2, String str3, PoiSchema poiSchema, boolean z, PoiDetailModalView poiDetailModalView, Map<String, String> map, int i2, AnchorAlienationInfo anchorAlienationInfo, AnchorAlienationButton anchorAlienationButton, AnchorAlienationButton anchorAlienationButton2, boolean z2, Map<String, String> map2, Long l, Long l2, Long l3, boolean z3, PoiVideoAnchorMargin poiVideoAnchorMargin, String str4) {
        this.existRelationPoi = bool;
        this.suffix = poiItemAnchorTag;
        this.minorTags = list;
        this.extendTime = i;
        this.poiIconUrl = urlStruct;
        this.poiIconLightUrl = urlStruct2;
        this.serviceIconUrl = urlStruct3;
        this.cityPoiLandingIconUrl = urlStruct4;
        this.intentionOpen = list2;
        this.requestId = str;
        this.anchorContentJson = str2;
        this.poiType = str3;
        this.schema = poiSchema;
        this.hasMpSpu = z;
        this.modalView = poiDetailModalView;
        this.logExtra = map;
        this.styleType = i2;
        this.alienationInfo = anchorAlienationInfo;
        this.alienationRightBtn = anchorAlienationButton;
        this.alienationBottomBt = anchorAlienationButton2;
        this.needRequestCard = z2;
        this.cardParams = map2;
        this.reqCardTimeout = l;
        this.cardDataExpireTs = l2;
        this.cardMinShowTime = l3;
        this.isCommerceIntention = z3;
        this.poiVideoAnchorMargin = poiVideoAnchorMargin;
        this.btmStandData = str4;
    }
}
