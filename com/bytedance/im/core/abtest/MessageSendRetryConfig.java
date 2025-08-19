package com.bytedance.im.core.abtest;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes33.dex */
public class MessageSendRetryConfig implements Parcelable {
    public static final Parcelable.Creator<MessageSendRetryConfig> CREATOR = new C445510HSg(MessageSendRetryConfig.class);

    @SerializedName("interval_time")
    public long a;

    @SerializedName("recovery")
    public boolean b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
    }

    public MessageSendRetryConfig() {
        this.a = 2000L;
        this.b = true;
    }

    public MessageSendRetryConfig(Parcel parcel) {
        this.a = 2000L;
        this.b = true;
        this.a = parcel.readLong();
        this.b = parcel.readByte() != 0;
    }
}
