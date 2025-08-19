package com.ss.android.ugc.aweme.live.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.live.model.LiveVerifyChecklist;

/* loaded from: classes25.dex */
public class LiveVerifyChecklist implements Parcelable {
    public static final Parcelable.Creator<LiveVerifyChecklist> CREATOR = new Parcelable.Creator<LiveVerifyChecklist>() { // from class: X.0oGX
        @Override // android.os.Parcelable.Creator
        public final LiveVerifyChecklist[] newArray(int i) {
            return new LiveVerifyChecklist[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiveVerifyChecklist createFromParcel(Parcel parcel) {
            return new LiveVerifyChecklist(parcel);
        }
    };
    public boolean is_phone_binded;
    public boolean live_agreement;
    public boolean live_answer = true;
    public int realname_verify;
    public String ticket;
    public int verify_risklevel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LiveVerifyChecklist() {
    }

    public LiveVerifyChecklist(Parcel parcel) {
        boolean z;
        this.realname_verify = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.is_phone_binded = z;
        this.live_agreement = parcel.readByte() != 0;
        this.verify_risklevel = parcel.readInt();
        this.ticket = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.realname_verify);
        parcel.writeByte(this.is_phone_binded ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.live_agreement ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.verify_risklevel);
        parcel.writeString(this.ticket);
    }
}
