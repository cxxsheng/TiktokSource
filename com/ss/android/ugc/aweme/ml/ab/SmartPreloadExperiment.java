package com.ss.android.ugc.aweme.ml.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

@ABKey("playtime_ml")
/* loaded from: classes36.dex */
public interface SmartPreloadExperiment {

    public static class SmartPreloadModel extends SmartSceneConfig {
        public static final Parcelable.Creator<SmartPreloadModel> CREATOR = new C445510HSg(SmartPreloadModel.class);

        @SerializedName("mtcf_task_name")
        public String mtcfTaskName;

        @SerializedName("not_repeat")
        public boolean notRepeat;

        @SerializedName("not_run_when_pause")
        public boolean notRunWhenPause;

        @SerializedName("package")
        public String packageUrl;

        @SerializedName("real")
        public OnePlaytimePredictRealConfig realConfig;

        @SerializedName("trigger_mode")
        public int triggerMode;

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
            parcel.writeByte(this.notRunWhenPause ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.notRepeat ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.triggerMode);
            parcel.writeParcelable(this.realConfig, i);
            parcel.writeByte(this.useMTCFResult ? (byte) 1 : (byte) 0);
            parcel.writeString(this.mtcfTaskName);
        }

        @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
        public String toString() {
            return super.toString();
        }

        public SmartPreloadModel() {
            this.mtcfTaskName = "feed_preload";
            this.outType = "classify";
        }

        public SmartPreloadModel(Parcel parcel) {
            boolean z;
            boolean z2;
            super(parcel);
            this.mtcfTaskName = "feed_preload";
            this.outType = "classify";
            this.packageUrl = parcel.readString();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.notRunWhenPause = z;
            if (parcel.readByte() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.notRepeat = z2;
            this.triggerMode = parcel.readInt();
            this.realConfig = (OnePlaytimePredictRealConfig) parcel.readParcelable(OnePlaytimePredictRealConfig.class.getClassLoader());
            this.useMTCFResult = parcel.readByte() != 0;
            this.mtcfTaskName = parcel.readString();
        }
    }
}
