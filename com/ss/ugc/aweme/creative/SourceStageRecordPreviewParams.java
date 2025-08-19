package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SourceStageRecordPreviewParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SourceStageRecordPreviewParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<SourceStageRecordPreviewParams> CREATOR = new Parcelable.Creator<SourceStageRecordPreviewParams>() { // from class: X.0TRH
        @Override // android.os.Parcelable.Creator
        public final SourceStageRecordPreviewParams[] newArray(int i) {
            return new SourceStageRecordPreviewParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SourceStageRecordPreviewParams createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new SourceStageRecordPreviewParams(string, string2, string3, string4, i, z, parcel.readLong(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readInt(), parcel.readDouble(), parcel.readInt(), parcel.readInt(), parcel.readString());
        }
    };

    @SerializedName("runtime_frame_rate")
    public int runtimeFrameRate;

    @SerializedName("runtime_hw_benchmark_bitrate")
    public long runtimeHwBenchmarkBitrate;

    @SerializedName("runtime_hw_fps_ratio")
    public double runtimeHwFpsRatio;

    @SerializedName("runtime_hw_profile")
    public int runtimeHwProfile;

    @SerializedName("runtime_hw_profile_ratio")
    public double runtimeHwProfileRatio;

    @SerializedName("runtime_hw_res_hd_ratio")
    public double runtimeHwResHdRatio;

    @SerializedName("runtime_hw_res_sd_ratio")
    public double runtimeHwResSdRatio;

    @SerializedName("runtime_is_hw_encode")
    public boolean runtimeIsHwEncode;

    @SerializedName("runtime_select_synthesis_setting")
    public String runtimeSelectSynthesisSetting;

    @SerializedName("runtime_sw_bitrate_mode")
    public int runtimeSwBitrateMode;

    @SerializedName("runtime_sw_crf")
    public int runtimeSwCrf;

    @SerializedName("set_shot_camera_resolution")
    public String setShotCameraResolution;

    @SerializedName("set_shot_output_resolution")
    public String setShotOutputResolution;

    @SerializedName("set_shot_preview_resolution")
    public String setShotPreviewResolution;

    @SerializedName("shoot_mode")
    public String shootMode;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.shootMode);
        dest.writeString(this.setShotCameraResolution);
        dest.writeString(this.setShotPreviewResolution);
        dest.writeString(this.setShotOutputResolution);
        dest.writeInt(this.runtimeFrameRate);
        dest.writeInt(this.runtimeIsHwEncode ? 1 : 0);
        dest.writeLong(this.runtimeHwBenchmarkBitrate);
        dest.writeDouble(this.runtimeHwResHdRatio);
        dest.writeDouble(this.runtimeHwResSdRatio);
        dest.writeDouble(this.runtimeHwFpsRatio);
        dest.writeInt(this.runtimeHwProfile);
        dest.writeDouble(this.runtimeHwProfileRatio);
        dest.writeInt(this.runtimeSwBitrateMode);
        dest.writeInt(this.runtimeSwCrf);
        dest.writeString(this.runtimeSelectSynthesisSetting);
    }

    public final int getRuntimeFrameRate() {
        return this.runtimeFrameRate;
    }

    public final long getRuntimeHwBenchmarkBitrate() {
        return this.runtimeHwBenchmarkBitrate;
    }

    public final double getRuntimeHwFpsRatio() {
        return this.runtimeHwFpsRatio;
    }

    public final int getRuntimeHwProfile() {
        return this.runtimeHwProfile;
    }

    public final double getRuntimeHwProfileRatio() {
        return this.runtimeHwProfileRatio;
    }

    public final double getRuntimeHwResHdRatio() {
        return this.runtimeHwResHdRatio;
    }

    public final double getRuntimeHwResSdRatio() {
        return this.runtimeHwResSdRatio;
    }

    public final boolean getRuntimeIsHwEncode() {
        return this.runtimeIsHwEncode;
    }

    public final String getRuntimeSelectSynthesisSetting() {
        return this.runtimeSelectSynthesisSetting;
    }

    public final int getRuntimeSwBitrateMode() {
        return this.runtimeSwBitrateMode;
    }

    public final int getRuntimeSwCrf() {
        return this.runtimeSwCrf;
    }

    public final String getSetShotCameraResolution() {
        return this.setShotCameraResolution;
    }

    public final String getSetShotOutputResolution() {
        return this.setShotOutputResolution;
    }

    public final String getSetShotPreviewResolution() {
        return this.setShotPreviewResolution;
    }

    public final String getShootMode() {
        return this.shootMode;
    }

    public SourceStageRecordPreviewParams() {
        this(null, null, null, null, 0, false, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, null);
    }

    public final void setRuntimeFrameRate(int i) {
        this.runtimeFrameRate = i;
    }

    public final void setRuntimeHwBenchmarkBitrate(long j) {
        this.runtimeHwBenchmarkBitrate = j;
    }

    public final void setRuntimeHwFpsRatio(double d) {
        this.runtimeHwFpsRatio = d;
    }

    public final void setRuntimeHwProfile(int i) {
        this.runtimeHwProfile = i;
    }

    public final void setRuntimeHwProfileRatio(double d) {
        this.runtimeHwProfileRatio = d;
    }

    public final void setRuntimeHwResHdRatio(double d) {
        this.runtimeHwResHdRatio = d;
    }

    public final void setRuntimeHwResSdRatio(double d) {
        this.runtimeHwResSdRatio = d;
    }

    public final void setRuntimeIsHwEncode(boolean z) {
        this.runtimeIsHwEncode = z;
    }

    public final void setRuntimeSelectSynthesisSetting(String str) {
        this.runtimeSelectSynthesisSetting = str;
    }

    public final void setRuntimeSwBitrateMode(int i) {
        this.runtimeSwBitrateMode = i;
    }

    public final void setRuntimeSwCrf(int i) {
        this.runtimeSwCrf = i;
    }

    public final void setSetShotCameraResolution(String str) {
        this.setShotCameraResolution = str;
    }

    public final void setSetShotOutputResolution(String str) {
        this.setShotOutputResolution = str;
    }

    public final void setSetShotPreviewResolution(String str) {
        this.setShotPreviewResolution = str;
    }

    public final void setShootMode(String str) {
        this.shootMode = str;
    }

    public SourceStageRecordPreviewParams(String str, String str2, String str3, String str4, int i, boolean z, long j, double d, double d2, double d3, int i2, double d4, int i3, int i4, String str5) {
        this.shootMode = str;
        this.setShotCameraResolution = str2;
        this.setShotPreviewResolution = str3;
        this.setShotOutputResolution = str4;
        this.runtimeFrameRate = i;
        this.runtimeIsHwEncode = z;
        this.runtimeHwBenchmarkBitrate = j;
        this.runtimeHwResHdRatio = d;
        this.runtimeHwResSdRatio = d2;
        this.runtimeHwFpsRatio = d3;
        this.runtimeHwProfile = i2;
        this.runtimeHwProfileRatio = d4;
        this.runtimeSwBitrateMode = i3;
        this.runtimeSwCrf = i4;
        this.runtimeSelectSynthesisSetting = str5;
    }
}
