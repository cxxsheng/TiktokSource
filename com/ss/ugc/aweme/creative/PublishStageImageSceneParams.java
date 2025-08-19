package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.PublishStageImageSceneParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PublishStageImageSceneParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishStageImageSceneParams> CREATOR = new Parcelable.Creator<PublishStageImageSceneParams>() { // from class: X.0FtR
        @Override // android.os.Parcelable.Creator
        public final PublishStageImageSceneParams[] newArray(int i) {
            return new PublishStageImageSceneParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishStageImageSceneParams createFromParcel(Parcel parcel) {
            Long lValueOf;
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Float fValueOf = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            return new PublishStageImageSceneParams(string, string2, string3, lValueOf, string4, boolValueOf, string5, string6, fValueOf);
        }
    };

    @SerializedName("codec_type")
    public String codecType;

    @SerializedName("color_space")
    public String colorSpace;

    @SerializedName("compile_file_vqscore")
    public Float compileFileVqscore;

    @SerializedName("file_output_resolution")
    public String fileOutputResolution;

    @SerializedName("file_output_size")
    public Long fileOutputSize;

    @SerializedName("file_source_resolution")
    public String fileSourceResolution;

    @SerializedName("is_reencode")
    public Boolean isReencode;

    @SerializedName("material_id")
    public String materialId;

    @SerializedName("pack_uuid")
    public String packUuid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.fileSourceResolution);
        dest.writeString(this.fileOutputResolution);
        dest.writeString(this.materialId);
        Long l = this.fileOutputSize;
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
        dest.writeString(this.colorSpace);
        dest.writeString(this.codecType);
        Float f = this.compileFileVqscore;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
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

    public final String getFileOutputResolution() {
        return this.fileOutputResolution;
    }

    public final Long getFileOutputSize() {
        return this.fileOutputSize;
    }

    public final String getFileSourceResolution() {
        return this.fileSourceResolution;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final String getPackUuid() {
        return this.packUuid;
    }

    public final Boolean isReencode() {
        return this.isReencode;
    }

    public PublishStageImageSceneParams() {
        this(null, null, null, null, null, null, null, null, null);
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

    public final void setFileOutputResolution(String str) {
        this.fileOutputResolution = str;
    }

    public final void setFileOutputSize(Long l) {
        this.fileOutputSize = l;
    }

    public final void setFileSourceResolution(String str) {
        this.fileSourceResolution = str;
    }

    public final void setMaterialId(String str) {
        this.materialId = str;
    }

    public final void setPackUuid(String str) {
        this.packUuid = str;
    }

    public final void setReencode(Boolean bool) {
        this.isReencode = bool;
    }

    public PublishStageImageSceneParams(String str, String str2, String str3, Long l, String str4, Boolean bool, String str5, String str6, Float f) {
        this.fileSourceResolution = str;
        this.fileOutputResolution = str2;
        this.materialId = str3;
        this.fileOutputSize = l;
        this.packUuid = str4;
        this.isReencode = bool;
        this.colorSpace = str5;
        this.codecType = str6;
        this.compileFileVqscore = f;
    }
}
