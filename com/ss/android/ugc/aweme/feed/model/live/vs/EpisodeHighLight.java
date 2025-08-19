package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class EpisodeHighLight implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodeHighLight> CREATOR = new C445510HSg(EpisodeHighLight.class);

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("image")
    public UrlModel image;

    @SerializedName("location")
    public long location;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.location);
        parcel.writeString(this.description);
        parcel.writeParcelable(this.image, i);
    }

    public EpisodeHighLight() {
    }

    public EpisodeHighLight(Parcel parcel) {
        this.location = parcel.readLong();
        this.description = parcel.readString();
        this.image = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
