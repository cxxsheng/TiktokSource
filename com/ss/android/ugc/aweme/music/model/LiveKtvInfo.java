package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class LiveKtvInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LiveKtvInfo> CREATOR = new C445510HSg(LiveKtvInfo.class);

    @SerializedName("bgImg")
    public LiveImageModel bgImg;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("singer")
    public LiveKtvUserPreview singer;

    @SerializedName("song")
    public LiveKtvSongInfo song;

    @SerializedName("total_user")
    public int totalUser;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.roomId);
        parcel.writeInt(this.totalUser);
        parcel.writeInt(this.scene);
        parcel.writeParcelable(this.bgImg, i);
        parcel.writeParcelable(this.song, i);
        parcel.writeParcelable(this.singer, i);
        parcel.writeString(this.extra);
    }

    public LiveKtvInfo() {
    }

    public final LiveImageModel getBgImg() {
        return this.bgImg;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final int getScene() {
        return this.scene;
    }

    public final LiveKtvUserPreview getSinger() {
        return this.singer;
    }

    public final LiveKtvSongInfo getSong() {
        return this.song;
    }

    public final int getTotalUser() {
        return this.totalUser;
    }

    public final void setBgImg(LiveImageModel liveImageModel) {
        this.bgImg = liveImageModel;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final void setSinger(LiveKtvUserPreview liveKtvUserPreview) {
        this.singer = liveKtvUserPreview;
    }

    public final void setSong(LiveKtvSongInfo liveKtvSongInfo) {
        this.song = liveKtvSongInfo;
    }

    public final void setTotalUser(int i) {
        this.totalUser = i;
    }

    public LiveKtvInfo(Parcel parcel) {
        this.roomId = parcel.readLong();
        this.totalUser = parcel.readInt();
        this.scene = parcel.readInt();
        this.bgImg = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.song = (LiveKtvSongInfo) parcel.readParcelable(LiveKtvSongInfo.class.getClassLoader());
        this.singer = (LiveKtvUserPreview) parcel.readParcelable(LiveKtvUserPreview.class.getClassLoader());
        this.extra = parcel.readString();
    }
}
