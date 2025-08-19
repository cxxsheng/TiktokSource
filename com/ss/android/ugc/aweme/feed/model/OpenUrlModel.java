package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class OpenUrlModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<OpenUrlModel> CREATOR = new C445510HSg(OpenUrlModel.class);

    @SerializedName("id")
    public Long id;

    @SerializedName("url")
    public String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.url);
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
    }

    public final Long getId() {
        return this.id;
    }

    public final String getUrl() {
        return this.url;
    }

    public OpenUrlModel() {
        this.id = 0L;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public OpenUrlModel(Parcel parcel) {
        Long lValueOf;
        this.id = 0L;
        this.url = parcel.readString();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.id = lValueOf;
    }
}
