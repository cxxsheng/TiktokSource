package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.EditStageVideoSceneParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class EditStageVideoSceneParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditStageVideoSceneParams> CREATOR = new Parcelable.Creator<EditStageVideoSceneParams>() { // from class: X.0TRI
        @Override // android.os.Parcelable.Creator
        public final EditStageVideoSceneParams[] newArray(int i) {
            return new EditStageVideoSceneParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditStageVideoSceneParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditStageVideoSceneParams(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("runtime_canvas_benchmark_resolution")
    public String runtimeCanvasBenchmarkResolution;

    @SerializedName("runtime_fps")
    public int runtimeFps;

    @SerializedName("runtime_info_sticker_dynamic")
    public String runtimeInfoStickerDynamic;

    @SerializedName("runtime_info_sticker_ids")
    public String runtimeInfoStickerIds;

    @SerializedName("runtime_source_resolution")
    public String runtimeSourceResolution;

    @SerializedName("runtime_surface_resolution")
    public String runtimeSurfaceResolution;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.runtimeFps);
        dest.writeString(this.runtimeSourceResolution);
        dest.writeString(this.runtimeCanvasBenchmarkResolution);
        dest.writeString(this.runtimeSurfaceResolution);
        dest.writeString(this.runtimeInfoStickerIds);
        dest.writeString(this.runtimeInfoStickerDynamic);
    }

    public final String getRuntimeCanvasBenchmarkResolution() {
        return this.runtimeCanvasBenchmarkResolution;
    }

    public final int getRuntimeFps() {
        return this.runtimeFps;
    }

    public final String getRuntimeInfoStickerDynamic() {
        return this.runtimeInfoStickerDynamic;
    }

    public final String getRuntimeInfoStickerIds() {
        return this.runtimeInfoStickerIds;
    }

    public final String getRuntimeSourceResolution() {
        return this.runtimeSourceResolution;
    }

    public final String getRuntimeSurfaceResolution() {
        return this.runtimeSurfaceResolution;
    }

    public EditStageVideoSceneParams() {
        this(0, null, null, null, null, null);
    }

    public final void setRuntimeCanvasBenchmarkResolution(String str) {
        this.runtimeCanvasBenchmarkResolution = str;
    }

    public final void setRuntimeFps(int i) {
        this.runtimeFps = i;
    }

    public final void setRuntimeInfoStickerDynamic(String str) {
        this.runtimeInfoStickerDynamic = str;
    }

    public final void setRuntimeInfoStickerIds(String str) {
        this.runtimeInfoStickerIds = str;
    }

    public final void setRuntimeSourceResolution(String str) {
        this.runtimeSourceResolution = str;
    }

    public final void setRuntimeSurfaceResolution(String str) {
        this.runtimeSurfaceResolution = str;
    }

    public EditStageVideoSceneParams(int i, String str, String str2, String str3, String str4, String str5) {
        this.runtimeFps = i;
        this.runtimeSourceResolution = str;
        this.runtimeCanvasBenchmarkResolution = str2;
        this.runtimeSurfaceResolution = str3;
        this.runtimeInfoStickerIds = str4;
        this.runtimeInfoStickerDynamic = str5;
    }
}
