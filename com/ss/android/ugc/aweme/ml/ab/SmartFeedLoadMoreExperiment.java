package com.ss.android.ugc.aweme.ml.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

@ABKey("feed_load_more_ml")
/* loaded from: classes36.dex */
public interface SmartFeedLoadMoreExperiment {

    public static class ExecuteCondition implements Parcelable {
        public static final Parcelable.Creator<ExecuteCondition> CREATOR = new C445510HSg(ExecuteCondition.class);

        @SerializedName("activate_proba")
        public float activateProba;

        @SerializedName("execute_count")
        public int executeCount;

        @SerializedName("labels")
        public List<String> labels;

        @SerializedName("net_speed_range")
        public List<NetSpeedConfig> netSpeedRange;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.executeCount);
            parcel.writeFloat(this.activateProba);
            parcel.writeStringList(this.labels);
            parcel.writeTypedList(this.netSpeedRange);
        }

        public ExecuteCondition() {
        }

        public String toString() {
            return super.toString();
        }

        public ExecuteCondition(Parcel parcel) {
            this.executeCount = parcel.readInt();
            this.activateProba = parcel.readFloat();
            this.labels = parcel.createStringArrayList();
            this.netSpeedRange = parcel.createTypedArrayList(NetSpeedConfig.CREATOR);
        }
    }

    /* loaded from: classes30.dex */
    public static class PreloadTaskCondition implements Parcelable {
        public static final Parcelable.Creator<PreloadTaskCondition> CREATOR = new C445510HSg(PreloadTaskCondition.class);

        @SerializedName("activate")
        public boolean activate;

        @SerializedName("count_when_execute")
        public int countWhenExecute;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.countWhenExecute);
            parcel.writeByte(this.activate ? (byte) 1 : (byte) 0);
        }

        public PreloadTaskCondition() {
        }

        public String toString() {
            return super.toString();
        }

        public PreloadTaskCondition(Parcel parcel) {
            boolean z;
            this.countWhenExecute = parcel.readInt();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.activate = z;
        }
    }

    /* loaded from: classes30.dex */
    public static class MultiOutputConfig implements Parcelable {
        public static final Parcelable.Creator<MultiOutputConfig> CREATOR = new C445510HSg(MultiOutputConfig.class);

        @SerializedName("mtcf_task_name")
        public String mtcfTaskName;

        @SerializedName("weight")
        public float weight;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.mtcfTaskName);
            parcel.writeFloat(this.weight);
        }

        public MultiOutputConfig() {
            this.mtcfTaskName = "feed_load_more";
        }

        public String toString() {
            return super.toString();
        }

        public MultiOutputConfig(Parcel parcel) {
            this.mtcfTaskName = "feed_load_more";
            this.mtcfTaskName = parcel.readString();
            this.weight = parcel.readFloat();
        }
    }

    public static class NetSpeedConfig implements Parcelable {
        public static final Parcelable.Creator<NetSpeedConfig> CREATOR = new C445510HSg(NetSpeedConfig.class);

        @SerializedName("activate_proba")
        public float activateProba;

        @SerializedName("max")
        public int max;

        @SerializedName("min")
        public int min;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.max);
            parcel.writeInt(this.min);
            parcel.writeFloat(this.activateProba);
        }

        public NetSpeedConfig() {
            this.max = -1;
        }

        public String toString() {
            return super.toString();
        }

        public NetSpeedConfig(Parcel parcel) {
            this.max = -1;
            this.max = parcel.readInt();
            this.min = parcel.readInt();
            this.activateProba = parcel.readFloat();
        }
    }

    public static class SmartFeedLoadMoreMLModel extends SmartSceneConfig {
        public static final Parcelable.Creator<SmartFeedLoadMoreMLModel> CREATOR = new C445510HSg(SmartFeedLoadMoreMLModel.class);

        @SerializedName("count_when_execute")
        public int countWhenExecute;

        @SerializedName("count_when_execute_opt")
        public boolean countWhenExecuteOpt;

        @SerializedName("load_model_before")
        public boolean loadModelBefore;

        @SerializedName("model_execute_condition")
        public List<ExecuteCondition> modelExecuteConditions;

        @SerializedName("more_scenes")
        public List<String> moreScenes;

        @SerializedName("mtcf_multi_output")
        public List<MultiOutputConfig> mtcfMultiOutput;

        @SerializedName("mtcf_task_name")
        public String mtcfTaskName;

        @SerializedName("multi_output_threshold")
        public float multiOutputThreshold;

        @SerializedName("new_filters")
        public List<JsonObject> newFilters;

        @SerializedName("package")
        public String packageUrl;

        @SerializedName("predict_after_filter")
        public boolean predictAfter;

        @SerializedName("tasks_finish_then_loadmore")
        public PreloadTaskCondition preloadTaskCondition;

        @SerializedName("real")
        public OnePlaytimePredictRealConfig realConfig;

        @SerializedName("use_mtcf_result")
        public boolean useMTCFResult;

        @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig, android.os.Parcelable
        public int describeContents() {
            return super.describeContents();
        }

        @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.packageUrl);
            parcel.writeInt(this.countWhenExecute);
            parcel.writeByte(this.countWhenExecuteOpt ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.loadModelBefore ? (byte) 1 : (byte) 0);
            parcel.writeStringList(this.moreScenes);
            parcel.writeTypedList(this.newFilters);
            parcel.writeParcelable(this.realConfig, i);
            parcel.writeTypedList(this.modelExecuteConditions);
            parcel.writeParcelable(this.preloadTaskCondition, i);
            parcel.writeByte(this.predictAfter ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.useMTCFResult ? (byte) 1 : (byte) 0);
            parcel.writeString(this.mtcfTaskName);
            parcel.writeTypedList(this.mtcfMultiOutput);
            parcel.writeFloat(this.multiOutputThreshold);
        }

        @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
        public String toString() {
            return super.toString();
        }

        public SmartFeedLoadMoreMLModel() {
            this.mtcfTaskName = "feed_load_more";
            this.outType = "classify";
        }

        public SmartFeedLoadMoreMLModel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            super(parcel);
            this.mtcfTaskName = "feed_load_more";
            this.outType = "classify";
            this.packageUrl = parcel.readString();
            this.countWhenExecute = parcel.readInt();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.countWhenExecuteOpt = z;
            if (parcel.readByte() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.loadModelBefore = z2;
            this.moreScenes = parcel.createStringArrayList();
            this.newFilters = parcel.createTypedArrayList(JsonObject.CREATOR);
            this.realConfig = (OnePlaytimePredictRealConfig) parcel.readParcelable(OnePlaytimePredictRealConfig.class.getClassLoader());
            this.modelExecuteConditions = parcel.createTypedArrayList(ExecuteCondition.CREATOR);
            this.preloadTaskCondition = (PreloadTaskCondition) parcel.readParcelable(PreloadTaskCondition.class.getClassLoader());
            if (parcel.readByte() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.predictAfter = z3;
            this.useMTCFResult = parcel.readByte() != 0;
            this.mtcfTaskName = parcel.readString();
            this.mtcfMultiOutput = parcel.createTypedArrayList(MultiOutputConfig.CREATOR);
            this.multiOutputThreshold = parcel.readFloat();
        }
    }
}
