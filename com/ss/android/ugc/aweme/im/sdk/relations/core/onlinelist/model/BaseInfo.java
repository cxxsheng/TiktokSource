package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import X.InterfaceC1390080mAV;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes24.dex */
public class BaseInfo implements InterfaceC1390080mAV, Parcelable {
    public static final Parcelable.Creator<BaseInfo> CREATOR = new C445510HSg(BaseInfo.class);
    public String a;

    public boolean LIZ(Object obj) {
        return false;
    }

    public boolean LIZIZ(Object obj) {
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }

    public BaseInfo() {
    }

    public BaseInfo(Parcel parcel) {
        this.a = parcel.readString();
    }
}
