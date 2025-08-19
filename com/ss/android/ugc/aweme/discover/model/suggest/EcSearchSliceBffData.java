package com.ss.android.ugc.aweme.discover.model.suggest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class EcSearchSliceBffData implements Serializable {

    @SerializedName("item_height")
    public int itemHeight = 44;

    @SerializedName("slice_name")
    public String sliceName = "";

    @SerializedName("slice_inhouse_url")
    public String sliceInHouseUrl = "";

    @SerializedName("slice_online_url")
    public String sliceOnlineUrl = "";

    @SerializedName("view_holder_type")
    public int viewHolderType = 3;

    @SerializedName("trending_event_params")
    public HashMap<String, Object> trendingEventParams = new HashMap<>();

    @SerializedName("raw_data")
    public HashMap<String, Object> rawData = new HashMap<>();

    public final int getItemHeight() {
        return this.itemHeight;
    }

    public final HashMap<String, Object> getRawData() {
        return this.rawData;
    }

    public final String getSliceInHouseUrl() {
        return this.sliceInHouseUrl;
    }

    public final String getSliceName() {
        return this.sliceName;
    }

    public final String getSliceOnlineUrl() {
        return this.sliceOnlineUrl;
    }

    public final HashMap<String, Object> getTrendingEventParams() {
        return this.trendingEventParams;
    }

    public final int getViewHolderType() {
        return this.viewHolderType;
    }

    public final void setItemHeight(int i) {
        this.itemHeight = i;
    }

    public final void setViewHolderType(int i) {
        this.viewHolderType = i;
    }

    public final void setRawData(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.rawData = map;
    }

    public final void setSliceInHouseUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sliceInHouseUrl = str;
    }

    public final void setSliceName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sliceName = str;
    }

    public final void setSliceOnlineUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sliceOnlineUrl = str;
    }

    public final void setTrendingEventParams(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.trendingEventParams = map;
    }
}
