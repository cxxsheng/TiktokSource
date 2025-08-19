package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SourceStageRecordSegmentParams;
import com.ss.ugc.aweme.creative.SourceStageShootLivePhotoParams;
import com.ss.ugc.aweme.creative.SourceStageShootSceneParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SourceStageShootLivePhotoParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<SourceStageShootLivePhotoParams> CREATOR = new Parcelable.Creator<SourceStageShootLivePhotoParams>() { // from class: X.0Tc7
        @Override // android.os.Parcelable.Creator
        public final SourceStageShootLivePhotoParams[] newArray(int i) {
            return new SourceStageShootLivePhotoParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SourceStageShootLivePhotoParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SourceStageShootLivePhotoParams((SourceStageShootSceneParams) parcel.readParcelable(SourceStageShootLivePhotoParams.class.getClassLoader()), (SourceStageRecordSegmentParams) parcel.readParcelable(SourceStageShootLivePhotoParams.class.getClassLoader()));
        }
    };

    @SerializedName("runtime_live_photo_record_params")
    public SourceStageRecordSegmentParams runtimeLivePhotoRecordParams;

    @SerializedName("runtime_live_photo_shoot_params")
    public SourceStageShootSceneParams runtimeLivePhotoShootParams;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.runtimeLivePhotoShootParams, i);
        dest.writeParcelable(this.runtimeLivePhotoRecordParams, i);
    }

    public final SourceStageRecordSegmentParams getRuntimeLivePhotoRecordParams() {
        return this.runtimeLivePhotoRecordParams;
    }

    public final SourceStageShootSceneParams getRuntimeLivePhotoShootParams() {
        return this.runtimeLivePhotoShootParams;
    }

    public SourceStageShootLivePhotoParams() {
        this(null, null);
    }

    public final void setRuntimeLivePhotoRecordParams(SourceStageRecordSegmentParams sourceStageRecordSegmentParams) {
        this.runtimeLivePhotoRecordParams = sourceStageRecordSegmentParams;
    }

    public final void setRuntimeLivePhotoShootParams(SourceStageShootSceneParams sourceStageShootSceneParams) {
        this.runtimeLivePhotoShootParams = sourceStageShootSceneParams;
    }

    public SourceStageShootLivePhotoParams(SourceStageShootSceneParams sourceStageShootSceneParams, SourceStageRecordSegmentParams sourceStageRecordSegmentParams) {
        this.runtimeLivePhotoShootParams = sourceStageShootSceneParams;
        this.runtimeLivePhotoRecordParams = sourceStageRecordSegmentParams;
    }
}
