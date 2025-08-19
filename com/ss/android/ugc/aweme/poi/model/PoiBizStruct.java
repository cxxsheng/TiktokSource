package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.feed.model.PoiBubbleInItemDetail;
import com.ss.android.ugc.aweme.feed.model.PoiServiceButtonStruct;
import com.ss.ugc.aweme.NearbyTradingDecisionInfo;
import com.ss.ugc.aweme.PoiDouDiscountStruct;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class PoiBizStruct implements Serializable, Parcelable {

    @SerializedName("anchor_review_status")
    public SpuAnchorReviewStatus anchorReviewStatus;

    @SerializedName("dou_discount_poi_card_conf")
    public PoiFeedDouInnerCardConf feedDouInnerCardConf;

    @SerializedName("keyuser_feed_guide")
    public KeyuserFeedGuide keyuserFeedGuide;

    @SerializedName("dou_discount_item_card")
    public PoiTradeAwemeListDouItemStruct listDouItemStruct;

    @SerializedName("nearby_hot_rank_info")
    public NearbyHotRankPoiStruct nearbyHotRankInfo;

    @SerializedName("poi_map")
    public NearbyPoiMapStruct nearbyPoiMapStruct;

    @SerializedName("trading_decision_info")
    public NearbyTradingDecisionInfo nearbyTradingDecisionInfo;

    @SerializedName("tag_rate_card")
    public PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct;

    @SerializedName("tag_rate_info")
    public PoiAwemeTagRateStruct poiAwemeTagRateStruct;

    @SerializedName("bubble_in_detail")
    public PoiBubbleInItemDetail poiBubbleInItemDetail;

    @SerializedName("dou_discount_info")
    public PoiDouDiscountStruct poiDouDiscountInfo;

    @SerializedName("poi_feed_layer")
    public PoiLynxStruct poiLynxStruct;

    @SerializedName("poi_rank_entry")
    public PoiRankSimpleEntry poiRankSimpleEntry;

    @SerializedName("poi_service_button")
    public PoiServiceButtonStruct poiServiceButtonStruct;

    @SerializedName("spu_info")
    public PoiSpuStruct poiSpuStruct;

    @SerializedName("show_poi_collect_button")
    public boolean showPoiCollectButton;

    @SerializedName("show_poi_collect_button_rule_json")
    public String showPoiCollectButtonRuleJson;

    @SerializedName("show_want_to_go_button")
    public Boolean showWantToGoButton;
    public static final Parcelable.Creator<PoiBizStruct> CREATOR = new C445510HSg(PoiBizStruct.class);
    public static final ProtoAdapter<PoiBizStruct> ADAPTER = new ProtobufPoiBizStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeParcelable(this.poiServiceButtonStruct, i);
        parcel.writeParcelable(this.poiSpuStruct, i);
        parcel.writeParcelable(this.listDouItemStruct, i);
        parcel.writeParcelable(this.feedDouInnerCardConf, i);
        parcel.writeParcelable(this.poiLynxStruct, i);
        parcel.writeParcelable(this.anchorReviewStatus, i);
        parcel.writeParcelable(this.poiAwemeTagRateCardStruct, i);
        parcel.writeParcelable(this.poiAwemeTagRateStruct, i);
        parcel.writeParcelable(this.poiRankSimpleEntry, i);
        parcel.writeParcelable(this.nearbyTradingDecisionInfo, i);
        parcel.writeParcelable(this.poiBubbleInItemDetail, i);
        parcel.writeParcelable(this.nearbyPoiMapStruct, i);
        parcel.writeParcelable(this.keyuserFeedGuide, i);
        parcel.writeParcelable(this.nearbyHotRankInfo, i);
        if (this.showWantToGoButton == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.showWantToGoButton.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeByte(this.showPoiCollectButton ? (byte) 1 : (byte) 0);
        parcel.writeString(this.showPoiCollectButtonRuleJson);
        parcel.writeParcelable(this.poiDouDiscountInfo, i);
    }

    public PoiBizStruct() {
    }

    public SpuAnchorReviewStatus getAnchorReviewStatus() {
        return this.anchorReviewStatus;
    }

    public PoiFeedDouInnerCardConf getFeedDouInnerCardConf() {
        return this.feedDouInnerCardConf;
    }

    public KeyuserFeedGuide getKeyuserFeedGuide() {
        return this.keyuserFeedGuide;
    }

    public PoiTradeAwemeListDouItemStruct getListDouItemStruct() {
        return this.listDouItemStruct;
    }

    public NearbyHotRankPoiStruct getNearbyHotRankInfo() {
        return this.nearbyHotRankInfo;
    }

    public NearbyPoiMapStruct getNearbyPoiMapStruct() {
        return this.nearbyPoiMapStruct;
    }

    public NearbyTradingDecisionInfo getNearbyTradingDecisionInfo() {
        return this.nearbyTradingDecisionInfo;
    }

    public PoiAwemeTagRateCardStruct getPoiAwemeTagRateCardStruct() {
        return this.poiAwemeTagRateCardStruct;
    }

    public PoiAwemeTagRateStruct getPoiAwemeTagRateStruct() {
        return this.poiAwemeTagRateStruct;
    }

    public PoiBubbleInItemDetail getPoiBubbleInItemDetail() {
        return this.poiBubbleInItemDetail;
    }

    public PoiLynxStruct getPoiLynxStruct() {
        return this.poiLynxStruct;
    }

    public PoiRankSimpleEntry getPoiRankSimpleEntry() {
        return this.poiRankSimpleEntry;
    }

    public PoiServiceButtonStruct getPoiServiceButtonStruct() {
        return this.poiServiceButtonStruct;
    }

    public PoiSpuStruct getPoiSpuStruct() {
        return this.poiSpuStruct;
    }

    public boolean isEmpty() {
        if (this.poiServiceButtonStruct == null && this.poiSpuStruct == null && this.listDouItemStruct == null && this.feedDouInnerCardConf == null && this.poiLynxStruct == null && this.anchorReviewStatus == null && this.poiAwemeTagRateCardStruct == null && this.poiAwemeTagRateStruct == null && this.poiRankSimpleEntry == null && this.nearbyTradingDecisionInfo == null && this.poiBubbleInItemDetail == null && this.nearbyPoiMapStruct == null) {
            return true;
        }
        return false;
    }

    public void setAnchorReviewStatus(SpuAnchorReviewStatus spuAnchorReviewStatus) {
        this.anchorReviewStatus = spuAnchorReviewStatus;
    }

    public void setFeedDouInnerCardConf(PoiFeedDouInnerCardConf poiFeedDouInnerCardConf) {
        this.feedDouInnerCardConf = poiFeedDouInnerCardConf;
    }

    public void setKeyuserFeedGuide(KeyuserFeedGuide keyuserFeedGuide) {
        this.keyuserFeedGuide = keyuserFeedGuide;
    }

    public void setListDouItemStruct(PoiTradeAwemeListDouItemStruct poiTradeAwemeListDouItemStruct) {
        this.listDouItemStruct = poiTradeAwemeListDouItemStruct;
    }

    public void setNearbyHotRankInfo(NearbyHotRankPoiStruct nearbyHotRankPoiStruct) {
        this.nearbyHotRankInfo = nearbyHotRankPoiStruct;
    }

    public void setNearbyPoiMapStruct(NearbyPoiMapStruct nearbyPoiMapStruct) {
        this.nearbyPoiMapStruct = nearbyPoiMapStruct;
    }

    public void setNearbyTradingDecisionInfo(NearbyTradingDecisionInfo nearbyTradingDecisionInfo) {
        this.nearbyTradingDecisionInfo = nearbyTradingDecisionInfo;
    }

    public void setPoiAwemeTagRateCardStruct(PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct) {
        this.poiAwemeTagRateCardStruct = poiAwemeTagRateCardStruct;
    }

    public void setPoiAwemeTagRateStruct(PoiAwemeTagRateStruct poiAwemeTagRateStruct) {
        this.poiAwemeTagRateStruct = poiAwemeTagRateStruct;
    }

    public void setPoiBubbleInItemDetail(PoiBubbleInItemDetail poiBubbleInItemDetail) {
        this.poiBubbleInItemDetail = poiBubbleInItemDetail;
    }

    public void setPoiLynxStruct(PoiLynxStruct poiLynxStruct) {
        this.poiLynxStruct = poiLynxStruct;
    }

    public void setPoiRankSimpleEntry(PoiRankSimpleEntry poiRankSimpleEntry) {
        this.poiRankSimpleEntry = poiRankSimpleEntry;
    }

    public void setPoiServiceButtonStruct(PoiServiceButtonStruct poiServiceButtonStruct) {
        this.poiServiceButtonStruct = poiServiceButtonStruct;
    }

    public void setPoiSpuStruct(PoiSpuStruct poiSpuStruct) {
        this.poiSpuStruct = poiSpuStruct;
    }

    public PoiBizStruct(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        this.poiServiceButtonStruct = (PoiServiceButtonStruct) parcel.readParcelable(PoiServiceButtonStruct.class.getClassLoader());
        this.poiSpuStruct = (PoiSpuStruct) parcel.readParcelable(PoiSpuStruct.class.getClassLoader());
        this.listDouItemStruct = (PoiTradeAwemeListDouItemStruct) parcel.readParcelable(PoiTradeAwemeListDouItemStruct.class.getClassLoader());
        this.feedDouInnerCardConf = (PoiFeedDouInnerCardConf) parcel.readParcelable(PoiFeedDouInnerCardConf.class.getClassLoader());
        this.poiLynxStruct = (PoiLynxStruct) parcel.readParcelable(PoiLynxStruct.class.getClassLoader());
        this.anchorReviewStatus = (SpuAnchorReviewStatus) parcel.readParcelable(SpuAnchorReviewStatus.class.getClassLoader());
        this.poiAwemeTagRateCardStruct = (PoiAwemeTagRateCardStruct) parcel.readParcelable(PoiAwemeTagRateCardStruct.class.getClassLoader());
        this.poiAwemeTagRateStruct = (PoiAwemeTagRateStruct) parcel.readParcelable(PoiAwemeTagRateStruct.class.getClassLoader());
        this.poiRankSimpleEntry = (PoiRankSimpleEntry) parcel.readParcelable(PoiRankSimpleEntry.class.getClassLoader());
        this.nearbyTradingDecisionInfo = (NearbyTradingDecisionInfo) parcel.readParcelable(NearbyTradingDecisionInfo.class.getClassLoader());
        this.poiBubbleInItemDetail = (PoiBubbleInItemDetail) parcel.readParcelable(PoiBubbleInItemDetail.class.getClassLoader());
        this.nearbyPoiMapStruct = (NearbyPoiMapStruct) parcel.readParcelable(NearbyPoiMapStruct.class.getClassLoader());
        this.keyuserFeedGuide = (KeyuserFeedGuide) parcel.readParcelable(KeyuserFeedGuide.class.getClassLoader());
        this.nearbyHotRankInfo = (NearbyHotRankPoiStruct) parcel.readParcelable(NearbyHotRankPoiStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.showWantToGoButton = boolValueOf;
        this.showPoiCollectButton = parcel.readByte() != 0;
        this.showPoiCollectButtonRuleJson = parcel.readString();
        this.poiDouDiscountInfo = (PoiDouDiscountStruct) parcel.readParcelable(PoiDouDiscountStruct.class.getClassLoader());
    }
}
