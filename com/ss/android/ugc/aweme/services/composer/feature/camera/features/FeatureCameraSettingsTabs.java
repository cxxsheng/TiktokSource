package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureCameraSettingsTabs implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraSettingsTabs> CREATOR = new Creator();

    @SerializedName("FRONT_CAMERA_MIRROR")
    public EnableMode frontCameraMirror;

    @SerializedName("GRID")
    public EnableMode grid;

    @SerializedName("max_duration")
    public EnableMode maxDuration;

    @SerializedName("MULTI_CAM_ZOOM")
    public EnableMode multiCamZoom;

    @SerializedName("multi_ratio")
    public EnableMode multiRatio;

    @SerializedName("PHOTO_SAVE")
    public EnableMode photoSave;

    @SerializedName("VOLUME_RECORD")
    public EnableMode volumeRecord;

    public static final class Creator implements Parcelable.Creator<FeatureCameraSettingsTabs> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraSettingsTabs createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeatureCameraSettingsTabs(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() != 0 ? EnableMode.valueOf(parcel.readString()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraSettingsTabs[] newArray(int i) {
            return new FeatureCameraSettingsTabs[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EnableMode enableMode = this.multiRatio;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
        EnableMode enableMode2 = this.maxDuration;
        if (enableMode2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode2.name());
        }
        EnableMode enableMode3 = this.photoSave;
        if (enableMode3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode3.name());
        }
        EnableMode enableMode4 = this.volumeRecord;
        if (enableMode4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode4.name());
        }
        EnableMode enableMode5 = this.frontCameraMirror;
        if (enableMode5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode5.name());
        }
        EnableMode enableMode6 = this.multiCamZoom;
        if (enableMode6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode6.name());
        }
        EnableMode enableMode7 = this.grid;
        if (enableMode7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode7.name());
        }
    }

    public final EnableMode getFrontCameraMirror() {
        return this.frontCameraMirror;
    }

    public final EnableMode getGrid() {
        return this.grid;
    }

    public final EnableMode getMaxDuration() {
        return this.maxDuration;
    }

    public final EnableMode getMultiCamZoom() {
        return this.multiCamZoom;
    }

    public final EnableMode getMultiRatio() {
        return this.multiRatio;
    }

    public final EnableMode getPhotoSave() {
        return this.photoSave;
    }

    public final EnableMode getVolumeRecord() {
        return this.volumeRecord;
    }

    public FeatureCameraSettingsTabs() {
        this(null, null, null, null, null, null, null);
    }

    public final void setFrontCameraMirror(EnableMode enableMode) {
        this.frontCameraMirror = enableMode;
    }

    public final void setGrid(EnableMode enableMode) {
        this.grid = enableMode;
    }

    public final void setMaxDuration(EnableMode enableMode) {
        this.maxDuration = enableMode;
    }

    public final void setMultiCamZoom(EnableMode enableMode) {
        this.multiCamZoom = enableMode;
    }

    public final void setMultiRatio(EnableMode enableMode) {
        this.multiRatio = enableMode;
    }

    public final void setPhotoSave(EnableMode enableMode) {
        this.photoSave = enableMode;
    }

    public final void setVolumeRecord(EnableMode enableMode) {
        this.volumeRecord = enableMode;
    }

    public FeatureCameraSettingsTabs(EnableMode enableMode, EnableMode enableMode2, EnableMode enableMode3, EnableMode enableMode4, EnableMode enableMode5, EnableMode enableMode6, EnableMode enableMode7) {
        this.multiRatio = enableMode;
        this.maxDuration = enableMode2;
        this.photoSave = enableMode3;
        this.volumeRecord = enableMode4;
        this.frontCameraMirror = enableMode5;
        this.multiCamZoom = enableMode6;
        this.grid = enableMode7;
    }
}
