package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SourceStageShootSceneParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class SourceStageShootSceneParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<SourceStageShootSceneParams> CREATOR = new Parcelable.Creator<SourceStageShootSceneParams>() { // from class: X.0FtW
        @Override // android.os.Parcelable.Creator
        public final SourceStageShootSceneParams[] newArray(int i) {
            return new SourceStageShootSceneParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SourceStageShootSceneParams createFromParcel(Parcel parcel) {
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
            Float fValueOf = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() != 0) {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            return new SourceStageShootSceneParams(z, string, string2, string3, string4, lValueOf, fValueOf);
        }
    };

    @SerializedName("material_id")
    public String materialId;

    @SerializedName("material_type")
    public String materialType;

    @SerializedName("runtime_file_size")
    public Long runtimeFileSize;

    @SerializedName("runtime_is_shoot_hd")
    public boolean runtimeIsShootHd;

    @SerializedName("runtime_live_photo_resolution")
    public String runtimeLivePhotoResolution;

    @SerializedName("runtime_shoot_resolution")
    public String runtimeShootResolution;

    @SerializedName("shoot_hd_vqscore")
    public Float shootHdVqscore;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.runtimeIsShootHd ? 1 : 0);
        dest.writeString(this.runtimeShootResolution);
        dest.writeString(this.runtimeLivePhotoResolution);
        dest.writeString(this.materialId);
        dest.writeString(this.materialType);
        Long l = this.runtimeFileSize;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Float f = this.shootHdVqscore;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final String getMaterialType() {
        return this.materialType;
    }

    public final Long getRuntimeFileSize() {
        return this.runtimeFileSize;
    }

    public final boolean getRuntimeIsShootHd() {
        return this.runtimeIsShootHd;
    }

    public final String getRuntimeLivePhotoResolution() {
        return this.runtimeLivePhotoResolution;
    }

    public final String getRuntimeShootResolution() {
        return this.runtimeShootResolution;
    }

    public final Float getShootHdVqscore() {
        return this.shootHdVqscore;
    }

    public SourceStageShootSceneParams() {
        this(false, null, null, null, null, null, null);
    }

    public final void setMaterialId(String str) {
        this.materialId = str;
    }

    public final void setMaterialType(String str) {
        this.materialType = str;
    }

    public final void setRuntimeFileSize(Long l) {
        this.runtimeFileSize = l;
    }

    public final void setRuntimeIsShootHd(boolean z) {
        this.runtimeIsShootHd = z;
    }

    public final void setRuntimeLivePhotoResolution(String str) {
        this.runtimeLivePhotoResolution = str;
    }

    public final void setRuntimeShootResolution(String str) {
        this.runtimeShootResolution = str;
    }

    public final void setShootHdVqscore(Float f) {
        this.shootHdVqscore = f;
    }

    public SourceStageShootSceneParams(boolean z, String str, String str2, String str3, String str4, Long l, Float f) {
        this.runtimeIsShootHd = z;
        this.runtimeShootResolution = str;
        this.runtimeLivePhotoResolution = str2;
        this.materialId = str3;
        this.materialType = str4;
        this.runtimeFileSize = l;
        this.shootHdVqscore = f;
    }
}
