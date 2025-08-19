package com.ss.android.ugc.aweme.videoquality.watch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityABTestParams;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityCanvasABTestParams;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityEditABTestParams;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityImportABTestParams;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityPublishABTestParams;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityRecordABTestParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class VideoQualityABTestParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoQualityABTestParams> CREATOR = new Parcelable.Creator<VideoQualityABTestParams>() { // from class: X.0zy4
        @Override // android.os.Parcelable.Creator
        public final VideoQualityABTestParams[] newArray(int i) {
            return new VideoQualityABTestParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoQualityABTestParams createFromParcel(Parcel parcel) {
            VideoQualityRecordABTestParams videoQualityRecordABTestParamsCreateFromParcel;
            VideoQualityImportABTestParams videoQualityImportABTestParamsCreateFromParcel;
            VideoQualityCanvasABTestParams videoQualityCanvasABTestParamsCreateFromParcel;
            VideoQualityEditABTestParams videoQualityEditABTestParamsCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            VideoQualityPublishABTestParams videoQualityPublishABTestParamsCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                videoQualityRecordABTestParamsCreateFromParcel = null;
            } else {
                videoQualityRecordABTestParamsCreateFromParcel = VideoQualityRecordABTestParams.CREATOR.createFromParcel(parcel);
            }
            VideoQualityRecordABTestParams videoQualityRecordABTestParams = videoQualityRecordABTestParamsCreateFromParcel;
            if (parcel.readInt() == 0) {
                videoQualityImportABTestParamsCreateFromParcel = null;
            } else {
                videoQualityImportABTestParamsCreateFromParcel = VideoQualityImportABTestParams.CREATOR.createFromParcel(parcel);
            }
            VideoQualityImportABTestParams videoQualityImportABTestParams = videoQualityImportABTestParamsCreateFromParcel;
            if (parcel.readInt() == 0) {
                videoQualityCanvasABTestParamsCreateFromParcel = null;
            } else {
                videoQualityCanvasABTestParamsCreateFromParcel = VideoQualityCanvasABTestParams.CREATOR.createFromParcel(parcel);
            }
            VideoQualityCanvasABTestParams videoQualityCanvasABTestParams = videoQualityCanvasABTestParamsCreateFromParcel;
            if (parcel.readInt() == 0) {
                videoQualityEditABTestParamsCreateFromParcel = null;
            } else {
                videoQualityEditABTestParamsCreateFromParcel = VideoQualityEditABTestParams.CREATOR.createFromParcel(parcel);
            }
            VideoQualityEditABTestParams videoQualityEditABTestParams = videoQualityEditABTestParamsCreateFromParcel;
            if (parcel.readInt() != 0) {
                videoQualityPublishABTestParamsCreateFromParcel = VideoQualityPublishABTestParams.CREATOR.createFromParcel(parcel);
            }
            return new VideoQualityABTestParams(videoQualityRecordABTestParams, videoQualityImportABTestParams, videoQualityCanvasABTestParams, videoQualityEditABTestParams, videoQualityPublishABTestParamsCreateFromParcel);
        }
    };

    @SerializedName("abtest_canvas")
    public VideoQualityCanvasABTestParams canvasParams;

    @SerializedName("abtest_edit")
    public VideoQualityEditABTestParams editParams;

    @SerializedName("abtest_import")
    public VideoQualityImportABTestParams importParams;

    @SerializedName("abtest_publish")
    public VideoQualityPublishABTestParams publishParams;

    @SerializedName("abtest_record")
    public VideoQualityRecordABTestParams recordParams;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        VideoQualityRecordABTestParams videoQualityRecordABTestParams = this.recordParams;
        if (videoQualityRecordABTestParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            videoQualityRecordABTestParams.writeToParcel(dest, i);
        }
        VideoQualityImportABTestParams videoQualityImportABTestParams = this.importParams;
        if (videoQualityImportABTestParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            videoQualityImportABTestParams.writeToParcel(dest, i);
        }
        VideoQualityCanvasABTestParams videoQualityCanvasABTestParams = this.canvasParams;
        if (videoQualityCanvasABTestParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            videoQualityCanvasABTestParams.writeToParcel(dest, i);
        }
        VideoQualityEditABTestParams videoQualityEditABTestParams = this.editParams;
        if (videoQualityEditABTestParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            videoQualityEditABTestParams.writeToParcel(dest, i);
        }
        VideoQualityPublishABTestParams videoQualityPublishABTestParams = this.publishParams;
        if (videoQualityPublishABTestParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            videoQualityPublishABTestParams.writeToParcel(dest, i);
        }
    }

    public final VideoQualityCanvasABTestParams getCanvasParams() {
        return this.canvasParams;
    }

    public final VideoQualityEditABTestParams getEditParams() {
        return this.editParams;
    }

    public final VideoQualityImportABTestParams getImportParams() {
        return this.importParams;
    }

    public final VideoQualityPublishABTestParams getPublishParams() {
        return this.publishParams;
    }

    public final VideoQualityRecordABTestParams getRecordParams() {
        return this.recordParams;
    }

    public VideoQualityABTestParams() {
        this(null, null, null, null, null);
    }

    public final void setCanvasParams(VideoQualityCanvasABTestParams videoQualityCanvasABTestParams) {
        this.canvasParams = videoQualityCanvasABTestParams;
    }

    public final void setEditParams(VideoQualityEditABTestParams videoQualityEditABTestParams) {
        this.editParams = videoQualityEditABTestParams;
    }

    public final void setImportParams(VideoQualityImportABTestParams videoQualityImportABTestParams) {
        this.importParams = videoQualityImportABTestParams;
    }

    public final void setPublishParams(VideoQualityPublishABTestParams videoQualityPublishABTestParams) {
        this.publishParams = videoQualityPublishABTestParams;
    }

    public final void setRecordParams(VideoQualityRecordABTestParams videoQualityRecordABTestParams) {
        this.recordParams = videoQualityRecordABTestParams;
    }

    public VideoQualityABTestParams(VideoQualityRecordABTestParams videoQualityRecordABTestParams, VideoQualityImportABTestParams videoQualityImportABTestParams, VideoQualityCanvasABTestParams videoQualityCanvasABTestParams, VideoQualityEditABTestParams videoQualityEditABTestParams, VideoQualityPublishABTestParams videoQualityPublishABTestParams) {
        this.recordParams = videoQualityRecordABTestParams;
        this.importParams = videoQualityImportABTestParams;
        this.canvasParams = videoQualityCanvasABTestParams;
        this.editParams = videoQualityEditABTestParams;
        this.publishParams = videoQualityPublishABTestParams;
    }
}
