package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SourceStageRecordSegmentParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SourceStageRecordSegmentParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<SourceStageRecordSegmentParams> CREATOR = new Parcelable.Creator<SourceStageRecordSegmentParams>() { // from class: X.0Tc9
        @Override // android.os.Parcelable.Creator
        public final SourceStageRecordSegmentParams[] newArray(int i) {
            return new SourceStageRecordSegmentParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SourceStageRecordSegmentParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SourceStageRecordSegmentParams(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readString());
        }
    };

    @SerializedName("material_id")
    public String materialId;

    @SerializedName("material_type")
    public String materialType;

    @SerializedName("runtime_shot_output_bitrate")
    public int runtimeShotOutputBitrate;

    @SerializedName("runtime_shot_output_file_size")
    public long runtimeShotOutputFileSize;

    @SerializedName("runtime_shot_output_fps")
    public int runtimeShotOutputFps;

    @SerializedName("runtime_shot_output_resolution")
    public String runtimeShotOutputResolution;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.materialId);
        dest.writeInt(this.runtimeShotOutputFps);
        dest.writeString(this.runtimeShotOutputResolution);
        dest.writeInt(this.runtimeShotOutputBitrate);
        dest.writeLong(this.runtimeShotOutputFileSize);
        dest.writeString(this.materialType);
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final String getMaterialType() {
        return this.materialType;
    }

    public final int getRuntimeShotOutputBitrate() {
        return this.runtimeShotOutputBitrate;
    }

    public final long getRuntimeShotOutputFileSize() {
        return this.runtimeShotOutputFileSize;
    }

    public final int getRuntimeShotOutputFps() {
        return this.runtimeShotOutputFps;
    }

    public final String getRuntimeShotOutputResolution() {
        return this.runtimeShotOutputResolution;
    }

    public SourceStageRecordSegmentParams() {
        this(null, 0, null, 0, 0L, null);
    }

    public final void setMaterialId(String str) {
        this.materialId = str;
    }

    public final void setMaterialType(String str) {
        this.materialType = str;
    }

    public final void setRuntimeShotOutputBitrate(int i) {
        this.runtimeShotOutputBitrate = i;
    }

    public final void setRuntimeShotOutputFileSize(long j) {
        this.runtimeShotOutputFileSize = j;
    }

    public final void setRuntimeShotOutputFps(int i) {
        this.runtimeShotOutputFps = i;
    }

    public final void setRuntimeShotOutputResolution(String str) {
        this.runtimeShotOutputResolution = str;
    }

    public SourceStageRecordSegmentParams(String str, int i, String str2, int i2, long j, String str3) {
        this.materialId = str;
        this.runtimeShotOutputFps = i;
        this.runtimeShotOutputResolution = str2;
        this.runtimeShotOutputBitrate = i2;
        this.runtimeShotOutputFileSize = j;
        this.materialType = str3;
    }
}
