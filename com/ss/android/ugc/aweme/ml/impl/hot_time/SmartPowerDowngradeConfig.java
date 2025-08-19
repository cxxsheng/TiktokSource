package com.ss.android.ugc.aweme.ml.impl.hot_time;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartPowerDowngradeConfig extends SmartSceneConfig {

    @SerializedName("accumulation_day_gap")
    public int accumulationDayGap;

    @SerializedName("all_scene")
    public boolean allScene;

    @SerializedName("charge_temperature_threshold")
    public float chargeTemperatureThreshold;

    @SerializedName("confidence_weighted")
    public boolean confidenceWeighted;

    @SerializedName("hot_time_threshold")
    public float hotTimeThreshold;

    @SerializedName("only_weekday")
    public boolean onlyWeekday;

    @SerializedName("optimize_by_temperature")
    public boolean optimizeByTemperature;

    @SerializedName("record_enable")
    public boolean recordEnable;

    @SerializedName("report_sample_rate")
    public float reportSampleRate;

    @SerializedName("safe_level_threshold_list_down")
    public List<Integer> safeLevelThresholdListDown;

    @SerializedName("safe_level_threshold_list_sub")
    public List<Integer> safeLevelThresholdListSub;

    @SerializedName("safe_level_threshold_list_up")
    public List<Integer> safeLevelThresholdListUp;

    @SerializedName("skip_time_gap")
    public long skipTimeGap;

    @SerializedName("task_mode")
    public int taskMode;

    @SerializedName("temperature_weighted")
    public boolean temperatureWeighted;

    @SerializedName("trigger_level")
    public int triggerLevel;

    @SerializedName("trigger_once")
    public boolean triggerOnce;

    @SerializedName("habit_update_day_count")
    public int updateDayCount;

    public final int getAccumulationDayGap() {
        return this.accumulationDayGap;
    }

    public final boolean getAllScene() {
        return this.allScene;
    }

    public final float getChargeTemperatureThreshold() {
        return this.chargeTemperatureThreshold;
    }

    public final boolean getConfidenceWeighted() {
        return this.confidenceWeighted;
    }

    public final float getHotTimeThreshold() {
        return this.hotTimeThreshold;
    }

    public final boolean getOnlyWeekday() {
        return this.onlyWeekday;
    }

    public final boolean getOptimizeByTemperature() {
        return this.optimizeByTemperature;
    }

    public final boolean getRecordEnable() {
        return this.recordEnable;
    }

    public final float getReportSampleRate() {
        return this.reportSampleRate;
    }

    public final List<Integer> getSafeLevelThresholdListDown() {
        return this.safeLevelThresholdListDown;
    }

    public final List<Integer> getSafeLevelThresholdListSub() {
        return this.safeLevelThresholdListSub;
    }

    public final List<Integer> getSafeLevelThresholdListUp() {
        return this.safeLevelThresholdListUp;
    }

    public final long getSkipTimeGap() {
        return this.skipTimeGap;
    }

    public final int getTaskMode() {
        return this.taskMode;
    }

    public final boolean getTemperatureWeighted() {
        return this.temperatureWeighted;
    }

    public final int getTriggerLevel() {
        return this.triggerLevel;
    }

    public final boolean getTriggerOnce() {
        return this.triggerOnce;
    }

    public final int getUpdateDayCount() {
        return this.updateDayCount;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartPowerDowngradeConfig() {
        setScene("smart_power_downgrade_service");
        this.outType = "regression";
        this.runDelay = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.runTimeGap = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.accumulationDayGap = 4;
        this.updateDayCount = 3;
        this.onlyWeekday = true;
        this.skipTimeGap = 180000L;
        this.reportSampleRate = 0.9f;
        this.chargeTemperatureThreshold = 39.0f;
        this.hotTimeThreshold = 0.8f;
        this.safeLevelThresholdListUp = CollectionsKt__CollectionsKt.emptyList();
        this.safeLevelThresholdListDown = CollectionsKt__CollectionsKt.emptyList();
        this.safeLevelThresholdListSub = CollectionsKt__CollectionsKt.emptyList();
        this.triggerLevel = 30;
    }

    public final void setAccumulationDayGap(int i) {
        this.accumulationDayGap = i;
    }

    public final void setAllScene(boolean z) {
        this.allScene = z;
    }

    public final void setChargeTemperatureThreshold(float f) {
        this.chargeTemperatureThreshold = f;
    }

    public final void setConfidenceWeighted(boolean z) {
        this.confidenceWeighted = z;
    }

    public final void setHotTimeThreshold(float f) {
        this.hotTimeThreshold = f;
    }

    public final void setOnlyWeekday(boolean z) {
        this.onlyWeekday = z;
    }

    public final void setOptimizeByTemperature(boolean z) {
        this.optimizeByTemperature = z;
    }

    public final void setRecordEnable(boolean z) {
        this.recordEnable = z;
    }

    public final void setReportSampleRate(float f) {
        this.reportSampleRate = f;
    }

    public final void setSkipTimeGap(long j) {
        this.skipTimeGap = j;
    }

    public final void setTaskMode(int i) {
        this.taskMode = i;
    }

    public final void setTemperatureWeighted(boolean z) {
        this.temperatureWeighted = z;
    }

    public final void setTriggerLevel(int i) {
        this.triggerLevel = i;
    }

    public final void setTriggerOnce(boolean z) {
        this.triggerOnce = z;
    }

    public final void setUpdateDayCount(int i) {
        this.updateDayCount = i;
    }

    public final void setSafeLevelThresholdListDown(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.safeLevelThresholdListDown = list;
    }

    public final void setSafeLevelThresholdListSub(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.safeLevelThresholdListSub = list;
    }

    public final void setSafeLevelThresholdListUp(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.safeLevelThresholdListUp = list;
    }
}
