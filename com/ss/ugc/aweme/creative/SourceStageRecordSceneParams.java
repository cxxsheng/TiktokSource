package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SourceStageRecordSceneParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SourceStageRecordSceneParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<SourceStageRecordSceneParams> CREATOR = new Parcelable.Creator<SourceStageRecordSceneParams>() { // from class: X.0T7f
        @Override // android.os.Parcelable.Creator
        public final SourceStageRecordSceneParams[] newArray(int i) {
            return new SourceStageRecordSceneParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SourceStageRecordSceneParams createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new SourceStageRecordSceneParams(i, z, parcel.readString(), parcel.readLong(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readInt(), parcel.readDouble(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("file_bitrate")
    public String fileBitrate;

    @SerializedName("file_fps")
    public String fileFps;

    @SerializedName("file_resolution")
    public String fileResolution;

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

    @SerializedName("runtime_resolution")
    public String runtimeResolution;

    @SerializedName("runtime_select_synthesis_setting")
    public String runtimeSelectSynthesisSetting;

    @SerializedName("runtime_sw_bitrate_mode")
    public int runtimeSwBitrateMode;

    @SerializedName("runtime_sw_crf")
    public int runtimeSwCrf;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.runtimeFrameRate);
        dest.writeInt(this.runtimeIsHwEncode ? 1 : 0);
        dest.writeString(this.runtimeResolution);
        dest.writeLong(this.runtimeHwBenchmarkBitrate);
        dest.writeDouble(this.runtimeHwResHdRatio);
        dest.writeDouble(this.runtimeHwResSdRatio);
        dest.writeDouble(this.runtimeHwFpsRatio);
        dest.writeInt(this.runtimeHwProfile);
        dest.writeDouble(this.runtimeHwProfileRatio);
        dest.writeInt(this.runtimeSwBitrateMode);
        dest.writeInt(this.runtimeSwCrf);
        dest.writeString(this.runtimeSelectSynthesisSetting);
        dest.writeString(this.fileResolution);
        dest.writeString(this.fileBitrate);
        dest.writeString(this.fileFps);
    }

    public final String getFileBitrate() {
        return this.fileBitrate;
    }

    public final String getFileFps() {
        return this.fileFps;
    }

    public final String getFileResolution() {
        return this.fileResolution;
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

    public final String getRuntimeResolution() {
        return this.runtimeResolution;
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

    public SourceStageRecordSceneParams() {
        this(0, false, null, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, null, null, null, null);
    }

    public final void setFileBitrate(String str) {
        this.fileBitrate = str;
    }

    public final void setFileFps(String str) {
        this.fileFps = str;
    }

    public final void setFileResolution(String str) {
        this.fileResolution = str;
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

    public final void setRuntimeResolution(String str) {
        this.runtimeResolution = str;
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

    public SourceStageRecordSceneParams(int i, boolean z, String str, long j, double d, double d2, double d3, int i2, double d4, int i3, int i4, String str2, String str3, String str4, String str5) {
        this.runtimeFrameRate = i;
        this.runtimeIsHwEncode = z;
        this.runtimeResolution = str;
        this.runtimeHwBenchmarkBitrate = j;
        this.runtimeHwResHdRatio = d;
        this.runtimeHwResSdRatio = d2;
        this.runtimeHwFpsRatio = d3;
        this.runtimeHwProfile = i2;
        this.runtimeHwProfileRatio = d4;
        this.runtimeSwBitrateMode = i3;
        this.runtimeSwCrf = i4;
        this.runtimeSelectSynthesisSetting = str2;
        this.fileResolution = str3;
        this.fileBitrate = str4;
        this.fileFps = str5;
    }
}
