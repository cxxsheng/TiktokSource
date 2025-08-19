package com.ss.android.ugc.aweme.videoquality.watch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityABTestParams;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityBaseParams;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchSession;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class VideoQualityWatchSession implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoQualityWatchSession> CREATOR = new Parcelable.Creator<VideoQualityWatchSession>() { // from class: X.0zy0
        @Override // android.os.Parcelable.Creator
        public final VideoQualityWatchSession[] newArray(int i) {
            return new VideoQualityWatchSession[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoQualityWatchSession createFromParcel(Parcel parcel) {
            VideoQualityBaseParams videoQualityBaseParamsCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            VideoQualityABTestParams videoQualityABTestParamsCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                videoQualityBaseParamsCreateFromParcel = null;
            } else {
                videoQualityBaseParamsCreateFromParcel = VideoQualityBaseParams.CREATOR.createFromParcel(parcel);
            }
            VideoQualityBaseParams videoQualityBaseParams = videoQualityBaseParamsCreateFromParcel;
            if (parcel.readInt() != 0) {
                videoQualityABTestParamsCreateFromParcel = VideoQualityABTestParams.CREATOR.createFromParcel(parcel);
            }
            return new VideoQualityWatchSession(videoQualityBaseParams, videoQualityABTestParamsCreateFromParcel, (VideoQualityParams) parcel.readParcelable(VideoQualityWatchSession.class.getClassLoader()));
        }
    };

    @SerializedName("abtest")
    public VideoQualityABTestParams abtestParams;

    @SerializedName("base")
    public VideoQualityBaseParams baseParams;

    @SerializedName("runtime")
    public VideoQualityParams runtimeParams;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        VideoQualityBaseParams videoQualityBaseParams = this.baseParams;
        if (videoQualityBaseParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            videoQualityBaseParams.writeToParcel(dest, i);
        }
        VideoQualityABTestParams videoQualityABTestParams = this.abtestParams;
        if (videoQualityABTestParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            videoQualityABTestParams.writeToParcel(dest, i);
        }
        dest.writeParcelable(this.runtimeParams, i);
    }

    public final VideoQualityABTestParams getAbtestParams() {
        return this.abtestParams;
    }

    public final VideoQualityBaseParams getBaseParams() {
        return this.baseParams;
    }

    public final VideoQualityParams getRuntimeParams() {
        return this.runtimeParams;
    }

    public VideoQualityWatchSession() {
        this(null, null, null);
    }

    public final void setAbtestParams(VideoQualityABTestParams videoQualityABTestParams) {
        this.abtestParams = videoQualityABTestParams;
    }

    public final void setBaseParams(VideoQualityBaseParams videoQualityBaseParams) {
        this.baseParams = videoQualityBaseParams;
    }

    public final void setRuntimeParams(VideoQualityParams videoQualityParams) {
        this.runtimeParams = videoQualityParams;
    }

    public VideoQualityWatchSession(VideoQualityBaseParams videoQualityBaseParams, VideoQualityABTestParams videoQualityABTestParams, VideoQualityParams videoQualityParams) {
        this.baseParams = videoQualityBaseParams;
        this.abtestParams = videoQualityABTestParams;
        this.runtimeParams = videoQualityParams;
    }
}
