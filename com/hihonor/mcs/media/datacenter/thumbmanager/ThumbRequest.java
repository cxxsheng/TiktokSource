package com.hihonor.mcs.media.datacenter.thumbmanager;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes43.dex */
public class ThumbRequest implements Parcelable {
    public static final Parcelable.Creator<ThumbRequest> CREATOR = new Parcelable.Creator() { // from class: com.hihonor.mcs.media.datacenter.thumbmanager.ThumbRequest.1
        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new Object[0];
        }

        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new ThumbRequest(parcel);
        }
    };
    public String mDestDeviceId;
    public String mThumbRawKey;
    public int mThumbType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDestDeviceId() {
        return this.mDestDeviceId;
    }

    public String getThumbRawKey() {
        return this.mThumbRawKey;
    }

    public int getThumbType() {
        return this.mThumbType;
    }

    public ThumbRequest(Parcel parcel) {
        if (parcel == null) {
            return;
        }
        this.mDestDeviceId = parcel.readString();
        this.mThumbRawKey = parcel.readString();
        this.mThumbType = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            parcel.writeString(this.mDestDeviceId);
            parcel.writeString(this.mThumbRawKey);
            parcel.writeInt(this.mThumbType);
        }
    }

    public ThumbRequest(String str, String str2, int i) {
        this.mDestDeviceId = str;
        this.mThumbRawKey = str2;
        this.mThumbType = i;
    }
}
