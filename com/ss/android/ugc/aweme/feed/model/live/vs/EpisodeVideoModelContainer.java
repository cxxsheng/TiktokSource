package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class EpisodeVideoModelContainer implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodeVideoModelContainer> CREATOR = new C445510HSg(EpisodeVideoModelContainer.class);

    @SerializedName("json")
    public String json;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.json);
    }

    public EpisodeVideoModelContainer() {
    }

    public EpisodeVideoModelContainer(Parcel parcel) {
        this.json = parcel.readString();
    }
}
