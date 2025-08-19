package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class ProfileMobBean implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileMobBean> CREATOR = new C445510HSg(ProfileMobBean.class);

    @SerializedName("event_key")
    public String eventKey;

    @SerializedName("mob_params")
    public String mobParams;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.eventKey);
        parcel.writeString(this.mobParams);
    }

    public ProfileMobBean() {
    }

    public final String getEventKey() {
        return this.eventKey;
    }

    public final String getMobParams() {
        return this.mobParams;
    }

    public final void setEventKey(String str) {
        this.eventKey = str;
    }

    public final void setMobParams(String str) {
        this.mobParams = str;
    }

    public ProfileMobBean(Parcel parcel) {
        this.eventKey = parcel.readString();
        this.mobParams = parcel.readString();
    }
}
