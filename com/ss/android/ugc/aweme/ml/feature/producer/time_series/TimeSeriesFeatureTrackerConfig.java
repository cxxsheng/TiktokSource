package com.ss.android.ugc.aweme.ml.feature.producer.time_series;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TimeSeriesFeatureTrackerConfig {

    @SerializedName("cache_enable")
    public boolean cacheEnable;

    @SerializedName("feature_v2_list")
    public JsonObject featureV2List;

    @SerializedName("report_enable")
    public boolean reportEnable;

    @SerializedName("feature_tracker_enable")
    public final boolean featureTrackerEnable = true;

    @SerializedName("skip_time")
    public int skipTime = 10000;

    @SerializedName("delay_interval")
    public long delayInterval = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    @SerializedName("sample_interval")
    public long sampleInterval = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    @SerializedName("feature_list")
    public List<FeatureConfig> featureList = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("max_size")
    public int maxSize = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("max_day")
    public int maxDay = 7;

    @SerializedName("report_cache_size")
    public int reportCacheSize = 4;
    public final ArrayList<FeatureConfig> totalFeatureList = new ArrayList<>();
    public final HashSet<String> notReportFeatureList = new HashSet<>();

    public final boolean getCacheEnable() {
        return this.cacheEnable;
    }

    public final long getDelayInterval() {
        return this.delayInterval;
    }

    public final List<FeatureConfig> getFeatureList() {
        return this.featureList;
    }

    public final boolean getFeatureTrackerEnable() {
        return this.featureTrackerEnable;
    }

    public final JsonObject getFeatureV2List() {
        return this.featureV2List;
    }

    public final int getMaxDay() {
        return this.maxDay;
    }

    public final int getMaxSize() {
        return this.maxSize;
    }

    public final HashSet<String> getNotReportFeatureList() {
        return this.notReportFeatureList;
    }

    public final int getReportCacheSize() {
        return this.reportCacheSize;
    }

    public final boolean getReportEnable() {
        return this.reportEnable;
    }

    public final long getSampleInterval() {
        return this.sampleInterval;
    }

    public final int getSkipTime() {
        return this.skipTime;
    }

    public final ArrayList<FeatureConfig> getTotalFeatureList() {
        return this.totalFeatureList;
    }

    public String toString() {
        return super.toString();
    }

    public final boolean isTrackerEnable() {
        if (this.featureTrackerEnable && (!this.totalFeatureList.isEmpty())) {
            return true;
        }
        return false;
    }

    public final void buildTotalFeatureList$client_ai_impl_release() {
        JsonObject jsonObject;
        String asString;
        boolean asBoolean;
        JsonArray jsonArray;
        for (FeatureConfig featureConfig : this.featureList) {
            if (true ^ featureConfig.getFeatureList().isEmpty()) {
                this.totalFeatureList.add(featureConfig);
                if (!featureConfig.getNeedReport()) {
                    this.notReportFeatureList.addAll(featureConfig.getFeatureList());
                }
            }
        }
        JsonObject jsonObject2 = this.featureV2List;
        if (jsonObject2 != null) {
            Iterator<Map.Entry<String, JsonElement>> it = jsonObject2.entrySet().iterator();
            while (it.hasNext()) {
                JsonElement value = it.next().getValue();
                if ((value instanceof JsonObject) && (jsonObject = (JsonObject) value) != null) {
                    JsonElement jsonElement = jsonObject.get("producer_name");
                    if (!(jsonElement instanceof JsonPrimitive) || jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                        asString = "static";
                    }
                    JsonElement jsonElement2 = jsonObject.get("need_report");
                    if ((jsonElement2 instanceof JsonPrimitive) && jsonElement2 != null) {
                        asBoolean = jsonElement2.getAsBoolean();
                    } else {
                        asBoolean = true;
                    }
                    ArrayList arrayList = new ArrayList();
                    JsonElement jsonElement3 = jsonObject.get("feature_name_list");
                    if ((jsonElement3 instanceof JsonArray) && (jsonArray = (JsonArray) jsonElement3) != null) {
                        Iterator<JsonElement> it2 = jsonArray.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        while (it2.hasNext()) {
                            arrayList.add(it2.next().getAsString());
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        FeatureConfig featureConfig2 = new FeatureConfig();
                        featureConfig2.setProducerName(asString);
                        featureConfig2.setFeatureList(arrayList);
                        featureConfig2.setNeedReport(asBoolean);
                        this.totalFeatureList.add(featureConfig2);
                        if (!asBoolean) {
                            this.notReportFeatureList.addAll(arrayList);
                        }
                    }
                }
            }
        }
    }

    public final void setCacheEnable(boolean z) {
        this.cacheEnable = z;
    }

    public final void setDelayInterval(long j) {
        this.delayInterval = j;
    }

    public final void setFeatureV2List(JsonObject jsonObject) {
        this.featureV2List = jsonObject;
    }

    public final void setMaxDay(int i) {
        this.maxDay = i;
    }

    public final void setMaxSize(int i) {
        this.maxSize = i;
    }

    public final void setReportCacheSize(int i) {
        this.reportCacheSize = i;
    }

    public final void setReportEnable(boolean z) {
        this.reportEnable = z;
    }

    public final void setSampleInterval(long j) {
        this.sampleInterval = j;
    }

    public final void setSkipTime(int i) {
        this.skipTime = i;
    }

    public final void setFeatureList(List<FeatureConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.featureList = list;
    }
}
