package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SourceStageImageSceneParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SourceStageImageSceneParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<SourceStageImageSceneParams> CREATOR = new Parcelable.Creator<SourceStageImageSceneParams>() { // from class: X.0TcE
        @Override // android.os.Parcelable.Creator
        public final SourceStageImageSceneParams[] newArray(int i) {
            return new SourceStageImageSceneParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SourceStageImageSceneParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SourceStageImageSceneParams(parcel.readString());
        }
    };

    @SerializedName("runtime_source_resolution")
    public String runtimeSourceResolution;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.runtimeSourceResolution);
    }

    public final String getRuntimeSourceResolution() {
        return this.runtimeSourceResolution;
    }

    public SourceStageImageSceneParams() {
        this(null);
    }

    public final void setRuntimeSourceResolution(String str) {
        this.runtimeSourceResolution = str;
    }

    public SourceStageImageSceneParams(String str) {
        this.runtimeSourceResolution = str;
    }
}
