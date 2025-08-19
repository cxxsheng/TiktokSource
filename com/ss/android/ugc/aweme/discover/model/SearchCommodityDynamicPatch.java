package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCommodityDynamicPatch extends DynamicPatch {

    @SerializedName("aweme_index")
    public int awemeIndex;
    public transient boolean b;
    public transient boolean c;
    public transient int d;

    @SerializedName("filtered_in_video_detail")
    public int filteredInVideoDetail;

    @SerializedName("is_downgrade")
    public Boolean isDowngrade;
    public String originSingleRawData;

    @SerializedName("pdp_info")
    public Map<String, String> pdpInfo;

    @SerializedName("preload_image")
    public List<String> preloadImage;

    @SerializedName("waterfall_layout_raw_data")
    public String waterfallLayoutRawData;

    @SerializedName("waterfall_layout_schema")
    public String waterfallLayoutSchema;
    public String waterfallLayoutSchemaSingle;

    public final int getAwemeIndex() {
        return this.awemeIndex;
    }

    public final int getFilteredInVideoDetail() {
        return this.filteredInVideoDetail;
    }

    public final boolean getHasSideBar() {
        return this.c;
    }

    public final String getOriginSingleRawData() {
        return this.originSingleRawData;
    }

    public final Map<String, String> getPdpInfo() {
        return this.pdpInfo;
    }

    public final List<String> getPreloadImage() {
        return this.preloadImage;
    }

    public final int getSubBoardWidth() {
        return this.d;
    }

    public final String getWaterfallLayoutRawData() {
        return this.waterfallLayoutRawData;
    }

    public final String getWaterfallLayoutSchema() {
        return this.waterfallLayoutSchema;
    }

    public final String getWaterfallLayoutSchemaSingle() {
        return this.waterfallLayoutSchemaSingle;
    }

    public final Boolean isDowngrade() {
        return this.isDowngrade;
    }

    public final boolean isTopSectionView() {
        return this.b;
    }

    public SearchCommodityDynamicPatch() {
        this(0, null, 0, null, null, null, Boolean.FALSE, null);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch
    public SearchCommodityDynamicPatch clone() {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch");
        return (SearchCommodityDynamicPatch) objClone;
    }

    public final void useSingleRawData() {
        String str = this.originSingleRawData;
        if (str == null) {
            this.originSingleRawData = getRawData();
        } else {
            setRawData(str);
        }
    }

    public final void useWaterfallRawData() {
        if (this.originSingleRawData == null) {
            this.originSingleRawData = getRawData();
        }
        String str = this.waterfallLayoutRawData;
        if (str != null) {
            setRawData(str);
        }
    }

    public final void setAwemeIndex(int i) {
        this.awemeIndex = i;
    }

    public final void setDowngrade(Boolean bool) {
        this.isDowngrade = bool;
    }

    public final void setFilteredInVideoDetail(int i) {
        this.filteredInVideoDetail = i;
    }

    public final void setHasSideBar(boolean z) {
        this.c = z;
    }

    public final void setOriginSingleRawData(String str) {
        this.originSingleRawData = str;
    }

    public final void setPdpInfo(Map<String, String> map) {
        this.pdpInfo = map;
    }

    public final void setPreloadImage(List<String> list) {
        this.preloadImage = list;
    }

    public final void setSubBoardWidth(int i) {
        this.d = i;
    }

    public final void setTopSectionView(boolean z) {
        this.b = z;
    }

    public final void setWaterfallLayoutRawData(String str) {
        this.waterfallLayoutRawData = str;
    }

    public final void setWaterfallLayoutSchema(String str) {
        this.waterfallLayoutSchema = str;
    }

    public final void setWaterfallLayoutSchemaSingle(String str) {
        this.waterfallLayoutSchemaSingle = str;
    }

    public final void updateOriginSingleRawData(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.originSingleRawData = data;
    }

    public SearchCommodityDynamicPatch(int i, String str, int i2, String str2, List<String> list, Map<String, String> map, Boolean bool, String str3) {
        this.awemeIndex = i;
        this.waterfallLayoutSchema = str;
        this.filteredInVideoDetail = i2;
        this.waterfallLayoutRawData = str2;
        this.preloadImage = list;
        this.pdpInfo = map;
        this.isDowngrade = bool;
        this.waterfallLayoutSchemaSingle = str3;
    }
}
