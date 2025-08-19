package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class ThemeColors implements Serializable, Parcelable {
    public static final Parcelable.Creator<ThemeColors> CREATOR = new C445510HSg(ThemeColors.class);

    @SerializedName("darks")
    public List<String> darks;

    @SerializedName("lights")
    public List<String> lights;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.darks);
        parcel.writeStringList(this.lights);
    }

    public ThemeColors() {
    }

    public List<String> getDarks() {
        return this.darks;
    }

    public List<String> getLights() {
        return this.lights;
    }

    public void setDarks(List<String> list) {
        this.darks = list;
    }

    public void setLights(List<String> list) {
        this.lights = list;
    }

    public ThemeColors(Parcel parcel) {
        this.darks = parcel.createStringArrayList();
        this.lights = parcel.createStringArrayList();
    }
}
