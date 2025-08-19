package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SourceStageCanvasSceneParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class SourceStageCanvasSceneParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<SourceStageCanvasSceneParams> CREATOR = new Parcelable.Creator<SourceStageCanvasSceneParams>() { // from class: X.0RX9
        @Override // android.os.Parcelable.Creator
        public final SourceStageCanvasSceneParams[] newArray(int i) {
            return new SourceStageCanvasSceneParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SourceStageCanvasSceneParams createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new SourceStageCanvasSceneParams(z, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readFloat(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("file_after_cut_resolution")
    public String fileAfterCutResolution;

    @SerializedName("file_last_select_resolution")
    public String fileLastSelectResolution;

    @SerializedName("file_resolution")
    public String fileResolution;

    @SerializedName("runtime_is_from_shoot")
    public boolean runtimeIsFromShoot;

    @SerializedName("runtime_limit_resolution")
    public String runtimeLimitResolution;

    @SerializedName("runtime_media_info_resolution")
    public String runtimeMediaInfoResolution;

    @SerializedName("runtime_scale")
    public float runtimeScale;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.runtimeIsFromShoot ? 1 : 0);
        dest.writeString(this.fileResolution);
        dest.writeString(this.fileAfterCutResolution);
        dest.writeString(this.runtimeLimitResolution);
        dest.writeFloat(this.runtimeScale);
        dest.writeString(this.runtimeMediaInfoResolution);
        dest.writeString(this.fileLastSelectResolution);
    }

    public final String getFileAfterCutResolution() {
        return this.fileAfterCutResolution;
    }

    public final String getFileLastSelectResolution() {
        return this.fileLastSelectResolution;
    }

    public final String getFileResolution() {
        return this.fileResolution;
    }

    public final boolean getRuntimeIsFromShoot() {
        return this.runtimeIsFromShoot;
    }

    public final String getRuntimeLimitResolution() {
        return this.runtimeLimitResolution;
    }

    public final String getRuntimeMediaInfoResolution() {
        return this.runtimeMediaInfoResolution;
    }

    public final float getRuntimeScale() {
        return this.runtimeScale;
    }

    public SourceStageCanvasSceneParams() {
        this(false, null, null, null, 0.0f, null, null);
    }

    public final void setFileAfterCutResolution(String str) {
        this.fileAfterCutResolution = str;
    }

    public final void setFileLastSelectResolution(String str) {
        this.fileLastSelectResolution = str;
    }

    public final void setFileResolution(String str) {
        this.fileResolution = str;
    }

    public final void setRuntimeIsFromShoot(boolean z) {
        this.runtimeIsFromShoot = z;
    }

    public final void setRuntimeLimitResolution(String str) {
        this.runtimeLimitResolution = str;
    }

    public final void setRuntimeMediaInfoResolution(String str) {
        this.runtimeMediaInfoResolution = str;
    }

    public final void setRuntimeScale(float f) {
        this.runtimeScale = f;
    }

    public SourceStageCanvasSceneParams(boolean z, String str, String str2, String str3, float f, String str4, String str5) {
        this.runtimeIsFromShoot = z;
        this.fileResolution = str;
        this.fileAfterCutResolution = str2;
        this.runtimeLimitResolution = str3;
        this.runtimeScale = f;
        this.runtimeMediaInfoResolution = str4;
        this.fileLastSelectResolution = str5;
    }
}
