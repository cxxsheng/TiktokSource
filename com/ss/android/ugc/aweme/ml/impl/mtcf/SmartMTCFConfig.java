package com.ss.android.ugc.aweme.ml.impl.mtcf;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public final class SmartMTCFConfig extends SmartSceneConfig {

    @SerializedName("convert_curve_config")
    public ConvertCurveConfig convertCurveConfig;

    @SerializedName("convert_curve_for_test")
    public boolean convertCurveForTest;

    @SerializedName("trigger_by_default")
    public boolean triggerByDefault;

    @SerializedName("trigger_event_type")
    public List<String> triggerEventType;

    @SerializedName("use_buffered_params")
    public boolean useBufferedParams;

    public static final class ConvertCurveConfig {

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("enable_merge")
        public boolean enableMerge;

        @SerializedName("filter_abnormal")
        public boolean filterAbnormal;

        @SerializedName("play_time_bucket")
        public List<Long> playTimeBucket;

        @SerializedName("play_time_bucket_name")
        public List<String> playTimeBucketName;

        @SerializedName("play_time_group_name")
        public String playTimeGroupName;

        @SerializedName("scale_min")
        public float scaleMin;

        @SerializedName("merge_weight")
        public float mergeWeight = 0.5f;

        @SerializedName("shape_min")
        public float shapeMin = 0.01f;

        @SerializedName("shape_max")
        public float shapeMax = 1.5f;

        @SerializedName("scale_max")
        public float scaleMax = 1000000.0f;

        public final boolean getEnable() {
            return this.enable;
        }

        public final boolean getEnableMerge() {
            return this.enableMerge;
        }

        public final boolean getFilterAbnormal() {
            return this.filterAbnormal;
        }

        public final float getMergeWeight() {
            return this.mergeWeight;
        }

        public final List<Long> getPlayTimeBucket() {
            return this.playTimeBucket;
        }

        public final List<String> getPlayTimeBucketName() {
            return this.playTimeBucketName;
        }

        public final String getPlayTimeGroupName() {
            return this.playTimeGroupName;
        }

        public final float getScaleMax() {
            return this.scaleMax;
        }

        public final float getScaleMin() {
            return this.scaleMin;
        }

        public final float getShapeMax() {
            return this.shapeMax;
        }

        public final float getShapeMin() {
            return this.shapeMin;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setEnableMerge(boolean z) {
            this.enableMerge = z;
        }

        public final void setFilterAbnormal(boolean z) {
            this.filterAbnormal = z;
        }

        public final void setMergeWeight(float f) {
            this.mergeWeight = f;
        }

        public final void setPlayTimeBucket(List<Long> list) {
            this.playTimeBucket = list;
        }

        public final void setPlayTimeBucketName(List<String> list) {
            this.playTimeBucketName = list;
        }

        public final void setPlayTimeGroupName(String str) {
            this.playTimeGroupName = str;
        }

        public final void setScaleMax(float f) {
            this.scaleMax = f;
        }

        public final void setScaleMin(float f) {
            this.scaleMin = f;
        }

        public final void setShapeMax(float f) {
            this.shapeMax = f;
        }

        public final void setShapeMin(float f) {
            this.shapeMin = f;
        }
    }

    public final ConvertCurveConfig getConvertCurveConfig() {
        return this.convertCurveConfig;
    }

    public final boolean getConvertCurveForTest() {
        return this.convertCurveForTest;
    }

    public final boolean getTriggerByDefault() {
        return this.triggerByDefault;
    }

    public final List<String> getTriggerEventType() {
        return this.triggerEventType;
    }

    public final boolean getUseBufferedParams() {
        return this.useBufferedParams;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartMTCFConfig() {
        setScene("smart_multi_task_client_feeds");
        this.outType = "multi_task";
        this.nextRealCnt = 5;
        this.triggerByDefault = true;
    }

    public final void setConvertCurveConfig(ConvertCurveConfig convertCurveConfig) {
        this.convertCurveConfig = convertCurveConfig;
    }

    public final void setConvertCurveForTest(boolean z) {
        this.convertCurveForTest = z;
    }

    public final void setTriggerByDefault(boolean z) {
        this.triggerByDefault = z;
    }

    public final void setTriggerEventType(List<String> list) {
        this.triggerEventType = list;
    }

    public final void setUseBufferedParams(boolean z) {
        this.useBufferedParams = z;
    }
}
