package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.ml.ab.AITrainConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class SmartSceneConfig implements Parcelable {
    public static final Parcelable.Creator<SmartSceneConfig> CREATOR = new C445510HSg(SmartSceneConfig.class);
    public SmartServiceConfig _batchCommonFeaturesSceneConfig;
    public SmartServiceConfig _realTrackSceneConfig;

    @SerializedName("anchor_filters")
    public AnchorFilterConfig anchorFilters;

    @SerializedName("batch_common_features")
    public InputFeaturesConfig batchCommonFeatures;

    @SerializedName("block_time_list")
    public List<BlockTimeConfigItem> blockTimeList;

    @SerializedName("debug")
    public boolean debug;

    @SerializedName("degrade")
    public DegradeConfig degrade;

    @SerializedName("disable")
    public boolean disable;

    @SerializedName("dynamic_init_type")
    public String dynamicInitType;
    public JsonObject dynamicOriginJsonConfig;

    @SerializedName("features")
    public InputFeaturesConfig features;

    @SerializedName("filters")
    public PortraitFilterConfig filters;

    @SerializedName("monitor")
    public SmartSceneMonitorConfig monitor;

    @SerializedName(alternate = {"real_next_count", "real_wait_cnt"}, value = "next_real_cnt")
    public int nextRealCnt;

    @SerializedName("open_for_track")
    public boolean openForTrack;

    @SerializedName("out_type")
    public String outType;

    @SerializedName("performance")
    public SmartScenePerformanceConfig performance;

    @SerializedName("preload_env_delay")
    public int preloadEnvDelay;

    @SerializedName(alternate = {"real_config"}, value = "real_features")
    public InputFeaturesConfig realConfig;

    @SerializedName(alternate = {"report_config"}, value = "real_feature_keys")
    public String realFeatureKeys;

    @SerializedName("real_trigger_config")
    public TriggerConfig realTriggerConfig;

    @SerializedName("real_trigger")
    public int realTriggerType;

    @SerializedName("real_unique")
    public boolean realUnique;

    @SerializedName("result_to_feed_info")
    public int resultToFeedInfo;

    @SerializedName("result_to_portrait")
    public int resultToPortrait;

    @SerializedName(alternate = {"delay", "delay_ms"}, value = "run_delay")
    public long runDelay;

    @SerializedName(alternate = {"run_gap"}, value = "run_time_gap")
    public long runTimeGap;

    @SerializedName("run_trigger_config")
    public TriggerConfig runTriggerConfig;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("sdk")
    public SmartSdkConfig sdkConfig;

    @SerializedName("skip_count")
    public int skipCount;

    @SerializedName("threshold")
    public float threshold;

    @SerializedName("track")
    public OneSmartDataTrackConfig track;

    @SerializedName("track_ignore_out")
    public boolean trackIgnoreOut;

    @SerializedName("training")
    public AITrainConfig training;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final AnchorFilterConfig getAnchorFilters() {
        return this.anchorFilters;
    }

    public final InputFeaturesConfig getBatchCommonFeatures() {
        return this.batchCommonFeatures;
    }

    public final List<BlockTimeConfigItem> getBlockTimeList() {
        return this.blockTimeList;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final DegradeConfig getDegrade() {
        return this.degrade;
    }

    public final boolean getDisable() {
        return this.disable;
    }

    public final String getDynamicInitType() {
        return this.dynamicInitType;
    }

    public final JsonObject getDynamicOriginJsonConfig() {
        return this.dynamicOriginJsonConfig;
    }

    public final InputFeaturesConfig getFeatures() {
        return this.features;
    }

    public final PortraitFilterConfig getFilters() {
        return this.filters;
    }

    public final SmartSceneMonitorConfig getMonitor() {
        return this.monitor;
    }

    public final boolean getOpenForTrack() {
        return this.openForTrack;
    }

    public final SmartScenePerformanceConfig getPerformance() {
        return this.performance;
    }

    public final int getPreloadEnvDelay() {
        return this.preloadEnvDelay;
    }

    public final InputFeaturesConfig getRealConfig() {
        return this.realConfig;
    }

    public final String getRealFeatureKeys() {
        return this.realFeatureKeys;
    }

    public final TriggerConfig getRealTriggerConfig() {
        return this.realTriggerConfig;
    }

    public final int getRealTriggerType() {
        return this.realTriggerType;
    }

    public final boolean getRealUnique() {
        return this.realUnique;
    }

    public final int getResultToFeedInfo() {
        return this.resultToFeedInfo;
    }

    public final int getResultToPortrait() {
        return this.resultToPortrait;
    }

    public final TriggerConfig getRunTriggerConfig() {
        return this.runTriggerConfig;
    }

    public final String getScene() {
        return this.scene;
    }

    public final SmartSdkConfig getSdkConfig() {
        return this.sdkConfig;
    }

    public final OneSmartDataTrackConfig getTrack() {
        return this.track;
    }

    public final boolean getTrackIgnoreOut() {
        return this.trackIgnoreOut;
    }

    public final AITrainConfig getTraining() {
        return this.training;
    }

    public final boolean isDebugOpen() {
        return this.debug;
    }

    public String toString() {
        return super.toString();
    }

    public final boolean enableMonitor() {
        SmartSceneMonitorConfig smartSceneMonitorConfig = this.monitor;
        if (smartSceneMonitorConfig != null) {
            return smartSceneMonitorConfig.enableUser();
        }
        return false;
    }

    public SmartSceneConfig() {
        this.preloadEnvDelay = -1;
        this.threshold = 0.5f;
        this.realTriggerType = CameraPositionSearchWaitTime.DEFAULT;
        this.monitor = new SmartSceneMonitorConfig();
    }

    public final SmartServiceConfig getBatchCommonFeaturesServiceConfig() {
        InputFeaturesConfig inputFeaturesConfig;
        if (this._batchCommonFeaturesSceneConfig == null && (inputFeaturesConfig = this.batchCommonFeatures) != null) {
            SmartSceneConfig smartSceneConfig = new SmartSceneConfig();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.scene);
            sb.append("#batch");
            String strRelease = StringBuilderCache.release(sb);
            smartSceneConfig.scene = strRelease;
            smartSceneConfig.features = inputFeaturesConfig;
            this._batchCommonFeaturesSceneConfig = smartSceneConfig.toSmartServiceConfig(strRelease);
        }
        return this._batchCommonFeaturesSceneConfig;
    }

    public final SmartServiceConfig getRealTrackServiceConfig() {
        InputFeaturesConfig inputFeaturesConfig;
        if (this._realTrackSceneConfig == null && (inputFeaturesConfig = this.realConfig) != null) {
            SmartSceneConfig smartSceneConfig = new SmartSceneConfig();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.scene);
            sb.append("#real");
            String strRelease = StringBuilderCache.release(sb);
            smartSceneConfig.scene = strRelease;
            smartSceneConfig.features = inputFeaturesConfig;
            this._realTrackSceneConfig = smartSceneConfig.toSmartServiceConfig(strRelease);
        }
        return this._realTrackSceneConfig;
    }

    public final void setAnchorFilters(AnchorFilterConfig anchorFilterConfig) {
        this.anchorFilters = anchorFilterConfig;
    }

    public final void setBatchCommonFeatures(InputFeaturesConfig inputFeaturesConfig) {
        this.batchCommonFeatures = inputFeaturesConfig;
    }

    public final void setBlockTimeList(List<BlockTimeConfigItem> list) {
        this.blockTimeList = list;
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final void setDegrade(DegradeConfig degradeConfig) {
        this.degrade = degradeConfig;
    }

    public final void setDisable(boolean z) {
        this.disable = z;
    }

    public final void setDynamicInitType(String str) {
        this.dynamicInitType = str;
    }

    public final void setDynamicOriginJsonConfig(JsonObject jsonObject) {
        this.dynamicOriginJsonConfig = jsonObject;
    }

    public final void setFeatures(InputFeaturesConfig inputFeaturesConfig) {
        this.features = inputFeaturesConfig;
    }

    public final void setFilters(PortraitFilterConfig portraitFilterConfig) {
        this.filters = portraitFilterConfig;
    }

    public final void setMonitor(SmartSceneMonitorConfig smartSceneMonitorConfig) {
        this.monitor = smartSceneMonitorConfig;
    }

    public final void setOpenForTrack(boolean z) {
        this.openForTrack = z;
    }

    public final void setPerformance(SmartScenePerformanceConfig smartScenePerformanceConfig) {
        this.performance = smartScenePerformanceConfig;
    }

    public final void setPreloadEnvDelay(int i) {
        this.preloadEnvDelay = i;
    }

    public final void setRealConfig(InputFeaturesConfig inputFeaturesConfig) {
        this.realConfig = inputFeaturesConfig;
    }

    public final void setRealFeatureKeys(String str) {
        this.realFeatureKeys = str;
    }

    public final void setRealTriggerConfig(TriggerConfig triggerConfig) {
        this.realTriggerConfig = triggerConfig;
    }

    public final void setRealTriggerType(int i) {
        this.realTriggerType = i;
    }

    public final void setRealUnique(boolean z) {
        this.realUnique = z;
    }

    public final void setResultToFeedInfo(int i) {
        this.resultToFeedInfo = i;
    }

    public final void setResultToPortrait(int i) {
        this.resultToPortrait = i;
    }

    public final void setRunTriggerConfig(TriggerConfig triggerConfig) {
        this.runTriggerConfig = triggerConfig;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setSdkConfig(SmartSdkConfig smartSdkConfig) {
        this.sdkConfig = smartSdkConfig;
    }

    public final void setTrack(OneSmartDataTrackConfig oneSmartDataTrackConfig) {
        this.track = oneSmartDataTrackConfig;
    }

    public final void setTrackIgnoreOut(boolean z) {
        this.trackIgnoreOut = z;
    }

    public final void setTraining(AITrainConfig aITrainConfig) {
        this.training = aITrainConfig;
    }

    public final void setDisableMonitor(boolean z) {
        SmartSceneMonitorConfig smartSceneMonitorConfig = this.monitor;
        if (smartSceneMonitorConfig != null) {
            smartSceneMonitorConfig.setDisable(z);
        }
    }

    public final SmartServiceConfig toSmartServiceConfig(String str) {
        if (str != null) {
            this.scene = str;
        }
        if (this.scene == null) {
            new Throwable("toSmartServiceConfig has not config scene!");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ml#");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
        String strValueOf = this.scene;
        if (strValueOf == null) {
            strValueOf = String.valueOf(hashCode());
        }
        SmartServiceConfig smartServiceConfig = new SmartServiceConfig(strValueOf);
        smartServiceConfig.c = this;
        return smartServiceConfig;
    }

    public SmartSceneConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this.preloadEnvDelay = -1;
        this.threshold = 0.5f;
        this.realTriggerType = CameraPositionSearchWaitTime.DEFAULT;
        this.monitor = new SmartSceneMonitorConfig();
        this.scene = parcel.readString();
        this.dynamicInitType = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disable = z;
        this.skipCount = parcel.readInt();
        this.outType = parcel.readString();
        this.preloadEnvDelay = parcel.readInt();
        this.threshold = parcel.readFloat();
        this.runTimeGap = parcel.readLong();
        this.runDelay = parcel.readLong();
        this.runTriggerConfig = (TriggerConfig) parcel.readParcelable(TriggerConfig.class.getClassLoader());
        this.features = (InputFeaturesConfig) parcel.readParcelable(InputFeaturesConfig.class.getClassLoader());
        this.batchCommonFeatures = (InputFeaturesConfig) parcel.readParcelable(InputFeaturesConfig.class.getClassLoader());
        this.sdkConfig = (SmartSdkConfig) parcel.readParcelable(SmartSdkConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.openForTrack = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.trackIgnoreOut = z3;
        this.realTriggerType = parcel.readInt();
        this.realTriggerConfig = (TriggerConfig) parcel.readParcelable(TriggerConfig.class.getClassLoader());
        this.nextRealCnt = parcel.readInt();
        this.realConfig = (InputFeaturesConfig) parcel.readParcelable(InputFeaturesConfig.class.getClassLoader());
        this.realFeatureKeys = parcel.readString();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.realUnique = z4;
        this.resultToFeedInfo = parcel.readInt();
        this.resultToPortrait = parcel.readInt();
        this.track = (OneSmartDataTrackConfig) parcel.readParcelable(OneSmartDataTrackConfig.class.getClassLoader());
        this.filters = (PortraitFilterConfig) parcel.readParcelable(PortraitFilterConfig.class.getClassLoader());
        this.anchorFilters = (AnchorFilterConfig) parcel.readParcelable(AnchorFilterConfig.class.getClassLoader());
        this.blockTimeList = parcel.createTypedArrayList(BlockTimeConfigItem.CREATOR);
        SmartSceneMonitorConfig smartSceneMonitorConfigCreateFromParcel = SmartSceneMonitorConfig.CREATOR.createFromParcel(parcel);
        Intrinsics.checkNotNullExpressionValue(smartSceneMonitorConfigCreateFromParcel, "createFromParcel(...)");
        this.monitor = smartSceneMonitorConfigCreateFromParcel;
        this.performance = (SmartScenePerformanceConfig) parcel.readParcelable(SmartScenePerformanceConfig.class.getClassLoader());
        this.degrade = (DegradeConfig) parcel.readParcelable(DegradeConfig.class.getClassLoader());
        this.training = (AITrainConfig) parcel.readParcelable(AITrainConfig.class.getClassLoader());
        this.debug = parcel.readByte() != 0;
        this._realTrackSceneConfig = (SmartServiceConfig) parcel.readParcelable(SmartServiceConfig.class.getClassLoader());
        this.dynamicOriginJsonConfig = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        this._batchCommonFeaturesSceneConfig = (SmartServiceConfig) parcel.readParcelable(SmartServiceConfig.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.scene);
        parcel.writeString(this.dynamicInitType);
        parcel.writeByte(this.disable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.skipCount);
        parcel.writeString(this.outType);
        parcel.writeInt(this.preloadEnvDelay);
        parcel.writeFloat(this.threshold);
        parcel.writeLong(this.runTimeGap);
        parcel.writeLong(this.runDelay);
        parcel.writeParcelable(this.runTriggerConfig, i);
        parcel.writeParcelable(this.features, i);
        parcel.writeParcelable(this.batchCommonFeatures, i);
        parcel.writeParcelable(this.sdkConfig, i);
        parcel.writeByte(this.openForTrack ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.trackIgnoreOut ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.realTriggerType);
        parcel.writeParcelable(this.realTriggerConfig, i);
        parcel.writeInt(this.nextRealCnt);
        parcel.writeParcelable(this.realConfig, i);
        parcel.writeString(this.realFeatureKeys);
        parcel.writeByte(this.realUnique ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.resultToFeedInfo);
        parcel.writeInt(this.resultToPortrait);
        parcel.writeParcelable(this.track, i);
        parcel.writeParcelable(this.filters, i);
        parcel.writeParcelable(this.anchorFilters, i);
        parcel.writeTypedList(this.blockTimeList);
        SmartSceneMonitorConfig value = this.monitor;
        Intrinsics.checkNotNullParameter(value, "value");
        value.writeToParcel(parcel, i);
        parcel.writeParcelable(this.performance, i);
        parcel.writeParcelable(this.degrade, i);
        parcel.writeParcelable(this.training, i);
        parcel.writeByte(this.debug ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this._realTrackSceneConfig, i);
        parcel.writeParcelable(this.dynamicOriginJsonConfig, i);
        parcel.writeParcelable(this._batchCommonFeaturesSceneConfig, i);
    }

    public static /* synthetic */ SmartServiceConfig toSmartServiceConfig$default(SmartSceneConfig smartSceneConfig, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            return smartSceneConfig.toSmartServiceConfig(str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toSmartServiceConfig");
    }
}
