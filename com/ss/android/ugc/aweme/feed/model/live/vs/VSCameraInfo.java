package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import com.ss.android.ugc.aweme.feed.model.live.StreamUrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class VSCameraInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<VSCameraInfo> CREATOR = new C445510HSg(VSCameraInfo.class);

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
    public StreamUrlStruct streamUrl;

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

    public VSCameraInfo() {
    }

    public VSCameraInfo(Parcel parcel) {
        this.cameraId = parcel.readLong();
        this.cameraIdStr = parcel.readString();
        this.title = parcel.readString();
        this.cover = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.verticalCover = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.streamUrl = (StreamUrlStruct) parcel.readParcelable(StreamUrlStruct.class.getClassLoader());
        this.startTim = parcel.readLong();
        this.endTime = parcel.readLong();
        this.style = parcel.readInt();
    }
}
