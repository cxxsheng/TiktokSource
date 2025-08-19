package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes26.dex */
public final class DislikeFreqControl implements Serializable, Parcelable {
    public static final Parcelable.Creator<DislikeFreqControl> CREATOR = new C445510HSg(DislikeFreqControl.class);

    @SerializedName("adv_name")
    public String advName;

    @SerializedName("customer_freq")
    public int customerFreq;

    @SerializedName("duration")
    public int duration;

    @SerializedName("time_freq")
    public int timeFreq;

    @SerializedName("user_freq")
    public int userFreq;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.duration);
        parcel.writeInt(this.timeFreq);
        parcel.writeInt(this.userFreq);
        parcel.writeInt(this.customerFreq);
        parcel.writeString(this.advName);
    }

    public DislikeFreqControl() {
    }

    public final String getAdvName() {
        return this.advName;
    }

    public final int getCustomerFreq() {
        return this.customerFreq;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getTimeFreq() {
        return this.timeFreq;
    }

    public final int getUserFreq() {
        return this.userFreq;
    }

    public final void setAdvName(String str) {
        this.advName = str;
    }

    public final void setCustomerFreq(int i) {
        this.customerFreq = i;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setTimeFreq(int i) {
        this.timeFreq = i;
    }

    public final void setUserFreq(int i) {
        this.userFreq = i;
    }

    public DislikeFreqControl(Parcel parcel) {
        this.duration = parcel.readInt();
        this.timeFreq = parcel.readInt();
        this.userFreq = parcel.readInt();
        this.customerFreq = parcel.readInt();
        this.advName = parcel.readString();
    }
}
