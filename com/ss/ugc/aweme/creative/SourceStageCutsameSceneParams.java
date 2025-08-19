package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SourceStageCutsameSceneParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SourceStageCutsameSceneParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<SourceStageCutsameSceneParams> CREATOR = new Parcelable.Creator<SourceStageCutsameSceneParams>() { // from class: X.0TcD
        @Override // android.os.Parcelable.Creator
        public final SourceStageCutsameSceneParams[] newArray(int i) {
            return new SourceStageCutsameSceneParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SourceStageCutsameSceneParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SourceStageCutsameSceneParams(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("runtime_template_preview_resolution")
    public String runtimeTemplatePreviewResolution;

    @SerializedName("runtime_template_resolution")
    public String runtimeTemplateResolution;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.runtimeTemplateResolution);
        dest.writeString(this.runtimeTemplatePreviewResolution);
    }

    public final String getRuntimeTemplatePreviewResolution() {
        return this.runtimeTemplatePreviewResolution;
    }

    public final String getRuntimeTemplateResolution() {
        return this.runtimeTemplateResolution;
    }

    public SourceStageCutsameSceneParams() {
        this(null, null);
    }

    public final void setRuntimeTemplatePreviewResolution(String str) {
        this.runtimeTemplatePreviewResolution = str;
    }

    public final void setRuntimeTemplateResolution(String str) {
        this.runtimeTemplateResolution = str;
    }

    public SourceStageCutsameSceneParams(String str, String str2) {
        this.runtimeTemplateResolution = str;
        this.runtimeTemplatePreviewResolution = str2;
    }
}
