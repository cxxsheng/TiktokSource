package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SourceStageImportSceneParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SourceStageImportSceneParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<SourceStageImportSceneParams> CREATOR = new Parcelable.Creator<SourceStageImportSceneParams>() { // from class: X.0Fv8
        @Override // android.os.Parcelable.Creator
        public final SourceStageImportSceneParams[] newArray(int i) {
            return new SourceStageImportSceneParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SourceStageImportSceneParams createFromParcel(Parcel parcel) {
            boolean z;
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            Float fValueOf = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            if (parcel.readInt() != 0) {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            return new SourceStageImportSceneParams(z, string, string2, string3, string4, string5, string6, string7, string8, string9, lValueOf, string10, string11, fValueOf);
        }
    };

    @SerializedName("file_after_compress_bitrate")
    public String fileAfterCompressBitrate;

    @SerializedName("file_after_compress_fps")
    public String fileAfterCompressFps;

    @SerializedName("file_after_compress_resolution")
    public String fileAfterCompressResolution;

    @SerializedName("file_after_compress_use_hw_encode")
    public String fileAfterCompressUseHwEncode;

    @SerializedName("file_source_bitrate")
    public String fileSourceBitrate;

    @SerializedName("file_source_file_size")
    public Long fileSourceFileSize;

    @SerializedName("file_source_fps")
    public String fileSourceFps;

    @SerializedName("file_source_resolution")
    public String fileSourceResolution;

    @SerializedName("import_vqscore")
    public Float importVqscore;

    @SerializedName("material_id")
    public String materialId;

    @SerializedName("material_id_edited")
    public String materialIdEdited;

    @SerializedName("material_path_edited")
    public String materialPathEdited;

    @SerializedName("material_type")
    public String materialType;

    @SerializedName("runtime_is_fast_import")
    public boolean runtimeIsFastImport;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.runtimeIsFastImport ? 1 : 0);
        dest.writeString(this.fileSourceResolution);
        dest.writeString(this.fileSourceBitrate);
        dest.writeString(this.fileSourceFps);
        dest.writeString(this.fileAfterCompressResolution);
        dest.writeString(this.fileAfterCompressBitrate);
        dest.writeString(this.fileAfterCompressUseHwEncode);
        dest.writeString(this.fileAfterCompressFps);
        dest.writeString(this.materialId);
        dest.writeString(this.materialType);
        Long l = this.fileSourceFileSize;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.materialIdEdited);
        dest.writeString(this.materialPathEdited);
        Float f = this.importVqscore;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
    }

    public final String getFileAfterCompressBitrate() {
        return this.fileAfterCompressBitrate;
    }

    public final String getFileAfterCompressFps() {
        return this.fileAfterCompressFps;
    }

    public final String getFileAfterCompressResolution() {
        return this.fileAfterCompressResolution;
    }

    public final String getFileAfterCompressUseHwEncode() {
        return this.fileAfterCompressUseHwEncode;
    }

    public final String getFileSourceBitrate() {
        return this.fileSourceBitrate;
    }

    public final Long getFileSourceFileSize() {
        return this.fileSourceFileSize;
    }

    public final String getFileSourceFps() {
        return this.fileSourceFps;
    }

    public final String getFileSourceResolution() {
        return this.fileSourceResolution;
    }

    public final Float getImportVqscore() {
        return this.importVqscore;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final String getMaterialIdEdited() {
        return this.materialIdEdited;
    }

    public final String getMaterialPathEdited() {
        return this.materialPathEdited;
    }

    public final String getMaterialType() {
        return this.materialType;
    }

    public final boolean getRuntimeIsFastImport() {
        return this.runtimeIsFastImport;
    }

    public SourceStageImportSceneParams() {
        this(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setFileAfterCompressBitrate(String str) {
        this.fileAfterCompressBitrate = str;
    }

    public final void setFileAfterCompressFps(String str) {
        this.fileAfterCompressFps = str;
    }

    public final void setFileAfterCompressResolution(String str) {
        this.fileAfterCompressResolution = str;
    }

    public final void setFileAfterCompressUseHwEncode(String str) {
        this.fileAfterCompressUseHwEncode = str;
    }

    public final void setFileSourceBitrate(String str) {
        this.fileSourceBitrate = str;
    }

    public final void setFileSourceFileSize(Long l) {
        this.fileSourceFileSize = l;
    }

    public final void setFileSourceFps(String str) {
        this.fileSourceFps = str;
    }

    public final void setFileSourceResolution(String str) {
        this.fileSourceResolution = str;
    }

    public final void setImportVqscore(Float f) {
        this.importVqscore = f;
    }

    public final void setMaterialId(String str) {
        this.materialId = str;
    }

    public final void setMaterialIdEdited(String str) {
        this.materialIdEdited = str;
    }

    public final void setMaterialPathEdited(String str) {
        this.materialPathEdited = str;
    }

    public final void setMaterialType(String str) {
        this.materialType = str;
    }

    public final void setRuntimeIsFastImport(boolean z) {
        this.runtimeIsFastImport = z;
    }

    public SourceStageImportSceneParams(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Long l, String str10, String str11, Float f) {
        this.runtimeIsFastImport = z;
        this.fileSourceResolution = str;
        this.fileSourceBitrate = str2;
        this.fileSourceFps = str3;
        this.fileAfterCompressResolution = str4;
        this.fileAfterCompressBitrate = str5;
        this.fileAfterCompressUseHwEncode = str6;
        this.fileAfterCompressFps = str7;
        this.materialId = str8;
        this.materialType = str9;
        this.fileSourceFileSize = l;
        this.materialIdEdited = str10;
        this.materialPathEdited = str11;
        this.importVqscore = f;
    }
}
