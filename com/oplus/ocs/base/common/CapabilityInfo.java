package com.oplus.ocs.base.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.oplus.ocs.base.utils.c;
import java.util.List;

/* loaded from: classes46.dex */
public class CapabilityInfo implements Parcelable {
    public static final Parcelable.Creator<CapabilityInfo> CREATOR = new Parcelable.Creator<CapabilityInfo>() { // from class: com.oplus.ocs.base.common.CapabilityInfo.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CapabilityInfo[] newArray(int i) {
            return new CapabilityInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CapabilityInfo createFromParcel(Parcel parcel) {
            return new CapabilityInfo(parcel);
        }
    };
    public List<Feature> a;
    public int b;
    public AuthResult c;
    public IBinder d;
    public String mClassName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AuthResult getAuthResult() {
        return this.c;
    }

    public IBinder getBinder() {
        return this.d;
    }

    public String getClassName() {
        return this.mClassName;
    }

    public List<Feature> getFeatures() {
        return this.a;
    }

    public int getVersion() {
        return this.b;
    }

    public void setBinder(IBinder iBinder) {
        this.d = iBinder;
    }

    public void setClassName(String str) {
        this.mClassName = str;
    }

    public CapabilityInfo(Parcel parcel) {
        String name;
        this.a = parcel.readArrayList(Feature.class.getClassLoader());
        this.b = parcel.readInt();
        ClassLoader classLoader = AuthResult.class.getClassLoader();
        if (TextUtils.isEmpty(this.mClassName)) {
            name = AuthResult.class.getName();
        } else {
            name = this.mClassName;
        }
        this.c = (AuthResult) c.a(parcel, classLoader, name);
        this.d = parcel.readStrongBinder();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String name;
        parcel.writeList(this.a);
        parcel.writeInt(this.b);
        AuthResult authResult = this.c;
        if (TextUtils.isEmpty(this.mClassName)) {
            name = AuthResult.class.getName();
        } else {
            name = this.mClassName;
        }
        c.a(parcel, authResult, name);
        parcel.writeStrongBinder(this.d);
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult) {
        this(list, i, authResult, null);
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult, IBinder iBinder) {
        this.a = list;
        this.b = i;
        this.c = authResult;
        this.d = iBinder;
    }
}
