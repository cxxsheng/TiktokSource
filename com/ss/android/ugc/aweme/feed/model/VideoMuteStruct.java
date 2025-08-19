package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes24.dex */
public class VideoMuteStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoMuteStruct> CREATOR = new C445510HSg(VideoMuteStruct.class);

    @SerializedName("is_mute")
    public boolean isMute;

    @SerializedName("mute_desc")
    public String muteDesc;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isMute ? (byte) 1 : (byte) 0);
        parcel.writeString(this.muteDesc);
    }

    public VideoMuteStruct() {
    }

    public String getMuteDesc() {
        return this.muteDesc;
    }

    public boolean isMute() {
        return this.isMute;
    }

    public void setMute(boolean z) {
        this.isMute = z;
    }

    public void setMuteDesc(String str) {
        this.muteDesc = str;
    }

    public VideoMuteStruct(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isMute = z;
        this.muteDesc = parcel.readString();
    }
}
