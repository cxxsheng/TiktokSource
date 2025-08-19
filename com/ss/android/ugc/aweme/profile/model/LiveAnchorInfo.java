package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class LiveAnchorInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LiveAnchorInfo> CREATOR = new C445510HSg(LiveAnchorInfo.class);

    @SerializedName("scheduled_master_switch")
    public boolean globalSwitch;

    @SerializedName("scheduled_profile_switch")
    public boolean profileSwitch;

    @SerializedName("scheduled_time_text")
    public String scheduledTimeText;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.globalSwitch ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.profileSwitch ? (byte) 1 : (byte) 0);
        parcel.writeString(this.scheduledTimeText);
    }

    public LiveAnchorInfo() {
    }

    public String getScheduledTimeText() {
        return this.scheduledTimeText;
    }

    public boolean isGlobalSwitch() {
        return this.globalSwitch;
    }

    public boolean isProfileSwitch() {
        return this.profileSwitch;
    }

    public void setGlobalSwitch(boolean z) {
        this.globalSwitch = z;
    }

    public void setProfileSwitch(boolean z) {
        this.profileSwitch = z;
    }

    public void setScheduledTimeText(String str) {
        this.scheduledTimeText = str;
    }

    public LiveAnchorInfo(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.globalSwitch = z;
        this.profileSwitch = parcel.readByte() != 0;
        this.scheduledTimeText = parcel.readString();
    }
}
