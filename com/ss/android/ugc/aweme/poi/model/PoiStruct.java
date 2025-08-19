package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.poi.PoiDouLandlordInfoStruct;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.ss.ugc.aweme.NearbyTradingDecisionInfo;
import com.ss.ugc.aweme.PoiFrontendTypeStruct;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes38.dex */
public class PoiStruct implements Serializable, Parcelable {

    @SerializedName("address_info")
    public Address address;

    @SerializedName("anchor_post_ext")
    public AnchorPostExtra anchorPostExtra;

    @SerializedName("can_jump_poi_list_page")
    public boolean canJumpPoiListPage;

    @SerializedName("coin_label")
    public PoiCoinLabel coinLabel;

    @SerializedName("collected_count")
    public String collectCount;

    @SerializedName("collect_stat")
    public int collectStatus;

    @SerializedName("cover_hd")
    public UrlModel coverHd;

    @SerializedName("cover_item")
    public UrlModel coverItem;

    @SerializedName("cover_large")
    public UrlModel coverLarge;

    @SerializedName("cover_medium")
    public UrlModel coverMedium;

    @SerializedName("cover_thumb")
    public UrlModel coverThumb;

    @SerializedName("cps_spu_count")
    public int cpsSpuCount;

    @SerializedName("distance")
    public String distance;

    @SerializedName("dou_landlord_info")
    public PoiDouLandlordInfoStruct douLandlordInfo;

    @SerializedName("effect_ids")
    public List<String> effectIds;

    @SerializedName("expand_type")
    public int expandType;

    @SerializedName("item_tag")
    public String feedTag;

    @SerializedName("guess_expect")
    public int hasGuessExpect;

    @SerializedName("has_rate")
    public int hasRate;

    @SerializedName("icon_on_entry")
    public UrlModel iconOnEntry;

    @SerializedName("icon_on_info")
    public UrlModel iconOnInfo;

    @SerializedName("icon_on_map")
    public UrlModel iconOnMap;

    @SerializedName("icon_type")
    public int iconType;

    @SerializedName("is_admin_area")
    public boolean isAdminArea;

    @SerializedName("is_at_call_back_collect")
    public Boolean isAtCallBackCollect;

    @SerializedName("is_candidate")
    public boolean isCandidate;

    @SerializedName("is_commerce_intention")
    public boolean isCommerceIntention;

    @SerializedName("is_cps")
    public boolean isCps;

    @SerializedName("is_food_group_buy")
    public Boolean isFoodGroupBuy;

    @SerializedName("is_select")
    public boolean isSelect;

    @SerializedName("is_top_recommend")
    public boolean isTopRecommend;

    @SerializedName("within_geo_fence")
    public boolean isWithinGeoFence;

    @SerializedName("item_count")
    public int itemCount;

    @SerializedName("life_extra")
    public LifeExtra lifeExtra;
    public transient LinkedHashMap<String, Object> mArgs = new LinkedHashMap<>();

    @SerializedName("icon_service_type_list")
    public List<PoiServiceFlag> mPoiServiceFlags;

    @SerializedName("poi_3class_type")
    public String poi3ClassType;

    @SerializedName("poi_backend_type")
    public PoiBackendType poiBackendType;

    @SerializedName("business_area_name")
    public String poiBusinessAreaName;

    @SerializedName("poi_card")
    public PoiCardStruct poiCard;

    @SerializedName("cost")
    public double poiCost;

    @SerializedName("poi_detail_tags")
    public List<PoiDetailTagStruct> poiDetailTagStruct;

    @SerializedName("poi_feed_lynx_data")
    public PoiLynxStruct poiFeedLynxStruct;

    @SerializedName("poi_frontend_type")
    public List<PoiFrontendTypeStruct> poiFrontendType;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("is_local_city")
    public boolean poiIsLocalCity;

    @SerializedName("ext_json")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public PoiExtJsonStruct poiJsonStruct;

    @SerializedName("poi_latitude")
    public Double poiLatitude;

    @SerializedName("poi_latitude_gcj02")
    public Double poiLatitudeGcj02;

    @SerializedName("poi_longitude")
    public Double poiLongitude;

    @SerializedName("poi_longitude_gcj02")
    public Double poiLongitudeGcj02;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("option_name")
    public String poiOptionName;

    @SerializedName("product_simple")
    public PoiProductSimpleInfo poiProductSimpleInfo;

    @SerializedName("poi_rank_desc")
    public String poiRankDesc;

    @SerializedName("poi_ranks")
    public List<PoiRankEntryStruct> poiRanks;

    @SerializedName("rating")
    public double poiRating;

    @SerializedName("poi_subtitle")
    public String poiSubTitle;

    @SerializedName("poi_subtitle_type")
    public int poiSubTitleType;

    @SerializedName("poi_type")
    public int poiType;

    @SerializedName("poi_voucher")
    public String poiVoucher;

    @SerializedName("popularity")
    public String popularity;

    @SerializedName("post_video_spu_lynx_url")
    public String postVideoSpuLynxUrl;

    @SerializedName("search_right_conf")
    public String searchRightConf;

    @SerializedName("search_tag")
    public String searchTag;

    @SerializedName("share_info")
    public ShareInfo shareInfo;

    @SerializedName("is_show_halfcard")
    public int showHalfCard;

    @SerializedName("show_type")
    public Integer showType;

    @SerializedName("sp_source")
    public String spSource;

    @SerializedName("spu_count")
    public int spuCount;

    @SerializedName("trading_dec_info")
    public NearbyTradingDecisionInfo tradingDecInfo;

    @SerializedName("type_code")
    public String typeCode;

    @SerializedName("user_count")
    public int userCount;

    @SerializedName("video_spu_lynx_url")
    public String videoSpuLynxUrl;

    @SerializedName("view_count")
    public String viewCount;

    @SerializedName("voucher_release_areas")
    public List<String> voucherReleaseAreas;

    @SerializedName("with_recommend_tag")
    public int withRecommendTag;
    public static final Parcelable.Creator<PoiStruct> CREATOR = new C445510HSg(PoiStruct.class);
    public static final ProtoAdapter<PoiStruct> ADAPTER = new ProtobufPoiStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.withRecommendTag);
        parcel.writeParcelable(this.poiJsonStruct, i);
        parcel.writeByte(this.isWithinGeoFence ? (byte) 1 : (byte) 0);
        parcel.writeString(this.poiId);
        parcel.writeString(this.poiName);
        parcel.writeString(this.typeCode);
        parcel.writeByte(this.isTopRecommend ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.userCount);
        parcel.writeInt(this.itemCount);
        parcel.writeString(this.viewCount);
        parcel.writeString(this.popularity);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeParcelable(this.coverHd, i);
        parcel.writeParcelable(this.coverLarge, i);
        parcel.writeParcelable(this.coverMedium, i);
        parcel.writeParcelable(this.coverThumb, i);
        parcel.writeParcelable(this.coverItem, i);
        parcel.writeParcelable(this.address, i);
        parcel.writeByte(this.isAdminArea ? (byte) 1 : (byte) 0);
        parcel.writeString(this.distance);
        parcel.writeInt(this.iconType);
        if (this.poiLongitude == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.poiLongitude.doubleValue());
        }
        if (this.poiLongitudeGcj02 == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.poiLongitudeGcj02.doubleValue());
        }
        parcel.writeString(this.searchTag);
        parcel.writeString(this.searchRightConf);
        if (this.poiLatitude == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.poiLatitude.doubleValue());
        }
        if (this.poiLatitudeGcj02 == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.poiLatitudeGcj02.doubleValue());
        }
        parcel.writeInt(this.collectStatus);
        parcel.writeInt(this.expandType);
        parcel.writeParcelable(this.iconOnMap, i);
        parcel.writeParcelable(this.iconOnEntry, i);
        parcel.writeParcelable(this.iconOnInfo, i);
        parcel.writeInt(this.poiType);
        parcel.writeString(this.poiVoucher);
        parcel.writeString(this.postVideoSpuLynxUrl);
        parcel.writeString(this.poiSubTitle);
        parcel.writeInt(this.poiSubTitleType);
        parcel.writeParcelable(this.poiCard, i);
        parcel.writeParcelable(this.poiBackendType, i);
        parcel.writeTypedList(this.poiDetailTagStruct);
        parcel.writeDouble(this.poiRating);
        parcel.writeDouble(this.poiCost);
        parcel.writeString(this.poiRankDesc);
        parcel.writeString(this.poiBusinessAreaName);
        parcel.writeByte(this.poiIsLocalCity ? (byte) 1 : (byte) 0);
        parcel.writeString(this.poiOptionName);
        parcel.writeString(this.collectCount);
        parcel.writeStringList(this.voucherReleaseAreas);
        parcel.writeInt(this.showHalfCard);
        parcel.writeByte(this.isCandidate ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.hasRate);
        parcel.writeTypedList(this.mPoiServiceFlags);
        parcel.writeString(this.feedTag);
        parcel.writeInt(this.hasGuessExpect);
        parcel.writeByte(this.isSelect ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.douLandlordInfo, i);
        parcel.writeParcelable(this.poiProductSimpleInfo, i);
        parcel.writeStringList(this.effectIds);
        parcel.writeParcelable(this.poiFeedLynxStruct, i);
        parcel.writeTypedList(this.poiRanks);
        parcel.writeString(this.poi3ClassType);
        parcel.writeParcelable(this.lifeExtra, i);
        parcel.writeByte(this.canJumpPoiListPage ? (byte) 1 : (byte) 0);
        parcel.writeString(this.spSource);
        if (this.showType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.showType.intValue());
        }
        parcel.writeTypedList(this.poiFrontendType);
        parcel.writeParcelable(this.tradingDecInfo, i);
        if (this.isFoodGroupBuy == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isFoodGroupBuy.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.isAtCallBackCollect == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isAtCallBackCollect.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeByte(this.isCommerceIntention ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.spuCount);
        parcel.writeInt(this.cpsSpuCount);
        parcel.writeString(this.videoSpuLynxUrl);
        parcel.writeByte(this.isCps ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.anchorPostExtra, i);
        parcel.writeParcelable(this.coinLabel, i);
    }

    public Address getAddress() {
        return this.address;
    }

    public int getCollectStatus() {
        return this.collectStatus;
    }

    public UrlModel getCoverHd() {
        return this.coverHd;
    }

    public UrlModel getCoverItem() {
        return this.coverItem;
    }

    public UrlModel getCoverLarge() {
        return this.coverLarge;
    }

    public UrlModel getCoverMedium() {
        return this.coverMedium;
    }

    public UrlModel getCoverThumb() {
        return this.coverThumb;
    }

    public String getDistance() {
        return this.distance;
    }

    public PoiDouLandlordInfoStruct getDouLandlordInfo() {
        return this.douLandlordInfo;
    }

    public List<String> getEffectIds() {
        return this.effectIds;
    }

    public String getFeedTag() {
        return this.feedTag;
    }

    public int getHasGuessExpect() {
        return this.hasGuessExpect;
    }

    public int getIconType() {
        return this.iconType;
    }

    public boolean getIsTopRecommend() {
        return this.isTopRecommend;
    }

    public int getItemCount() {
        return this.itemCount;
    }

    public LifeExtra getLifeExtra() {
        return this.lifeExtra;
    }

    public String getPoi3ClassType() {
        return this.poi3ClassType;
    }

    public String getPoiBusinessAreaName() {
        return this.poiBusinessAreaName;
    }

    public PoiCardStruct getPoiCard() {
        return this.poiCard;
    }

    public double getPoiCost() {
        return this.poiCost;
    }

    public List<PoiDetailTagStruct> getPoiDetailTagStruct() {
        return this.poiDetailTagStruct;
    }

    public PoiLynxStruct getPoiFeedLynxStruct() {
        return this.poiFeedLynxStruct;
    }

    public String getPoiId() {
        return this.poiId;
    }

    public String getPoiName() {
        return this.poiName;
    }

    public String getPoiOptionName() {
        return this.poiOptionName;
    }

    public PoiProductSimpleInfo getPoiProductSimpleInfo() {
        return this.poiProductSimpleInfo;
    }

    public String getPoiRankDesc() {
        return this.poiRankDesc;
    }

    public List<PoiRankEntryStruct> getPoiRanks() {
        return this.poiRanks;
    }

    public double getPoiRating() {
        return this.poiRating;
    }

    public String getPoiSubTitle() {
        return this.poiSubTitle;
    }

    public int getPoiSubTitleType() {
        return this.poiSubTitleType;
    }

    public String getPoiVoucher() {
        return this.poiVoucher;
    }

    public ShareInfo getShareInfo() {
        return this.shareInfo;
    }

    public int getShowHalfCard() {
        return this.showHalfCard;
    }

    public String getTypeCode() {
        return this.typeCode;
    }

    public int getUserCount() {
        return this.userCount;
    }

    public List<String> getVoucherReleaseAreas() {
        return this.voucherReleaseAreas;
    }

    public int getWithRecommendTag() {
        return this.withRecommendTag;
    }

    public boolean isPoiIsLocalCity() {
        return this.poiIsLocalCity;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public String getPoiLatitude() {
        return String.valueOf(this.poiLatitude);
    }

    public String getPoiLongitude() {
        return String.valueOf(this.poiLongitude);
    }

    public boolean isCollected() {
        if (this.collectStatus == 1) {
            return true;
        }
        return false;
    }

    public boolean isExpandable() {
        if (this.expandType == 1) {
            return true;
        }
        return false;
    }

    public PoiStruct() {
    }

    public String getBackendTypeCode() {
        PoiBackendType poiBackendType = this.poiBackendType;
        if (poiBackendType != null) {
            return poiBackendType.getCode();
        }
        return "";
    }

    public String isCandidate() {
        if (this.isCandidate) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public String getAddressStr() {
        Address address = this.address;
        if (address == null) {
            return this.poiName;
        }
        if (TextUtils.isEmpty(address.simpleAddr)) {
            return this.poiName;
        }
        return this.address.simpleAddr;
    }

    public String getCity() {
        Address address = this.address;
        if (address == null || TextUtils.isEmpty(address.getCity())) {
            return null;
        }
        return this.address.getCity();
    }

    public String getCityCode() {
        Address address = this.address;
        if (address == null || TextUtils.isEmpty(address.getCityCode())) {
            return null;
        }
        return this.address.getCityCode();
    }

    public String getCountry() {
        Address address = this.address;
        if (address == null || TextUtils.isEmpty(address.country)) {
            return "";
        }
        return this.address.country;
    }

    public String getCountryCode() {
        Address address = this.address;
        if (address == null || TextUtils.isEmpty(address.countryCode)) {
            return "";
        }
        return this.address.countryCode;
    }

    public String getProvince() {
        Address address = this.address;
        if (address == null || TextUtils.isEmpty(address.getProvince())) {
            return null;
        }
        return this.address.getProvince();
    }

    public void setBackendType(PoiBackendType poiBackendType) {
        this.poiBackendType = poiBackendType;
    }

    public void setCollectStatus(int i) {
        this.collectStatus = i;
    }

    public void setDouLandlordInfo(PoiDouLandlordInfoStruct poiDouLandlordInfoStruct) {
        this.douLandlordInfo = poiDouLandlordInfoStruct;
    }

    public void setEffectIds(List<String> list) {
        this.effectIds = list;
    }

    public void setHasGuessExpect(int i) {
        this.hasGuessExpect = i;
    }

    public void setLifeExtra(LifeExtra lifeExtra) {
        this.lifeExtra = lifeExtra;
    }

    public void setPoi3ClassType(String str) {
        this.poi3ClassType = str;
    }

    public void setPoiDetailTagStruct(List<PoiDetailTagStruct> list) {
        this.poiDetailTagStruct = list;
    }

    public void setPoiFeedLynxStruct(PoiLynxStruct poiLynxStruct) {
        this.poiFeedLynxStruct = poiLynxStruct;
    }

    public void setPoiId(String str) {
        this.poiId = str;
    }

    public void setPoiRanks(List<PoiRankEntryStruct> list) {
        this.poiRanks = list;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public void setWithRecommendTag(int i) {
        this.withRecommendTag = i;
    }

    public boolean contains(String str) {
        return this.mArgs.containsKey(str);
    }

    public Object get(String str) {
        return this.mArgs.get(str);
    }

    public PoiStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        this.withRecommendTag = parcel.readInt();
        this.poiJsonStruct = (PoiExtJsonStruct) parcel.readParcelable(PoiExtJsonStruct.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isWithinGeoFence = z;
        this.poiId = parcel.readString();
        this.poiName = parcel.readString();
        this.typeCode = parcel.readString();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isTopRecommend = z2;
        this.userCount = parcel.readInt();
        this.itemCount = parcel.readInt();
        this.viewCount = parcel.readString();
        this.popularity = parcel.readString();
        this.shareInfo = (ShareInfo) parcel.readParcelable(ShareInfo.class.getClassLoader());
        this.coverHd = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.coverLarge = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.coverMedium = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.coverThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.coverItem = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.address = (Address) parcel.readParcelable(Address.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isAdminArea = z3;
        this.distance = parcel.readString();
        this.iconType = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.poiLongitude = null;
        } else {
            this.poiLongitude = Double.valueOf(parcel.readDouble());
        }
        if (parcel.readByte() == 0) {
            this.poiLongitudeGcj02 = null;
        } else {
            this.poiLongitudeGcj02 = Double.valueOf(parcel.readDouble());
        }
        this.searchTag = parcel.readString();
        this.searchRightConf = parcel.readString();
        if (parcel.readByte() == 0) {
            this.poiLatitude = null;
        } else {
            this.poiLatitude = Double.valueOf(parcel.readDouble());
        }
        if (parcel.readByte() == 0) {
            this.poiLatitudeGcj02 = null;
        } else {
            this.poiLatitudeGcj02 = Double.valueOf(parcel.readDouble());
        }
        this.collectStatus = parcel.readInt();
        this.expandType = parcel.readInt();
        this.iconOnMap = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.iconOnEntry = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.iconOnInfo = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.poiType = parcel.readInt();
        this.poiVoucher = parcel.readString();
        this.postVideoSpuLynxUrl = parcel.readString();
        this.poiSubTitle = parcel.readString();
        this.poiSubTitleType = parcel.readInt();
        this.poiCard = (PoiCardStruct) parcel.readParcelable(PoiCardStruct.class.getClassLoader());
        this.poiBackendType = (PoiBackendType) parcel.readParcelable(PoiBackendType.class.getClassLoader());
        this.poiDetailTagStruct = parcel.createTypedArrayList(PoiDetailTagStruct.CREATOR);
        this.poiRating = parcel.readDouble();
        this.poiCost = parcel.readDouble();
        this.poiRankDesc = parcel.readString();
        this.poiBusinessAreaName = parcel.readString();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.poiIsLocalCity = z4;
        this.poiOptionName = parcel.readString();
        this.collectCount = parcel.readString();
        this.voucherReleaseAreas = parcel.createStringArrayList();
        this.showHalfCard = parcel.readInt();
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isCandidate = z5;
        this.hasRate = parcel.readInt();
        this.mPoiServiceFlags = parcel.createTypedArrayList(PoiServiceFlag.CREATOR);
        this.feedTag = parcel.readString();
        this.hasGuessExpect = parcel.readInt();
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.isSelect = z6;
        this.douLandlordInfo = (PoiDouLandlordInfoStruct) parcel.readParcelable(PoiDouLandlordInfoStruct.class.getClassLoader());
        this.poiProductSimpleInfo = (PoiProductSimpleInfo) parcel.readParcelable(PoiProductSimpleInfo.class.getClassLoader());
        this.effectIds = parcel.createStringArrayList();
        this.poiFeedLynxStruct = (PoiLynxStruct) parcel.readParcelable(PoiLynxStruct.class.getClassLoader());
        this.poiRanks = parcel.createTypedArrayList(PoiRankEntryStruct.CREATOR);
        this.poi3ClassType = parcel.readString();
        this.lifeExtra = (LifeExtra) parcel.readParcelable(LifeExtra.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.canJumpPoiListPage = z7;
        this.spSource = parcel.readString();
        if (parcel.readByte() == 0) {
            this.showType = null;
        } else {
            this.showType = Integer.valueOf(parcel.readInt());
        }
        this.poiFrontendType = parcel.createTypedArrayList(PoiFrontendTypeStruct.CREATOR);
        this.tradingDecInfo = (NearbyTradingDecisionInfo) parcel.readParcelable(NearbyTradingDecisionInfo.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isFoodGroupBuy = null;
        } else {
            if (parcel.readByte() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.isFoodGroupBuy = Boolean.valueOf(z8);
        }
        if (parcel.readByte() == 0) {
            this.isAtCallBackCollect = null;
        } else {
            if (parcel.readByte() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.isAtCallBackCollect = Boolean.valueOf(z9);
        }
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.isCommerceIntention = z10;
        this.spuCount = parcel.readInt();
        this.cpsSpuCount = parcel.readInt();
        this.videoSpuLynxUrl = parcel.readString();
        this.isCps = parcel.readByte() != 0;
        this.anchorPostExtra = (AnchorPostExtra) parcel.readParcelable(AnchorPostExtra.class.getClassLoader());
        this.coinLabel = (PoiCoinLabel) parcel.readParcelable(PoiCoinLabel.class.getClassLoader());
    }

    public void put(String str, Object obj) {
        this.mArgs.put(str, obj);
    }
}
