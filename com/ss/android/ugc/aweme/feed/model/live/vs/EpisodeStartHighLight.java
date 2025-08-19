package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class EpisodeStartHighLight implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodeStartHighLight> CREATOR = new C445510HSg(EpisodeStartHighLight.class);

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("location")
    public long location;

    @SerializedName("standard")
    public boolean standard;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.standard ? (byte) 1 : (byte) 0);
        parcel.writeString(this.description);
        parcel.writeLong(this.location);
    }

    public EpisodeStartHighLight() {
    }

    public EpisodeStartHighLight(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.standard = z;
        this.description = parcel.readString();
        this.location = parcel.readLong();
    }
}
