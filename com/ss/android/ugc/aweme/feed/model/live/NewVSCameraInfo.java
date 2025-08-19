package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.vs.VSCameraInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class NewVSCameraInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<NewVSCameraInfo> CREATOR = new C445510HSg(NewVSCameraInfo.class);

    @SerializedName("camera_id")
    public long cameraId;

    @SerializedName("camera_id_str")
    public String cameraIdStr;

    @SerializedName("cover")
    public LiveImageModel cover;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("start_time")
    public long startTim;

    @SerializedName("stream_info")
    public LiveStreamUrl streamUrl;

    @SerializedName("style")
    public int style;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("cover_vertical")
    public LiveImageModel verticalCover;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.cameraId);
        parcel.writeString(this.cameraIdStr);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.cover, i);
        parcel.writeParcelable(this.verticalCover, i);
        parcel.writeParcelable(this.streamUrl, i);
        parcel.writeLong(this.startTim);
        parcel.writeLong(this.endTime);
        parcel.writeInt(this.style);
    }

    public NewVSCameraInfo() {
    }

    public VSCameraInfo convertToVSCameraInfo() {
        LiveStreamUrlExtra extra;
        VSCameraInfo vSCameraInfo = new VSCameraInfo();
        vSCameraInfo.cameraId = this.cameraId;
        vSCameraInfo.cameraIdStr = this.cameraIdStr;
        LiveImageModel liveImageModel = this.cover;
        vSCameraInfo.cover = liveImageModel;
        vSCameraInfo.verticalCover = liveImageModel;
        vSCameraInfo.startTim = this.startTim;
        vSCameraInfo.endTime = this.endTime;
        vSCameraInfo.style = this.style;
        if (this.streamUrl != null) {
            StreamUrlStruct streamUrlStruct = new StreamUrlStruct();
            LiveStreamUrl liveStreamUrl = this.streamUrl;
            streamUrlStruct.liveCoreSDKData = liveStreamUrl.liveCoreSDKData;
            if (liveStreamUrl.getExtra() == null) {
                extra = new LiveStreamUrlExtra();
            } else {
                extra = this.streamUrl.getExtra();
            }
            streamUrlStruct.liveStreamUrlExtra = extra;
            LiveStreamUrl liveStreamUrl2 = this.streamUrl;
            streamUrlStruct.mCandidateResolutionList = liveStreamUrl2.candidateResolution;
            streamUrlStruct.mDefaultResolution = liveStreamUrl2.defaultResolution;
            streamUrlStruct.mFlvPullUrlMap = liveStreamUrl2.flvPullUrl;
            streamUrlStruct.provider = liveStreamUrl2.provider;
            streamUrlStruct.rtmp_pull_url = liveStreamUrl2.rtmp_pull_url;
            streamUrlStruct.rtmp_push_url = liveStreamUrl2.rtmp_push_url;
            streamUrlStruct.sid = liveStreamUrl2.id;
            streamUrlStruct.sdkParams = liveStreamUrl2.sdkParamsMap.get(liveStreamUrl2.defaultQualityName);
            streamUrlStruct.streamOrientation = this.streamUrl.streamOrientation;
            vSCameraInfo.streamUrl = streamUrlStruct;
        }
        return vSCameraInfo;
    }

    public NewVSCameraInfo(Parcel parcel) {
        this.cameraId = parcel.readLong();
        this.cameraIdStr = parcel.readString();
        this.title = parcel.readString();
        this.cover = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.verticalCover = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.streamUrl = (LiveStreamUrl) parcel.readParcelable(LiveStreamUrl.class.getClassLoader());
        this.startTim = parcel.readLong();
        this.endTime = parcel.readLong();
        this.style = parcel.readInt();
    }
}
