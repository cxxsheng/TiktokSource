package com.ss.android.ugc.aweme.feature.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Deprecated;

/* loaded from: classes36.dex */
public final class OneSmartDataTrackConfig implements Parcelable {
    public static final Parcelable.Creator<OneSmartDataTrackConfig> CREATOR = new C445510HSg(OneSmartDataTrackConfig.class);

    @SerializedName("libra_treatment_id")
    public int libraTreatmentId;

    @SerializedName("need_save")
    public boolean needSave;

    @SerializedName("need_wait")
    public boolean needWait;

    @SerializedName("next_real_cnt")
    public int nextRealCnt;

    @SerializedName("positive_report_rate")
    public Float positiveReportRate;

    @SerializedName("predict")
    public InputFeaturesConfig predict;

    @SerializedName("real")
    public InputFeaturesConfig real;

    @SerializedName("real_key")
    public String realKey;

    @SerializedName("real_trigger_config")
    public TriggerConfig realTriggerConfig;

    @SerializedName(alternate = {"real_trigger", "real_track_type"}, value = "real_trigger_type")
    public int realTriggerType;

    @SerializedName("report_rate")
    public float reportRate;

    @SerializedName("run_trigger_config")
    public TriggerConfig runTriggerConfig;

    @SerializedName(alternate = {"track_type", "run_trigger"}, value = "run_trigger_type")
    public int runTriggerType;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("zip_zero")
    public boolean zipZero;

    @Deprecated(message = "已被 InputFeaturesConfig.ignore_zero_or_empty 替代")
    public static /* synthetic */ void getZipZero$annotations() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.scene);
        parcel.writeString(this.realKey);
        parcel.writeInt(this.runTriggerType);
        parcel.writeParcelable(this.runTriggerConfig, i);
        parcel.writeParcelable(this.predict, i);
        parcel.writeInt(this.realTriggerType);
        parcel.writeParcelable(this.realTriggerConfig, i);
        parcel.writeParcelable(this.real, i);
        parcel.writeInt(this.nextRealCnt);
        parcel.writeFloat(this.reportRate);
        if (this.positiveReportRate == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.positiveReportRate.floatValue());
        }
        parcel.writeByte(this.needSave ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needWait ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.zipZero ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.libraTreatmentId);
    }

    public final int getLibraTreatmentId() {
        return this.libraTreatmentId;
    }

    public final boolean getNeedSave() {
        return this.needSave;
    }

    public final boolean getNeedWait() {
        return this.needWait;
    }

    public final int getNextRealCnt() {
        return this.nextRealCnt;
    }

    public final Float getPositiveReportRate() {
        return this.positiveReportRate;
    }

    public final InputFeaturesConfig getPredict() {
        return this.predict;
    }

    public final InputFeaturesConfig getReal() {
        return this.real;
    }

    public final String getRealKey() {
        return this.realKey;
    }

    public final TriggerConfig getRealTriggerConfig() {
        return this.realTriggerConfig;
    }

    public final int getRealTriggerType() {
        return this.realTriggerType;
    }

    public final float getReportRate() {
        return this.reportRate;
    }

    public final TriggerConfig getRunTriggerConfig() {
        return this.runTriggerConfig;
    }

    public final int getRunTriggerType() {
        return this.runTriggerType;
    }

    public final String getScene() {
        return this.scene;
    }

    public final boolean getZipZero() {
        return this.zipZero;
    }

    public String toString() {
        return super.toString();
    }

    public OneSmartDataTrackConfig() {
        this.realTriggerType = CameraPositionSearchWaitTime.DEFAULT;
        this.nextRealCnt = 1;
    }

    public final void setLibraTreatmentId(int i) {
        this.libraTreatmentId = i;
    }

    public final void setNeedSave(boolean z) {
        this.needSave = z;
    }

    public final void setNeedWait(boolean z) {
        this.needWait = z;
    }

    public final void setNextRealCnt(int i) {
        this.nextRealCnt = i;
    }

    public final void setPositiveReportRate(Float f) {
        this.positiveReportRate = f;
    }

    public final void setPredict(InputFeaturesConfig inputFeaturesConfig) {
        this.predict = inputFeaturesConfig;
    }

    public final void setReal(InputFeaturesConfig inputFeaturesConfig) {
        this.real = inputFeaturesConfig;
    }

    public final void setRealKey(String str) {
        this.realKey = str;
    }

    public final void setRealTriggerConfig(TriggerConfig triggerConfig) {
        this.realTriggerConfig = triggerConfig;
    }

    public final void setRealTriggerType(int i) {
        this.realTriggerType = i;
    }

    public final void setReportRate(float f) {
        this.reportRate = f;
    }

    public final void setRunTriggerConfig(TriggerConfig triggerConfig) {
        this.runTriggerConfig = triggerConfig;
    }

    public final void setRunTriggerType(int i) {
        this.runTriggerType = i;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setZipZero(boolean z) {
        this.zipZero = z;
    }

    public OneSmartDataTrackConfig(Parcel parcel) {
        Float fValueOf;
        boolean z;
        boolean z2;
        this.realTriggerType = CameraPositionSearchWaitTime.DEFAULT;
        this.nextRealCnt = 1;
        this.scene = parcel.readString();
        this.realKey = parcel.readString();
        this.runTriggerType = parcel.readInt();
        this.runTriggerConfig = (TriggerConfig) parcel.readParcelable(TriggerConfig.class.getClassLoader());
        this.predict = (InputFeaturesConfig) parcel.readParcelable(InputFeaturesConfig.class.getClassLoader());
        this.realTriggerType = parcel.readInt();
        this.realTriggerConfig = (TriggerConfig) parcel.readParcelable(TriggerConfig.class.getClassLoader());
        this.real = (InputFeaturesConfig) parcel.readParcelable(InputFeaturesConfig.class.getClassLoader());
        this.nextRealCnt = parcel.readInt();
        this.reportRate = parcel.readFloat();
        if (parcel.readByte() == 0) {
            fValueOf = null;
        } else {
            fValueOf = Float.valueOf(parcel.readFloat());
        }
        this.positiveReportRate = fValueOf;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.needSave = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.needWait = z2;
        this.zipZero = parcel.readByte() != 0;
        this.libraTreatmentId = parcel.readInt();
    }
}
