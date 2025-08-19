package com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.Common;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.SicilyCommon;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes47.dex */
public final class ShootPositionCommon {

    /* loaded from: classes40.dex */
    public static final class CoverThemeColor implements Serializable {
        public static final long serialVersionUID = 0;

        @SerializedName("first_color")
        public String firstColor;

        @SerializedName("second_color")
        public String secondColor;
    }

    /* loaded from: classes24.dex */
    public static final class IndexImage implements Serializable {
        public static final long serialVersionUID = 0;
        public SicilyCommon.SicilyUrlStruct image;
        public int index;

        @SerializedName("medium_image")
        public SicilyCommon.SicilyUrlStruct mediumImage;
    }

    /* loaded from: classes38.dex */
    public static final class LocationInfo implements Serializable {
        public static final long serialVersionUID = 0;
        public String city;

        @SerializedName("city_code")
        public String cityCode;
        public long distance;

        @SerializedName("location_text")
        public String locationText;

        @SerializedName("poi_address")
        public String poiAddress;

        @SerializedName("poi_id")
        public String poiId;

        @SerializedName("poi_latitude")
        public String poiLatitude;

        @SerializedName("poi_longitude")
        public String poiLongitude;

        @SerializedName("poi_name")
        public String poiName;
    }

    public static final class OperationLabel implements Serializable {
        public static final long serialVersionUID = 0;
        public String text;
    }

    public static final class ShootPosition implements Serializable {
        public static final long serialVersionUID = 0;

        @SerializedName("author_info")
        public Common.UserStruct authorInfo;

        @SerializedName("best_cover_url_list")
        public List<IndexImage> bestCoverUrlList;

        @SerializedName("business_info")
        public ShootPositionBusinessInfo businessInfo;

        @SerializedName("cover_theme_color")
        public CoverThemeColor coverThemeColor;

        @SerializedName("cover_url_list")
        public List<SicilyCommon.SicilyUrlStruct> coverUrlList;

        @SerializedName("cover_url_list_medium")
        public List<SicilyCommon.SicilyUrlStruct> coverUrlListMedium;

        @SerializedName("guide_list")
        public List<WalkGuide> guideList;
        public SicilyCommon.SicilyUrlStruct icon;
        public String id;

        @SerializedName("location_info")
        public LocationInfo locationInfo;

        @SerializedName("log_extra")
        public String logExtra;

        @SerializedName("mix_id_list")
        public List<String> mixIdList;

        @SerializedName("more_suggest")
        public ShootSuggestion moreSuggest;
        public String name;

        @SerializedName("nav_bar_icon")
        public SicilyCommon.SicilyUrlStruct navBarIcon;

        @SerializedName("operation_label")
        public OperationLabel operationLabel;

        @SerializedName("origin_cover_url_list_medium")
        public List<SicilyCommon.SicilyUrlStruct> originCoverUrlListMedium;

        @SerializedName("recommend_desc")
        public String recommendDesc;

        @SerializedName("shoot_suggest")
        public ShootSuggestion shootSuggest;
        public ShootPositionStats stats;

        @SerializedName("stats_label")
        public StatsLabel statsLabel;
    }

    /* loaded from: classes40.dex */
    public static final class ShootPositionBusinessInfo implements Serializable {
        public static final long serialVersionUID = 0;

        @SerializedName("business_text")
        public String businessText;

        @SerializedName("business_time")
        public String businessTime;
    }

    public static final class ShootPositionStats implements Serializable {
        public static final long serialVersionUID = 0;

        @SerializedName("collect_count")
        public int collectCount;

        @SerializedName("is_collected")
        public boolean isCollected;

        @SerializedName("is_reviewing")
        public boolean isReviewing;

        @SerializedName("play_count")
        public int playCount;

        @SerializedName("post_count")
        public int postCount;
        public int status;

        @SerializedName("total_like_cnt")
        public long totalLikeCnt;
    }

    public static final class ShootSuggestion implements Serializable {
        public static final long serialVersionUID = 0;

        @SerializedName("suggest_images")
        public List<SicilyCommon.SicilyUrlStruct> suggestImages;

        @SerializedName("suggest_images_thumb")
        public List<SicilyCommon.SicilyUrlStruct> suggestImagesThumb;

        @SerializedName("suggest_text")
        public String suggestText;
    }

    /* loaded from: classes24.dex */
    public static final class StatsLabel implements Serializable {
        public static final long serialVersionUID = 0;
        public String text;
    }

    /* loaded from: classes40.dex */
    public static final class WalkGuide implements Serializable {
        public static final long serialVersionUID = 0;

        @SerializedName("guide_image")
        public SicilyCommon.SicilyUrlStruct guideImage;

        @SerializedName("guide_image_thumb")
        public SicilyCommon.SicilyUrlStruct guideImageThumb;

        @SerializedName("guide_text")
        public String guideText;
    }
}
