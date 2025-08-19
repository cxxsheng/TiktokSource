package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import X.C709902j8;
import X.InterfaceC1331780keT;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.discover.model.SearchPoiPosition;
import com.ss.android.ugc.aweme.feed.model.PoiServiceButtonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiAddress;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiSchema;
import com.ss.android.ugc.aweme.poi.model.PoiServiceFlag;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public class SimplePoiInfoStruct implements InterfaceC1331780keT, Serializable, Parcelable {
    public static final Parcelable.Creator<SimplePoiInfoStruct> CREATOR = new C445510HSg(SimplePoiInfoStruct.class);

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("bg_color_img")
    public UrlModel bgColorImg;

    @SerializedName("brand_id")
    public String brandId;

    @SerializedName("business_area_name")
    public String businessAreaName;

    @SerializedName("capsule_color")
    public String capsuleColor;

    @SerializedName("collect_count")
    public long collectCount;

    @SerializedName("collect_show_text")
    public String collectShowText;

    @SerializedName("collect_status")
    public long collectStatus;

    @SerializedName("comment_label")
    public String commentLabel;

    @SerializedName("cost")
    public double cost;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("cover_masking")
    public List<String> coverMaskings;

    @SerializedName("cover_rgb")
    public String coverRGB;
    public String detailRank;

    @SerializedName("distance")
    public String distance;

    @SerializedName("dito_schema")
    public PoiSchema ditoSchema;

    @SerializedName("driving")
    public String driving;

    @SerializedName("fav_rst_img")
    public UrlModel favRstImg;

    @SerializedName("floor")
    public String floor;
    public String genre;
    public boolean hasRecommendFeedRankBar;

    @SerializedName("hue")
    public Integer hue;

    @SerializedName("image_count")
    public Integer imageCount;
    public String index;
    public String ipName;
    public String ipTheme;

    @SerializedName("is_admin_area")
    public boolean isAdminArea;
    public boolean isCity;

    @SerializedName("latitude")
    public String latitude;
    public String leaderboardType;

    @SerializedName("longitude")
    public String longitude;

    @SerializedName("lynx_url")
    public String lynxUrl;

    @SerializedName("min_discount")
    public double minDiscount;

    @SerializedName("option_name")
    public String optionName;

    @SerializedName("subtitle_img")
    public UrlModel poiActivityFlag;

    @SerializedName("address_info")
    public PoiAddress poiAddress;

    @SerializedName("poi_backend_type")
    public PoiBackendType poiBackendType;

    @SerializedName("schema")
    public String poiDetailSchema;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("poi_rank_desc")
    public String poiRankDesc;

    @SerializedName("poi_rank_score_desc")
    public String poiRankScoreDesc;

    @SerializedName("poi_rank_score_icon")
    public UrlModel poiRankScoreIcon;
    public PoiServiceButtonStruct poiServiceButtonStruct;

    @SerializedName("icon_service_type_list")
    public List<PoiServiceFlag> poiServiceFlags;
    public int poiSpuOverDate;
    public String poiSpuStatusDesc;

    @SerializedName("poi_video")
    public PoiVideoWrapper poiVideo;

    @SerializedName("poi_voucher")
    public String poiVoucher;

    @SerializedName("popularity")
    public String popularity;
    public List<SearchPoiPosition> position;

    @SerializedName("projection_color")
    public String projectionColor;
    public String rankCode;
    public String rankPoiDistrict;

    @SerializedName("rank_score")
    public long rankScore;
    public String rankUrl;

    @SerializedName("rating")
    public double rating;

    @SerializedName("recommend_tags")
    public List<String> recommendTags;

    @SerializedName("recommend_text")
    public NearbyPoiCardRecommendText recommendText;

    @SerializedName("recommended_score")
    public float recommendedScore;
    public String requestId;

    @SerializedName("service_icon")
    public ServiceIconStruct serviceIcon;

    @SerializedName("sort_id")
    public String sortId;

    @SerializedName("spu_infos")
    public List<SimpleSpuInfoStruct> spuInfos;
    public String tab;

    @SerializedName("tracker_params")
    public String trackerParams;
    public long viewCount;

    @SerializedName("voucher_release_areas")
    public List<String> voucherReleaseAreas;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.poiId);
        parcel.writeString(this.poiName);
        parcel.writeParcelable(this.cover, i);
        parcel.writeParcelable(this.poiActivityFlag, i);
        parcel.writeString(this.longitude);
        parcel.writeString(this.latitude);
        parcel.writeDouble(this.rating);
        parcel.writeDouble(this.cost);
        parcel.writeString(this.businessAreaName);
        parcel.writeString(this.optionName);
        parcel.writeString(this.poiRankDesc);
        parcel.writeString(this.poiVoucher);
        parcel.writeParcelable(this.poiAddress, i);
        parcel.writeString(this.trackerParams);
        parcel.writeString(this.distance);
        parcel.writeLong(this.rankScore);
        parcel.writeLong(this.collectCount);
        parcel.writeLong(this.collectStatus);
        parcel.writeStringList(this.voucherReleaseAreas);
        parcel.writeParcelable(this.poiBackendType, i);
        parcel.writeTypedList(this.poiServiceFlags);
        parcel.writeByte(this.isAdminArea ? (byte) 1 : (byte) 0);
        parcel.writeString(this.commentLabel);
        parcel.writeStringList(this.recommendTags);
        parcel.writeString(this.floor);
        parcel.writeParcelable(this.ditoSchema, i);
        parcel.writeString(this.driving);
        parcel.writeString(this.popularity);
        parcel.writeString(this.poiRankScoreDesc);
        parcel.writeParcelable(this.poiRankScoreIcon, i);
        parcel.writeParcelable(this.favRstImg, i);
        parcel.writeString(this.coverRGB);
        parcel.writeString(this.poiDetailSchema);
        parcel.writeString(this.brandId);
        parcel.writeParcelable(this.recommendText, i);
        parcel.writeString(this.collectShowText);
        parcel.writeTypedList(this.spuInfos);
        parcel.writeParcelable(this.serviceIcon, i);
        parcel.writeStringList(this.coverMaskings);
        parcel.writeFloat(this.recommendedScore);
        parcel.writeDouble(this.minDiscount);
        parcel.writeParcelable(this.bgColorImg, i);
        parcel.writeString(this.bgColor);
        parcel.writeString(this.capsuleColor);
        parcel.writeString(this.projectionColor);
        parcel.writeString(this.lynxUrl);
        parcel.writeParcelable(this.poiVideo, i);
        if (this.imageCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.imageCount.intValue());
        }
        if (this.hue == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.hue.intValue());
        }
        parcel.writeByte(this.isCity ? (byte) 1 : (byte) 0);
        parcel.writeString(this.index);
        parcel.writeParcelable(this.poiServiceButtonStruct, i);
        parcel.writeString(this.rankUrl);
        parcel.writeString(this.rankCode);
        parcel.writeString(this.genre);
        parcel.writeString(this.tab);
        parcel.writeString(this.detailRank);
        parcel.writeString(this.leaderboardType);
        parcel.writeString(this.ipName);
        parcel.writeString(this.ipTheme);
        parcel.writeString(this.rankPoiDistrict);
        parcel.writeByte(this.hasRecommendFeedRankBar ? (byte) 1 : (byte) 0);
        parcel.writeString(this.sortId);
        parcel.writeInt(this.poiSpuOverDate);
        parcel.writeString(this.poiSpuStatusDesc);
        parcel.writeLong(this.viewCount);
        parcel.writeTypedList(this.position);
        parcel.writeString(this.requestId);
    }

    public SimplePoiInfoStruct() {
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public UrlModel getBgColorImg() {
        return this.bgColorImg;
    }

    public String getBrandId() {
        return this.brandId;
    }

    public String getBusinessAreaName() {
        return this.businessAreaName;
    }

    public String getCapsuleColor() {
        return this.capsuleColor;
    }

    public long getCollectCount() {
        return this.collectCount;
    }

    public String getCollectShowText() {
        return this.collectShowText;
    }

    public long getCollectStatus() {
        return this.collectStatus;
    }

    public String getCommentLabel() {
        return this.commentLabel;
    }

    public double getCost() {
        return this.cost;
    }

    public UrlModel getCover() {
        return this.cover;
    }

    public List<String> getCoverMaskings() {
        return this.coverMaskings;
    }

    public String getCoverRGB() {
        return this.coverRGB;
    }

    public String getDetailRank() {
        return this.detailRank;
    }

    public String getDistance() {
        return this.distance;
    }

    public PoiSchema getDitoSchema() {
        return this.ditoSchema;
    }

    public String getDriving() {
        return this.driving;
    }

    public UrlModel getFavRstImg() {
        return this.favRstImg;
    }

    public String getFloor() {
        return this.floor;
    }

    public String getGenre() {
        return this.genre;
    }

    public Integer getHue() {
        return this.hue;
    }

    public Integer getImageCount() {
        return this.imageCount;
    }

    public String getIndex() {
        return this.index;
    }

    public String getIpName() {
        return this.ipName;
    }

    public String getIpTheme() {
        return this.ipTheme;
    }

    public String getLatitude() {
        return this.latitude;
    }

    public String getLeaderboardType() {
        return this.leaderboardType;
    }

    public String getLongitude() {
        return this.longitude;
    }

    public String getLynxUrl() {
        return this.lynxUrl;
    }

    public double getMinDiscount() {
        return this.minDiscount;
    }

    public String getOptionName() {
        return this.optionName;
    }

    public UrlModel getPoiActivityFlag() {
        return this.poiActivityFlag;
    }

    public PoiAddress getPoiAddress() {
        return this.poiAddress;
    }

    public String getPoiDetailSchema() {
        return this.poiDetailSchema;
    }

    public String getPoiId() {
        return this.poiId;
    }

    public String getPoiName() {
        return this.poiName;
    }

    public String getPoiRankDesc() {
        return this.poiRankDesc;
    }

    public String getPoiRankScoreDesc() {
        return this.poiRankScoreDesc;
    }

    public UrlModel getPoiRankScoreIcon() {
        return this.poiRankScoreIcon;
    }

    public PoiServiceButtonStruct getPoiServiceButtonStruct() {
        return this.poiServiceButtonStruct;
    }

    public List<PoiServiceFlag> getPoiServiceFlags() {
        return this.poiServiceFlags;
    }

    public String getPoiSpuStatusDesc() {
        return this.poiSpuStatusDesc;
    }

    public PoiVideoWrapper getPoiVideo() {
        return this.poiVideo;
    }

    public String getPoiVoucher() {
        return this.poiVoucher;
    }

    public String getPopularity() {
        return this.popularity;
    }

    public List<SearchPoiPosition> getPosition() {
        return this.position;
    }

    public String getProjectionColor() {
        return this.projectionColor;
    }

    public String getRankCode() {
        return this.rankCode;
    }

    public String getRankPoiDistrict() {
        return this.rankPoiDistrict;
    }

    public long getRankScore() {
        return this.rankScore;
    }

    public String getRankUrl() {
        return this.rankUrl;
    }

    public double getRating() {
        return this.rating;
    }

    public List<String> getRecommendTags() {
        return this.recommendTags;
    }

    public NearbyPoiCardRecommendText getRecommendText() {
        return this.recommendText;
    }

    public float getRecommendedScore() {
        return this.recommendedScore;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.requestId;
    }

    public ServiceIconStruct getServiceIcon() {
        return this.serviceIcon;
    }

    public String getSortId() {
        return this.sortId;
    }

    public List<SimpleSpuInfoStruct> getSpuInfos() {
        return this.spuInfos;
    }

    public String getTab() {
        return this.tab;
    }

    public List<String> getVoucherReleaseAreas() {
        return this.voucherReleaseAreas;
    }

    public boolean isAdminArea() {
        return this.isAdminArea;
    }

    public Boolean getHasRecommendFeedRankBar() {
        return Boolean.valueOf(this.hasRecommendFeedRankBar);
    }

    public boolean isPoiSpuOverDate() {
        if (this.poiSpuOverDate == 1) {
            return true;
        }
        return false;
    }

    public String getCity() {
        PoiAddress poiAddress = this.poiAddress;
        if (poiAddress != null) {
            return poiAddress.city;
        }
        return "";
    }

    public String getCityCode() {
        PoiAddress poiAddress = this.poiAddress;
        if (poiAddress != null) {
            return poiAddress.cityCode;
        }
        return "";
    }

    public String getPoiBackEndTypeName() {
        PoiBackendType poiBackendType = this.poiBackendType;
        if (poiBackendType != null) {
            return poiBackendType.getName();
        }
        return "";
    }

    public String getPoiBackendType() {
        PoiBackendType poiBackendType = this.poiBackendType;
        if (poiBackendType != null) {
            return poiBackendType.getCode();
        }
        return "";
    }

    public int hashCode() {
        String str = this.poiId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean isCollected() {
        if (this.collectStatus == 1) {
            return true;
        }
        return false;
    }

    public boolean isValid() {
        return !TextUtils.isEmpty(this.poiId);
    }

    public List<Position> getPositionInAddress() {
        List<SearchPoiPosition> list = this.position;
        if (list == null) {
            return null;
        }
        for (SearchPoiPosition searchPoiPosition : list) {
            if (searchPoiPosition.isPoiAddress()) {
                return searchPoiPosition.position;
            }
        }
        return null;
    }

    public List<Position> getPositionInName() {
        List<SearchPoiPosition> list = this.position;
        if (list == null) {
            return null;
        }
        for (SearchPoiPosition searchPoiPosition : list) {
            if (searchPoiPosition.isPoiName()) {
                return searchPoiPosition.position;
            }
        }
        return null;
    }

    public void setAdminArea(boolean z) {
        this.isAdminArea = z;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setBgColorImg(UrlModel urlModel) {
        this.bgColorImg = urlModel;
    }

    public void setBrandId(String str) {
        this.brandId = str;
    }

    public void setBusinessAreaName(String str) {
        this.businessAreaName = str;
    }

    public void setCapsuleColor(String str) {
        this.capsuleColor = str;
    }

    public void setCollectCount(long j) {
        this.collectCount = j;
    }

    public void setCollectShowText(String str) {
        this.collectShowText = str;
    }

    public void setCollectStatus(long j) {
        this.collectStatus = j;
    }

    public void setCommentLabel(String str) {
        this.commentLabel = str;
    }

    public void setCost(double d) {
        this.cost = d;
    }

    public void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public void setCoverRGB(String str) {
        this.coverRGB = str;
    }

    public void setDetailRank(String str) {
        this.detailRank = str;
    }

    public void setDistance(String str) {
        this.distance = str;
    }

    public void setDitoSchema(PoiSchema poiSchema) {
        this.ditoSchema = poiSchema;
    }

    public void setDriving(String str) {
        this.driving = str;
    }

    public void setFavRstImg(UrlModel urlModel) {
        this.favRstImg = urlModel;
    }

    public void setFloor(String str) {
        this.floor = str;
    }

    public void setGenre(String str) {
        this.genre = str;
    }

    public void setHasRecommendFeedRankBar(boolean z) {
        this.hasRecommendFeedRankBar = z;
    }

    public void setHue(Integer num) {
        this.hue = num;
    }

    public void setImageCount(Integer num) {
        this.imageCount = num;
    }

    public SimplePoiInfoStruct setIndex(String str) {
        this.index = str;
        return this;
    }

    public void setIpName(String str) {
        this.ipName = str;
    }

    public void setIpTheme(String str) {
        this.ipTheme = str;
    }

    public void setLatitude(String str) {
        this.latitude = str;
    }

    public void setLeaderboardType(String str) {
        this.leaderboardType = str;
    }

    public void setLongitude(String str) {
        this.longitude = str;
    }

    public void setLynxUrl(String str) {
        this.lynxUrl = str;
    }

    public void setMinDiscount(double d) {
        this.minDiscount = d;
    }

    public void setOptionName(String str) {
        this.optionName = str;
    }

    public void setPoiActivityFlag(UrlModel urlModel) {
        this.poiActivityFlag = urlModel;
    }

    public void setPoiAddress(PoiAddress poiAddress) {
        this.poiAddress = poiAddress;
    }

    public void setPoiBackendType(PoiBackendType poiBackendType) {
        this.poiBackendType = poiBackendType;
    }

    public void setPoiDetailSchema(String str) {
        this.poiDetailSchema = str;
    }

    public void setPoiId(String str) {
        this.poiId = str;
    }

    public void setPoiName(String str) {
        this.poiName = str;
    }

    public void setPoiRankDesc(String str) {
        this.poiRankDesc = str;
    }

    public void setPoiServiceButtonStruct(PoiServiceButtonStruct poiServiceButtonStruct) {
        this.poiServiceButtonStruct = poiServiceButtonStruct;
    }

    public void setPoiServiceFlags(List<PoiServiceFlag> list) {
        this.poiServiceFlags = list;
    }

    public void setPoiSpuOverDate(int i) {
        this.poiSpuOverDate = i;
    }

    public void setPoiSpuStatusDesc(String str) {
        this.poiSpuStatusDesc = str;
    }

    public void setPoiVideo(PoiVideoWrapper poiVideoWrapper) {
        this.poiVideo = poiVideoWrapper;
    }

    public void setPoiVoucher(String str) {
        this.poiVoucher = str;
    }

    public void setPopularity(String str) {
        this.popularity = str;
    }

    public void setPosition(List<SearchPoiPosition> list) {
        this.position = list;
    }

    public void setProjectionColor(String str) {
        this.projectionColor = str;
    }

    public void setRankCode(String str) {
        this.rankCode = str;
    }

    public void setRankPoiDistrict(String str) {
        this.rankPoiDistrict = str;
    }

    public void setRankScore(long j) {
        this.rankScore = j;
    }

    public void setRankUrl(String str) {
        this.rankUrl = str;
    }

    public void setRating(double d) {
        this.rating = d;
    }

    public void setRecommendTags(List<String> list) {
        this.recommendTags = list;
    }

    public void setRecommendText(NearbyPoiCardRecommendText nearbyPoiCardRecommendText) {
        this.recommendText = nearbyPoiCardRecommendText;
    }

    public void setRecommendedScore(float f) {
        this.recommendedScore = f;
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setServiceIcon(ServiceIconStruct serviceIconStruct) {
        this.serviceIcon = serviceIconStruct;
    }

    public void setSortId(String str) {
        this.sortId = str;
    }

    public void setSpuInfos(List<SimpleSpuInfoStruct> list) {
        this.spuInfos = list;
    }

    public void setTab(String str) {
        this.tab = str;
    }

    public void setVoucherReleaseAreas(List<String> list) {
        this.voucherReleaseAreas = list;
    }

    public static String convertTrackerIndex(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return String.valueOf(Integer.parseInt(str) - 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.p.SimplePoiInfoStruct", "convertTrackerIndex", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimplePoiInfoStruct)) {
            return false;
        }
        return C709902j8.LIZ(this.poiId, ((SimplePoiInfoStruct) obj).poiId);
    }

    public SimplePoiInfoStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        this.poiId = parcel.readString();
        this.poiName = parcel.readString();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.poiActivityFlag = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.longitude = parcel.readString();
        this.latitude = parcel.readString();
        this.rating = parcel.readDouble();
        this.cost = parcel.readDouble();
        this.businessAreaName = parcel.readString();
        this.optionName = parcel.readString();
        this.poiRankDesc = parcel.readString();
        this.poiVoucher = parcel.readString();
        this.poiAddress = (PoiAddress) parcel.readParcelable(PoiAddress.class.getClassLoader());
        this.trackerParams = parcel.readString();
        this.distance = parcel.readString();
        this.rankScore = parcel.readLong();
        this.collectCount = parcel.readLong();
        this.collectStatus = parcel.readLong();
        this.voucherReleaseAreas = parcel.createStringArrayList();
        this.poiBackendType = (PoiBackendType) parcel.readParcelable(PoiBackendType.class.getClassLoader());
        this.poiServiceFlags = parcel.createTypedArrayList(PoiServiceFlag.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isAdminArea = z;
        this.commentLabel = parcel.readString();
        this.recommendTags = parcel.createStringArrayList();
        this.floor = parcel.readString();
        this.ditoSchema = (PoiSchema) parcel.readParcelable(PoiSchema.class.getClassLoader());
        this.driving = parcel.readString();
        this.popularity = parcel.readString();
        this.poiRankScoreDesc = parcel.readString();
        this.poiRankScoreIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.favRstImg = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.coverRGB = parcel.readString();
        this.poiDetailSchema = parcel.readString();
        this.brandId = parcel.readString();
        this.recommendText = (NearbyPoiCardRecommendText) parcel.readParcelable(NearbyPoiCardRecommendText.class.getClassLoader());
        this.collectShowText = parcel.readString();
        this.spuInfos = parcel.createTypedArrayList(SimpleSpuInfoStruct.CREATOR);
        this.serviceIcon = (ServiceIconStruct) parcel.readParcelable(ServiceIconStruct.class.getClassLoader());
        this.coverMaskings = parcel.createStringArrayList();
        this.recommendedScore = parcel.readFloat();
        this.minDiscount = parcel.readDouble();
        this.bgColorImg = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.bgColor = parcel.readString();
        this.capsuleColor = parcel.readString();
        this.projectionColor = parcel.readString();
        this.lynxUrl = parcel.readString();
        this.poiVideo = (PoiVideoWrapper) parcel.readParcelable(PoiVideoWrapper.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.imageCount = null;
        } else {
            this.imageCount = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.hue = null;
        } else {
            this.hue = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isCity = z2;
        this.index = parcel.readString();
        this.poiServiceButtonStruct = (PoiServiceButtonStruct) parcel.readParcelable(PoiServiceButtonStruct.class.getClassLoader());
        this.rankUrl = parcel.readString();
        this.rankCode = parcel.readString();
        this.genre = parcel.readString();
        this.tab = parcel.readString();
        this.detailRank = parcel.readString();
        this.leaderboardType = parcel.readString();
        this.ipName = parcel.readString();
        this.ipTheme = parcel.readString();
        this.rankPoiDistrict = parcel.readString();
        this.hasRecommendFeedRankBar = parcel.readByte() != 0;
        this.sortId = parcel.readString();
        this.poiSpuOverDate = parcel.readInt();
        this.poiSpuStatusDesc = parcel.readString();
        this.viewCount = parcel.readLong();
        this.position = parcel.createTypedArrayList(SearchPoiPosition.CREATOR);
        this.requestId = parcel.readString();
    }
}
