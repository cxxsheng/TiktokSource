package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class UploadSaveModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<UploadSaveModel> CREATOR = new Parcelable.Creator<UploadSaveModel>() { // from class: X.0Kq8
        @Override // android.os.Parcelable.Creator
        public final UploadSaveModel[] newArray(int i) {
            return new UploadSaveModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UploadSaveModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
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
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            return new UploadSaveModel(z, z2, string, string2, i, z3, z4, z5, parcel.readInt());
        }
    };

    @SerializedName("enable_silent_enhancement")
    public boolean enableSilentEnhancement;

    @SerializedName("is_save_local")
    public boolean isSaveLocal;

    @SerializedName("is_water_mark")
    public boolean isWaterMark;

    @SerializedName("local_final_path")
    public String localFinalPath;

    @SerializedName("local_temp_path")
    public String localTempPath;

    @SerializedName("save_private_path")
    public boolean savePrivatePath;

    @SerializedName("save_to_album")
    public boolean saveToAlbum;

    @SerializedName("save_type")
    public int saveType;

    @SerializedName("watermark_strategy")
    public int watermarkStrategy;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isWaterMark ? 1 : 0);
        dest.writeInt(this.isSaveLocal ? 1 : 0);
        dest.writeString(this.localTempPath);
        dest.writeString(this.localFinalPath);
        dest.writeInt(this.saveType);
        dest.writeInt(this.saveToAlbum ? 1 : 0);
        dest.writeInt(this.savePrivatePath ? 1 : 0);
        dest.writeInt(this.enableSilentEnhancement ? 1 : 0);
        dest.writeInt(this.watermarkStrategy);
    }

    public final boolean getEnableSilentEnhancement() {
        return this.enableSilentEnhancement;
    }

    public final String getLocalFinalPath() {
        return this.localFinalPath;
    }

    public final String getLocalTempPath() {
        return this.localTempPath;
    }

    public final boolean getSavePrivatePath() {
        return this.savePrivatePath;
    }

    public final boolean getSaveToAlbum() {
        return this.saveToAlbum;
    }

    public final int getSaveType() {
        return this.saveType;
    }

    public final int getWatermarkStrategy() {
        return this.watermarkStrategy;
    }

    public final boolean isSaveLocal() {
        return this.isSaveLocal;
    }

    public final boolean isWaterMark() {
        return this.isWaterMark;
    }

    public UploadSaveModel() {
        this(false, false, null, null, 0, false, false, false, 0);
    }

    public final void setEnableSilentEnhancement(boolean z) {
        this.enableSilentEnhancement = z;
    }

    public final void setLocalFinalPath(String str) {
        this.localFinalPath = str;
    }

    public final void setLocalTempPath(String str) {
        this.localTempPath = str;
    }

    public final void setSaveLocal(boolean z) {
        this.isSaveLocal = z;
    }

    public final void setSavePrivatePath(boolean z) {
        this.savePrivatePath = z;
    }

    public final void setSaveToAlbum(boolean z) {
        this.saveToAlbum = z;
    }

    public final void setSaveType(int i) {
        this.saveType = i;
    }

    public final void setWaterMark(boolean z) {
        this.isWaterMark = z;
    }

    public final void setWatermarkStrategy(int i) {
        this.watermarkStrategy = i;
    }

    public UploadSaveModel(boolean z, boolean z2, String str, String str2, int i, boolean z3, boolean z4, boolean z5, int i2) {
        this.isWaterMark = z;
        this.isSaveLocal = z2;
        this.localTempPath = str;
        this.localFinalPath = str2;
        this.saveType = i;
        this.saveToAlbum = z3;
        this.savePrivatePath = z4;
        this.enableSilentEnhancement = z5;
        this.watermarkStrategy = i2;
    }
}
