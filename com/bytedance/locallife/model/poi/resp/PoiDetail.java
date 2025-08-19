package com.bytedance.locallife.model.poi.resp;

import com.bytedance.locallife.common.adapter.StringJsonAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiDetailApiDuration;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes32.dex */
public class PoiDetail implements Serializable {

    @SerializedName("ab_map")
    public PoiServerAbmap abMap;

    @SerializedName("actual_source_type")
    public int actualSourceType;

    @SerializedName("body_in_container_offset")
    public PoiDistanceModel bodyInContainerOffset;

    @SerializedName("collect_text_config")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public CollectTextConfig collectTextConfig;

    @SerializedName("enable_fling")
    public Boolean enableFling;

    @SerializedName("enable_over_scroll")
    public Boolean enableOverScroll;

    @SerializedName("expand_offset")
    public PoiDistanceModel expandOffset;

    @SerializedName("fast_close_coefficient")
    public Float fastCloseCoefficient;

    @SerializedName("has_mp_spu")
    public boolean hasMpSpu;

    @SerializedName("is_intention_page")
    public int isIntentionPage;

    @SerializedName("lynx_common_data")
    public String lynxCommonData;

    @SerializedName("detail_api_duration")
    public PoiDetailApiDuration mPoiDetailApiDuration;

    @SerializedName("max_unfold_offset")
    public PoiDistanceModel maxUnfoldOffset;

    @SerializedName("must_close_to_half")
    public Boolean mustCloseToHalf;

    @SerializedName("poi_industry_skin_config")
    public HashMap<String, JsonObject> pageSkinStyle;

    @SerializedName("poi_distance_bury")
    public long poiDistanceBury = -1;

    @SerializedName("poi_ext")
    public PoiExtension poiExtension;

    @SerializedName("auto_open_service")
    public PoiServiceEntryStruct poiServiceEntryStruct;

    @SerializedName("poi_info")
    public PoiStruct poiStruct;

    @SerializedName("product_info")
    public PoiProductInfo productInfo;

    @SerializedName("scroll_offset_to_unfold")
    public Integer scrollOffsetToUnfold;

    @SerializedName("slow_close_percent")
    public Float slowClosePercent;

    @SerializedName("top_offset")
    public PoiDistanceModel topOffset;

    public PoiDistanceModel getBodyInContainerOffset() {
        return this.bodyInContainerOffset;
    }

    public Boolean getEnableFling() {
        return this.enableFling;
    }

    public Boolean getEnableOverScroll() {
        return this.enableOverScroll;
    }

    public PoiDistanceModel getExpandOffset() {
        return this.expandOffset;
    }

    public Float getFastCloseCoefficient() {
        return this.fastCloseCoefficient;
    }

    public String getLynxCommonData() {
        return this.lynxCommonData;
    }

    public PoiDistanceModel getMaxUnfoldOffset() {
        return this.maxUnfoldOffset;
    }

    public Boolean getMustCloseToHalf() {
        return this.mustCloseToHalf;
    }

    public HashMap<String, JsonObject> getPageSkinStyle() {
        return this.pageSkinStyle;
    }

    public Integer getScrollOffsetToUnfold() {
        return this.scrollOffsetToUnfold;
    }

    public Float getSlowClosePercent() {
        return this.slowClosePercent;
    }

    public PoiDistanceModel getTopOffset() {
        return this.topOffset;
    }

    public String getBackendType() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct == null) {
            return null;
        }
        return poiStruct.getBackendTypeCode();
    }

    public String getCityCode() {
        Address address;
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct != null && (address = poiStruct.address) != null) {
            return address.cityCode;
        }
        return null;
    }

    public String getPoiId() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct == null) {
            return "";
        }
        return poiStruct.getPoiId();
    }

    public String getPoiName() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct == null) {
            return "";
        }
        return poiStruct.getPoiName();
    }

    public boolean isCollected() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct != null && poiStruct.getCollectStatus() == 1) {
            return true;
        }
        return false;
    }

    public boolean isNoMargin() {
        PoiServerAbmap poiServerAbmap = this.abMap;
        if (poiServerAbmap == null || 1 != poiServerAbmap.getNoMargin()) {
            return false;
        }
        return true;
    }

    public void setBodyInContainerOffset(PoiDistanceModel poiDistanceModel) {
        this.bodyInContainerOffset = poiDistanceModel;
    }

    public void setEnableFling(Boolean bool) {
        this.enableFling = bool;
    }

    public void setEnableOverScroll(Boolean bool) {
        this.enableOverScroll = bool;
    }

    public void setExpandOffset(PoiDistanceModel poiDistanceModel) {
        this.expandOffset = poiDistanceModel;
    }

    public void setFastCloseCoefficient(Float f) {
        this.fastCloseCoefficient = f;
    }

    public void setMaxUnfoldOffset(PoiDistanceModel poiDistanceModel) {
        this.maxUnfoldOffset = poiDistanceModel;
    }

    public void setMustCloseToHalf(Boolean bool) {
        this.mustCloseToHalf = bool;
    }

    public void setScrollOffsetToUnfold(Integer num) {
        this.scrollOffsetToUnfold = num;
    }

    public void setSlowClosePercent(Float f) {
        this.slowClosePercent = f;
    }

    public void setTopOffset(PoiDistanceModel poiDistanceModel) {
        this.topOffset = poiDistanceModel;
    }
}
