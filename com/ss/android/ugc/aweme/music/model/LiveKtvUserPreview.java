package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class LiveKtvUserPreview implements Serializable, Parcelable {
    public static final Parcelable.Creator<LiveKtvUserPreview> CREATOR = new C445510HSg(LiveKtvUserPreview.class);

    @SerializedName("avatar_large")
    public LiveImageModel avatarLarge;

    @SerializedName("avatar_medium")
    public LiveImageModel avatarMedium;

    @SerializedName("avatar_thumb")
    public LiveImageModel avatarThumb;

    @SerializedName("id")
    public long id;

    @SerializedName("name")
    public String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.name);
        parcel.writeParcelable(this.avatarThumb, i);
        parcel.writeParcelable(this.avatarMedium, i);
        parcel.writeParcelable(this.avatarLarge, i);
    }

    public LiveKtvUserPreview() {
    }

    public final LiveImageModel getAvatarLarge() {
        return this.avatarLarge;
    }

    public final LiveImageModel getAvatarMedium() {
        return this.avatarMedium;
    }

    public final LiveImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final void setAvatarLarge(LiveImageModel liveImageModel) {
        this.avatarLarge = liveImageModel;
    }

    public final void setAvatarMedium(LiveImageModel liveImageModel) {
        this.avatarMedium = liveImageModel;
    }

    public final void setAvatarThumb(LiveImageModel liveImageModel) {
        this.avatarThumb = liveImageModel;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public LiveKtvUserPreview(Parcel parcel) {
        this.id = parcel.readLong();
        this.name = parcel.readString();
        this.avatarThumb = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.avatarMedium = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.avatarLarge = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
    }
}
