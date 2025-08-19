package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.PublishStageVideoSceneParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PublishStageVideoSceneParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishStageVideoSceneParams> CREATOR = new Parcelable.Creator<PublishStageVideoSceneParams>() { // from class: X.0FtH
        @Override // android.os.Parcelable.Creator
        public final PublishStageVideoSceneParams[] newArray(int i) {
            return new PublishStageVideoSceneParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishStageVideoSceneParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Long lValueOf;
            boolean z5;
            Boolean boolValueOf;
            boolean z6;
            Boolean boolValueOf2;
            Integer numValueOf;
            Long lValueOf2;
            Boolean boolValueOf3;
            Float fValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z7 = true;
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
            double d = parcel.readDouble();
            double d2 = parcel.readDouble();
            double d3 = parcel.readDouble();
            int i2 = parcel.readInt();
            double d4 = parcel.readDouble();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            String string7 = parcel.readString();
            long j2 = parcel.readLong();
            double d5 = parcel.readDouble();
            double d6 = parcel.readDouble();
            double d7 = parcel.readDouble();
            int i5 = parcel.readInt();
            double d8 = parcel.readDouble();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            Float fValueOf2 = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            String string14 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolValueOf = Boolean.valueOf(z5);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolValueOf2 = Boolean.valueOf(z6);
            }
            String string15 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                lValueOf2 = null;
            } else {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            String string16 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z7 = false;
                }
                boolValueOf3 = Boolean.valueOf(z7);
            }
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() != 0) {
                fValueOf2 = Float.valueOf(parcel.readFloat());
            }
            return new PublishStageVideoSceneParams(z, z2, i, z3, string, string2, string3, string4, string5, string6, j, d, d2, d3, i2, d4, i3, i4, z4, string7, j2, d5, d6, d7, i5, d8, i6, i7, string8, string9, string10, string11, string12, string13, arrayListCreateStringArrayList, lValueOf, string14, boolValueOf, boolValueOf2, string15, numValueOf, lValueOf2, string16, boolValueOf3, fValueOf, fValueOf2);
        }
    };

    @SerializedName("bit_depth")
    public Integer bitDepth;

    @SerializedName("codec_type")
    public String codecType;

    @SerializedName("color_space")
    public String colorSpace;

    @SerializedName("compile_file_vqscore")
    public Float compileFileVqscore;

    @SerializedName("file_bitrate")
    public String fileBitrate;

    @SerializedName("file_duration")
    public Long fileDuration;

    @SerializedName("file_fps")
    public String fileFps;

    @SerializedName("file_resolution")
    public String fileResolution;

    @SerializedName("file_size")
    public Long fileSize;

    @SerializedName("file_watermark_bitrate")
    public String fileWatermarkBitrate;

    @SerializedName("file_watermark_fps")
    public String fileWatermarkFps;

    @SerializedName("file_watermark_resolution")
    public String fileWatermarkResolution;

    @SerializedName("is_hdr")
    public Boolean isHdr;

    @SerializedName("is_reencode")
    public Boolean isReencode;

    @SerializedName("material_id_list")
    public List<String> materialIdList;

    @SerializedName("multi_pack_to_video")
    public Boolean multiPackToVideo;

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

    @SerializedName("runtime_watermark_hw_benchmark_bitrate")
    public long runtimeWatermarkHwBenchmarkBitrate;

    @SerializedName("runtime_watermark_hw_fps_ratio")
    public double runtimeWatermarkHwFpsRatio;

    @SerializedName("runtime_watermark_hw_profile")
    public int runtimeWatermarkHwProfile;

    @SerializedName("runtime_watermark_hw_profile_ratio")
    public double runtimeWatermarkHwProfileRatio;

    @SerializedName("runtime_watermark_hw_res_hd_ratio")
    public double runtimeWatermarkHwResHdRatio;

    @SerializedName("runtime_watermark_hw_res_sd_ratio")
    public double runtimeWatermarkHwResSdRatio;

    @SerializedName("runtime_watermark_is_hw_encode")
    public boolean runtimeWatermarkIsHwEncode;

    @SerializedName("runtime_watermark_output_resolution")
    public String runtimeWatermarkOutputResolution;

    @SerializedName("runtime_watermark_sw_bitrate_mode")
    public int runtimeWatermarkSwBitrateMode;

    @SerializedName("runtime_watermark_sw_crf")
    public int runtimeWatermarkSwCrf;

    @SerializedName("source_file_vqscore")
    public Float sourceFileVqscore;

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
        dest.writeDouble(this.runtimeHwResHdRatio);
        dest.writeDouble(this.runtimeHwResSdRatio);
        dest.writeDouble(this.runtimeHwFpsRatio);
        dest.writeInt(this.runtimeHwProfile);
        dest.writeDouble(this.runtimeHwProfileRatio);
        dest.writeInt(this.runtimeSwBitrateMode);
        dest.writeInt(this.runtimeSwCrf);
        dest.writeInt(this.runtimeWatermarkIsHwEncode ? 1 : 0);
        dest.writeString(this.runtimeWatermarkOutputResolution);
        dest.writeLong(this.runtimeWatermarkHwBenchmarkBitrate);
        dest.writeDouble(this.runtimeWatermarkHwResHdRatio);
        dest.writeDouble(this.runtimeWatermarkHwResSdRatio);
        dest.writeDouble(this.runtimeWatermarkHwFpsRatio);
        dest.writeInt(this.runtimeWatermarkHwProfile);
        dest.writeDouble(this.runtimeWatermarkHwProfileRatio);
        dest.writeInt(this.runtimeWatermarkSwBitrateMode);
        dest.writeInt(this.runtimeWatermarkSwCrf);
        dest.writeString(this.fileResolution);
        dest.writeString(this.fileBitrate);
        dest.writeString(this.fileFps);
        dest.writeString(this.fileWatermarkResolution);
        dest.writeString(this.fileWatermarkBitrate);
        dest.writeString(this.fileWatermarkFps);
        dest.writeStringList(this.materialIdList);
        Long l = this.fileSize;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.packUuid);
        Boolean bool = this.isReencode;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isHdr;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.colorSpace);
        Integer num = this.bitDepth;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Long l2 = this.fileDuration;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        dest.writeString(this.codecType);
        Boolean bool3 = this.multiPackToVideo;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Float f = this.sourceFileVqscore;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Float f2 = this.compileFileVqscore;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f2.floatValue());
        }
    }

    public final Integer getBitDepth() {
        return this.bitDepth;
    }

    public final String getCodecType() {
        return this.codecType;
    }

    public final String getColorSpace() {
        return this.colorSpace;
    }

    public final Float getCompileFileVqscore() {
        return this.compileFileVqscore;
    }

    public final String getFileBitrate() {
        return this.fileBitrate;
    }

    public final Long getFileDuration() {
        return this.fileDuration;
    }

    public final String getFileFps() {
        return this.fileFps;
    }

    public final String getFileResolution() {
        return this.fileResolution;
    }

    public final Long getFileSize() {
        return this.fileSize;
    }

    public final String getFileWatermarkBitrate() {
        return this.fileWatermarkBitrate;
    }

    public final String getFileWatermarkFps() {
        return this.fileWatermarkFps;
    }

    public final String getFileWatermarkResolution() {
        return this.fileWatermarkResolution;
    }

    public final List<String> getMaterialIdList() {
        return this.materialIdList;
    }

    public final Boolean getMultiPackToVideo() {
        return this.multiPackToVideo;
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

    public final long getRuntimeWatermarkHwBenchmarkBitrate() {
        return this.runtimeWatermarkHwBenchmarkBitrate;
    }

    public final double getRuntimeWatermarkHwFpsRatio() {
        return this.runtimeWatermarkHwFpsRatio;
    }

    public final int getRuntimeWatermarkHwProfile() {
        return this.runtimeWatermarkHwProfile;
    }

    public final double getRuntimeWatermarkHwProfileRatio() {
        return this.runtimeWatermarkHwProfileRatio;
    }

    public final double getRuntimeWatermarkHwResHdRatio() {
        return this.runtimeWatermarkHwResHdRatio;
    }

    public final double getRuntimeWatermarkHwResSdRatio() {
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

    public final Float getSourceFileVqscore() {
        return this.sourceFileVqscore;
    }

    public final Boolean isHdr() {
        return this.isHdr;
    }

    public final Boolean isReencode() {
        return this.isReencode;
    }

    public PublishStageVideoSceneParams() {
        this(false, false, 0, false, null, null, null, null, null, null, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, false, null, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setBitDepth(Integer num) {
        this.bitDepth = num;
    }

    public final void setCodecType(String str) {
        this.codecType = str;
    }

    public final void setColorSpace(String str) {
        this.colorSpace = str;
    }

    public final void setCompileFileVqscore(Float f) {
        this.compileFileVqscore = f;
    }

    public final void setFileBitrate(String str) {
        this.fileBitrate = str;
    }

    public final void setFileDuration(Long l) {
        this.fileDuration = l;
    }

    public final void setFileFps(String str) {
        this.fileFps = str;
    }

    public final void setFileResolution(String str) {
        this.fileResolution = str;
    }

    public final void setFileSize(Long l) {
        this.fileSize = l;
    }

    public final void setFileWatermarkBitrate(String str) {
        this.fileWatermarkBitrate = str;
    }

    public final void setFileWatermarkFps(String str) {
        this.fileWatermarkFps = str;
    }

    public final void setFileWatermarkResolution(String str) {
        this.fileWatermarkResolution = str;
    }

    public final void setHdr(Boolean bool) {
        this.isHdr = bool;
    }

    public final void setMultiPackToVideo(Boolean bool) {
        this.multiPackToVideo = bool;
    }

    public final void setPackUuid(String str) {
        this.packUuid = str;
    }

    public final void setReencode(Boolean bool) {
        this.isReencode = bool;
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

    public final void setRuntimeWatermarkHwBenchmarkBitrate(long j) {
        this.runtimeWatermarkHwBenchmarkBitrate = j;
    }

    public final void setRuntimeWatermarkHwFpsRatio(double d) {
        this.runtimeWatermarkHwFpsRatio = d;
    }

    public final void setRuntimeWatermarkHwProfile(int i) {
        this.runtimeWatermarkHwProfile = i;
    }

    public final void setRuntimeWatermarkHwProfileRatio(double d) {
        this.runtimeWatermarkHwProfileRatio = d;
    }

    public final void setRuntimeWatermarkHwResHdRatio(double d) {
        this.runtimeWatermarkHwResHdRatio = d;
    }

    public final void setRuntimeWatermarkHwResSdRatio(double d) {
        this.runtimeWatermarkHwResSdRatio = d;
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

    public final void setSourceFileVqscore(Float f) {
        this.sourceFileVqscore = f;
    }

    public final void setMaterialIdList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.materialIdList = list;
    }

    public PublishStageVideoSceneParams(boolean z, boolean z2, int i, boolean z3, String str, String str2, String str3, String str4, String str5, String str6, long j, double d, double d2, double d3, int i2, double d4, int i3, int i4, boolean z4, String str7, long j2, double d5, double d6, double d7, int i5, double d8, int i6, int i7, String str8, String str9, String str10, String str11, String str12, String str13, List<String> materialIdList, Long l, String str14, Boolean bool, Boolean bool2, String str15, Integer num, Long l2, String str16, Boolean bool3, Float f, Float f2) {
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
        this.runtimeHwResHdRatio = d;
        this.runtimeHwResSdRatio = d2;
        this.runtimeHwFpsRatio = d3;
        this.runtimeHwProfile = i2;
        this.runtimeHwProfileRatio = d4;
        this.runtimeSwBitrateMode = i3;
        this.runtimeSwCrf = i4;
        this.runtimeWatermarkIsHwEncode = z4;
        this.runtimeWatermarkOutputResolution = str7;
        this.runtimeWatermarkHwBenchmarkBitrate = j2;
        this.runtimeWatermarkHwResHdRatio = d5;
        this.runtimeWatermarkHwResSdRatio = d6;
        this.runtimeWatermarkHwFpsRatio = d7;
        this.runtimeWatermarkHwProfile = i5;
        this.runtimeWatermarkHwProfileRatio = d8;
        this.runtimeWatermarkSwBitrateMode = i6;
        this.runtimeWatermarkSwCrf = i7;
        this.fileResolution = str8;
        this.fileBitrate = str9;
        this.fileFps = str10;
        this.fileWatermarkResolution = str11;
        this.fileWatermarkBitrate = str12;
        this.fileWatermarkFps = str13;
        this.materialIdList = materialIdList;
        this.fileSize = l;
        this.packUuid = str14;
        this.isReencode = bool;
        this.isHdr = bool2;
        this.colorSpace = str15;
        this.bitDepth = num;
        this.fileDuration = l2;
        this.codecType = str16;
        this.multiPackToVideo = bool3;
        this.sourceFileVqscore = f;
        this.compileFileVqscore = f2;
    }
}
