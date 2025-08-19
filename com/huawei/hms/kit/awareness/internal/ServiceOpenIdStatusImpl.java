package com.huawei.hms.kit.awareness.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.kit.awareness.status.ServiceOpenIdStatus;

/* loaded from: classes46.dex */
public class ServiceOpenIdStatusImpl implements Parcelable, ServiceOpenIdStatus {
    public static final Parcelable.Creator<ServiceOpenIdStatusImpl> CREATOR = new Parcelable.Creator<ServiceOpenIdStatusImpl>() { // from class: com.huawei.hms.kit.awareness.internal.ServiceOpenIdStatusImpl.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServiceOpenIdStatusImpl createFromParcel(Parcel parcel) {
            return new ServiceOpenIdStatusImpl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServiceOpenIdStatusImpl[] newArray(int i) {
            return new ServiceOpenIdStatusImpl[i];
        }
    };
    public final String reason;
    public final int result;
    public final String sid;

    public ServiceOpenIdStatusImpl(int i, String str, String str2) {
        this.result = i;
        this.reason = str;
        this.sid = str2;
    }

    public ServiceOpenIdStatusImpl(Parcel parcel) {
        this.result = parcel.readInt();
        this.reason = parcel.readString();
        this.sid = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.status.ServiceOpenIdStatus
    public String getReason() {
        return this.reason;
    }

    @Override // com.huawei.hms.kit.awareness.status.ServiceOpenIdStatus
    public int getResult() {
        return this.result;
    }

    @Override // com.huawei.hms.kit.awareness.status.ServiceOpenIdStatus
    public String getSid() {
        return this.sid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.result);
        parcel.writeString(this.reason);
        parcel.writeString(this.sid);
    }
}
