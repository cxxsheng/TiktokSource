package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SourceStageClassicSceneParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SourceStageClassicSceneParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<SourceStageClassicSceneParams> CREATOR = new Parcelable.Creator<SourceStageClassicSceneParams>() { // from class: X.0TcC
        @Override // android.os.Parcelable.Creator
        public final SourceStageClassicSceneParams[] newArray(int i) {
            return new SourceStageClassicSceneParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SourceStageClassicSceneParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SourceStageClassicSceneParams(parcel.readString());
        }
    };

    @SerializedName("runtime_preview_resolution")
    public String runtimePreviewResolution;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.runtimePreviewResolution);
    }

    public final String getRuntimePreviewResolution() {
        return this.runtimePreviewResolution;
    }

    public SourceStageClassicSceneParams() {
        this(null);
    }

    public final void setRuntimePreviewResolution(String str) {
        this.runtimePreviewResolution = str;
    }

    public SourceStageClassicSceneParams(String str) {
        this.runtimePreviewResolution = str;
    }
}
