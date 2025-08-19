package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.PublishStageSettingParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PublishStageSettingParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishStageSettingParams> CREATOR = new Parcelable.Creator<PublishStageSettingParams>() { // from class: X.0FtX
        @Override // android.os.Parcelable.Creator
        public final PublishStageSettingParams[] newArray(int i) {
            return new PublishStageSettingParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishStageSettingParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            long j = parcel.readLong();
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            int i2 = parcel.readInt();
            float f4 = parcel.readFloat();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            String string7 = parcel.readString();
            long j2 = parcel.readLong();
            float f5 = parcel.readFloat();
            float f6 = parcel.readFloat();
            float f7 = parcel.readFloat();
            int i5 = parcel.readInt();
            float f8 = parcel.readFloat();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new PublishStageSettingParams(z, z2, i, z3, string, string2, string3, string4, string5, string6, j, f, f2, f3, i2, f4, i3, i4, z4, string7, j2, f5, f6, f7, i5, f8, i6, i7, arrayListCreateStringArrayList, string8, lValueOf);
        }
    };

    @SerializedName("material_id_list")
    public List<String> materialIdList;

    @SerializedName("pack_uuid")
    public String packUuid;

    @SerializedName("runtime_default_synthesis_setting")
    public String runtimeDefaultSynthesisSetting;

    @SerializedName("runtime_enable_hd")
    public boolean runtimeEnableHd;

    @SerializedName("runtime_enable_remux")
    public boolean runtimeEnableRemux;

    @SerializedName("runtime_frame_rate")
    public int runtimeFrameRate;

    @SerializedName("runtime_hw_benchmark_bitrate")
    public long runtimeHwBenchmarkBitrate;

    @SerializedName("runtime_hw_fps_ratio")
    public float runtimeHwFpsRatio;

    @SerializedName("runtime_hw_profile")
    public int runtimeHwProfile;

    @SerializedName("runtime_hw_profile_ratio")
    public float runtimeHwProfileRatio;

    @SerializedName("runtime_hw_res_hd_ratio")
    public float runtimeHwResHdRatio;

    @SerializedName("runtime_hw_res_sd_ratio")
    public float runtimeHwResSdRatio;

    @SerializedName("runtime_is_hw_encode")
    public boolean runtimeIsHwEncode;

    @SerializedName("runtime_output_resolution")
    public String runtimeOutputResolution;

    @SerializedName("runtime_select_synthesis_setting")
    public String runtimeSelectSynthesisSetting;

    @SerializedName("runtime_smart_compile_label")
    public String runtimeSmartCompileLabel;

    @SerializedName("runtime_smart_compile_setting")
    public String runtimeSmartCompileSetting;

    @SerializedName("runtime_source_resolution")
    public String runtimeSourceResolution;

    @SerializedName("runtime_sw_bitrate_mode")
    public int runtimeSwBitrateMode;

    @SerializedName("runtime_sw_crf")
    public int runtimeSwCrf;

    @SerializedName("runtime_unable_remux_code")
    public Long runtimeUnableRemuxCode;

    @SerializedName("runtime_watermark_hw_benchmark_bitrate")
    public long runtimeWatermarkHwBenchmarkBitrate;

    @SerializedName("runtime_watermark_hw_fps_ratio")
    public float runtimeWatermarkHwFpsRatio;

    @SerializedName("runtime_watermark_hw_profile")
    public int runtimeWatermarkHwProfile;

    @SerializedName("runtime_watermark_hw_profile_ratio")
    public float runtimeWatermarkHwProfileRatio;

    @SerializedName("runtime_watermark_hw_res_hd_ratio")
    public float runtimeWatermarkHwResHdRatio;

    @SerializedName("runtime_watermark_hw_res_sd_ratio")
    public float runtimeWatermarkHwResSdRatio;

    @SerializedName("runtime_watermark_is_hw_encode")
    public boolean runtimeWatermarkIsHwEncode;

    @SerializedName("runtime_watermark_output_resolution")
    public String runtimeWatermarkOutputResolution;

    @SerializedName("runtime_watermark_sw_bitrate_mode")
    public int runtimeWatermarkSwBitrateMode;

    @SerializedName("runtime_watermark_sw_crf")
    public int runtimeWatermarkSwCrf;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.runtimeEnableHd ? 1 : 0);
        dest.writeInt(this.runtimeEnableRemux ? 1 : 0);
        dest.writeInt(this.runtimeFrameRate);
        dest.writeInt(this.runtimeIsHwEncode ? 1 : 0);
        dest.writeString(this.runtimeSourceResolution);
        dest.writeString(this.runtimeOutputResolution);
        dest.writeString(this.runtimeSmartCompileLabel);
        dest.writeString(this.runtimeSmartCompileSetting);
        dest.writeString(this.runtimeDefaultSynthesisSetting);
        dest.writeString(this.runtimeSelectSynthesisSetting);
        dest.writeLong(this.runtimeHwBenchmarkBitrate);
        dest.writeFloat(this.runtimeHwResHdRatio);
        dest.writeFloat(this.runtimeHwResSdRatio);
        dest.writeFloat(this.runtimeHwFpsRatio);
        dest.writeInt(this.runtimeHwProfile);
        dest.writeFloat(this.runtimeHwProfileRatio);
        dest.writeInt(this.runtimeSwBitrateMode);
        dest.writeInt(this.runtimeSwCrf);
        dest.writeInt(this.runtimeWatermarkIsHwEncode ? 1 : 0);
        dest.writeString(this.runtimeWatermarkOutputResolution);
        dest.writeLong(this.runtimeWatermarkHwBenchmarkBitrate);
        dest.writeFloat(this.runtimeWatermarkHwResHdRatio);
        dest.writeFloat(this.runtimeWatermarkHwResSdRatio);
        dest.writeFloat(this.runtimeWatermarkHwFpsRatio);
        dest.writeInt(this.runtimeWatermarkHwProfile);
        dest.writeFloat(this.runtimeWatermarkHwProfileRatio);
        dest.writeInt(this.runtimeWatermarkSwBitrateMode);
        dest.writeInt(this.runtimeWatermarkSwCrf);
        dest.writeStringList(this.materialIdList);
        dest.writeString(this.packUuid);
        Long l = this.runtimeUnableRemuxCode;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
    }

    public final List<String> getMaterialIdList() {
        return this.materialIdList;
    }

    public final String getPackUuid() {
        return this.packUuid;
    }

    public final String getRuntimeDefaultSynthesisSetting() {
        return this.runtimeDefaultSynthesisSetting;
    }

    public final boolean getRuntimeEnableHd() {
        return this.runtimeEnableHd;
    }

    public final boolean getRuntimeEnableRemux() {
        return this.runtimeEnableRemux;
    }

    public final int getRuntimeFrameRate() {
        return this.runtimeFrameRate;
    }

    public final long getRuntimeHwBenchmarkBitrate() {
        return this.runtimeHwBenchmarkBitrate;
    }

    public final float getRuntimeHwFpsRatio() {
        return this.runtimeHwFpsRatio;
    }

    public final int getRuntimeHwProfile() {
        return this.runtimeHwProfile;
    }

    public final float getRuntimeHwProfileRatio() {
        return this.runtimeHwProfileRatio;
    }

    public final float getRuntimeHwResHdRatio() {
        return this.runtimeHwResHdRatio;
    }

    public final float getRuntimeHwResSdRatio() {
        return this.runtimeHwResSdRatio;
    }

    public final boolean getRuntimeIsHwEncode() {
        return this.runtimeIsHwEncode;
    }

    public final String getRuntimeOutputResolution() {
        return this.runtimeOutputResolution;
    }

    public final String getRuntimeSelectSynthesisSetting() {
        return this.runtimeSelectSynthesisSetting;
    }

    public final String getRuntimeSmartCompileLabel() {
        return this.runtimeSmartCompileLabel;
    }

    public final String getRuntimeSmartCompileSetting() {
        return this.runtimeSmartCompileSetting;
    }

    public final String getRuntimeSourceResolution() {
        return this.runtimeSourceResolution;
    }

    public final int getRuntimeSwBitrateMode() {
        return this.runtimeSwBitrateMode;
    }

    public final int getRuntimeSwCrf() {
        return this.runtimeSwCrf;
    }

    public final Long getRuntimeUnableRemuxCode() {
        return this.runtimeUnableRemuxCode;
    }

    public final long getRuntimeWatermarkHwBenchmarkBitrate() {
        return this.runtimeWatermarkHwBenchmarkBitrate;
    }

    public final float getRuntimeWatermarkHwFpsRatio() {
        return this.runtimeWatermarkHwFpsRatio;
    }

    public final int getRuntimeWatermarkHwProfile() {
        return this.runtimeWatermarkHwProfile;
    }

    public final float getRuntimeWatermarkHwProfileRatio() {
        return this.runtimeWatermarkHwProfileRatio;
    }

    public final float getRuntimeWatermarkHwResHdRatio() {
        return this.runtimeWatermarkHwResHdRatio;
    }

    public final float getRuntimeWatermarkHwResSdRatio() {
        return this.runtimeWatermarkHwResSdRatio;
    }

    public final boolean getRuntimeWatermarkIsHwEncode() {
        return this.runtimeWatermarkIsHwEncode;
    }

    public final String getRuntimeWatermarkOutputResolution() {
        return this.runtimeWatermarkOutputResolution;
    }

    public final int getRuntimeWatermarkSwBitrateMode() {
        return this.runtimeWatermarkSwBitrateMode;
    }

    public final int getRuntimeWatermarkSwCrf() {
        return this.runtimeWatermarkSwCrf;
    }

    public PublishStageSettingParams() {
        this(false, false, 0, false, null, null, null, null, null, null, 0L, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, 0, false, null, 0L, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, 0, new ArrayList(), null, null);
    }

    public final void setPackUuid(String str) {
        this.packUuid = str;
    }

    public final void setRuntimeDefaultSynthesisSetting(String str) {
        this.runtimeDefaultSynthesisSetting = str;
    }

    public final void setRuntimeEnableHd(boolean z) {
        this.runtimeEnableHd = z;
    }

    public final void setRuntimeEnableRemux(boolean z) {
        this.runtimeEnableRemux = z;
    }

    public final void setRuntimeFrameRate(int i) {
        this.runtimeFrameRate = i;
    }

    public final void setRuntimeHwBenchmarkBitrate(long j) {
        this.runtimeHwBenchmarkBitrate = j;
    }

    public final void setRuntimeHwFpsRatio(float f) {
        this.runtimeHwFpsRatio = f;
    }

    public final void setRuntimeHwProfile(int i) {
        this.runtimeHwProfile = i;
    }

    public final void setRuntimeHwProfileRatio(float f) {
        this.runtimeHwProfileRatio = f;
    }

    public final void setRuntimeHwResHdRatio(float f) {
        this.runtimeHwResHdRatio = f;
    }

    public final void setRuntimeHwResSdRatio(float f) {
        this.runtimeHwResSdRatio = f;
    }

    public final void setRuntimeIsHwEncode(boolean z) {
        this.runtimeIsHwEncode = z;
    }

    public final void setRuntimeOutputResolution(String str) {
        this.runtimeOutputResolution = str;
    }

    public final void setRuntimeSelectSynthesisSetting(String str) {
        this.runtimeSelectSynthesisSetting = str;
    }

    public final void setRuntimeSmartCompileLabel(String str) {
        this.runtimeSmartCompileLabel = str;
    }

    public final void setRuntimeSmartCompileSetting(String str) {
        this.runtimeSmartCompileSetting = str;
    }

    public final void setRuntimeSourceResolution(String str) {
        this.runtimeSourceResolution = str;
    }

    public final void setRuntimeSwBitrateMode(int i) {
        this.runtimeSwBitrateMode = i;
    }

    public final void setRuntimeSwCrf(int i) {
        this.runtimeSwCrf = i;
    }

    public final void setRuntimeUnableRemuxCode(Long l) {
        this.runtimeUnableRemuxCode = l;
    }

    public final void setRuntimeWatermarkHwBenchmarkBitrate(long j) {
        this.runtimeWatermarkHwBenchmarkBitrate = j;
    }

    public final void setRuntimeWatermarkHwFpsRatio(float f) {
        this.runtimeWatermarkHwFpsRatio = f;
    }

    public final void setRuntimeWatermarkHwProfile(int i) {
        this.runtimeWatermarkHwProfile = i;
    }

    public final void setRuntimeWatermarkHwProfileRatio(float f) {
        this.runtimeWatermarkHwProfileRatio = f;
    }

    public final void setRuntimeWatermarkHwResHdRatio(float f) {
        this.runtimeWatermarkHwResHdRatio = f;
    }

    public final void setRuntimeWatermarkHwResSdRatio(float f) {
        this.runtimeWatermarkHwResSdRatio = f;
    }

    public final void setRuntimeWatermarkIsHwEncode(boolean z) {
        this.runtimeWatermarkIsHwEncode = z;
    }

    public final void setRuntimeWatermarkOutputResolution(String str) {
        this.runtimeWatermarkOutputResolution = str;
    }

    public final void setRuntimeWatermarkSwBitrateMode(int i) {
        this.runtimeWatermarkSwBitrateMode = i;
    }

    public final void setRuntimeWatermarkSwCrf(int i) {
        this.runtimeWatermarkSwCrf = i;
    }

    public final void setMaterialIdList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.materialIdList = list;
    }

    public PublishStageSettingParams(boolean z, boolean z2, int i, boolean z3, String str, String str2, String str3, String str4, String str5, String str6, long j, float f, float f2, float f3, int i2, float f4, int i3, int i4, boolean z4, String str7, long j2, float f5, float f6, float f7, int i5, float f8, int i6, int i7, List<String> materialIdList, String str8, Long l) {
        Intrinsics.checkNotNullParameter(materialIdList, "materialIdList");
        this.runtimeEnableHd = z;
        this.runtimeEnableRemux = z2;
        this.runtimeFrameRate = i;
        this.runtimeIsHwEncode = z3;
        this.runtimeSourceResolution = str;
        this.runtimeOutputResolution = str2;
        this.runtimeSmartCompileLabel = str3;
        this.runtimeSmartCompileSetting = str4;
        this.runtimeDefaultSynthesisSetting = str5;
        this.runtimeSelectSynthesisSetting = str6;
        this.runtimeHwBenchmarkBitrate = j;
        this.runtimeHwResHdRatio = f;
        this.runtimeHwResSdRatio = f2;
        this.runtimeHwFpsRatio = f3;
        this.runtimeHwProfile = i2;
        this.runtimeHwProfileRatio = f4;
        this.runtimeSwBitrateMode = i3;
        this.runtimeSwCrf = i4;
        this.runtimeWatermarkIsHwEncode = z4;
        this.runtimeWatermarkOutputResolution = str7;
        this.runtimeWatermarkHwBenchmarkBitrate = j2;
        this.runtimeWatermarkHwResHdRatio = f5;
        this.runtimeWatermarkHwResSdRatio = f6;
        this.runtimeWatermarkHwFpsRatio = f7;
        this.runtimeWatermarkHwProfile = i5;
        this.runtimeWatermarkHwProfileRatio = f8;
        this.runtimeWatermarkSwBitrateMode = i6;
        this.runtimeWatermarkSwCrf = i7;
        this.materialIdList = materialIdList;
        this.packUuid = str8;
        this.runtimeUnableRemuxCode = l;
    }
}
