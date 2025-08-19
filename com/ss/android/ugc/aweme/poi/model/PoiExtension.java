package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public class PoiExtension implements Serializable {

    @SerializedName("album_page_style")
    public int albumPageStyle;

    @SerializedName("cost")
    public String cost;

    @SerializedName("fav_rst_url")
    public String favoriteRestaurantUrl;

    @SerializedName("gallery_bottom_lynx_schema")
    public String galleryBottomLynx;

    @SerializedName("gallery_header_lynx_schema")
    public String galleryHeaderLynx;

    @SerializedName("has_upload_image_permission")
    public boolean hasUploadImagePermission;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public HeadVideoStrict headVideo;

    @SerializedName("highlight_desc")
    public String highlightDesc;

    @SerializedName("i18n_cost")
    public String i18nCost;

    @SerializedName("open_time")
    public String open_time;

    @SerializedName("overseas")
    public PoiOverseasStruct overseasStruct;

    @SerializedName("photo_info_string")
    public List<String> photoInfoForLynx;

    @SerializedName("photos")
    public List<PoiPhoto> photos;

    @SerializedName("photos_report_schema")
    public String photosReportSchema;

    @SerializedName("pic_total_count")
    public int picTotalCount;

    @SerializedName("poi_activity_info")
    public PoiActivityInfo poiActivityInfo;

    @SerializedName("chain_brand_entry")
    public PoiChainBrand poiChainBrand;

    @SerializedName("poi_class_rank")
    public PoiClassRankStruct poiClassRank;

    @SerializedName("poi_exposed_spu")
    public PoiExposedSpu poiExposedSpu;

    @SerializedName("poi_ranks")
    public List<Object> poiRankStructs;

    @SerializedName("poi_spu_shelf")
    public PoiSpuShelf poiSpuShelf;

    @SerializedName("tag_rate_card")
    public PoiTagRateCardStruct poiTagRateCardStruct;

    @SerializedName("rank_desc")
    public String rankDesc;

    @SerializedName("show_merchant_fix_prompt")
    public boolean showMerchantFixPrompt;

    @SerializedName("sub_type")
    public String subType;

    @SerializedName("telephone")
    public String telephone;

    @SerializedName("valid")
    public boolean valid;

    public String getRankDesc() {
        PoiClassRankStruct poiClassRankStruct = this.poiClassRank;
        if (poiClassRankStruct != null) {
            return poiClassRankStruct.description;
        }
        return "";
    }
}
