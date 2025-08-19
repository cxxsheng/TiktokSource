package com.ss.android.ugc.aweme.im.sdk.relations.core.reduce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes12.dex */
public final class PassiveInfo implements Parcelable {
    public static final Parcelable.Creator<PassiveInfo> CREATOR = new C445510HSg(PassiveInfo.class);

    @SerializedName("users")
    public final List<PassiveNotShowInfo> a;

    @SerializedName("groups")
    public final List<PassiveNotShowInfo> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.a);
        parcel.writeTypedList(this.b);
    }

    public PassiveInfo() {
    }

    public PassiveInfo(Parcel parcel) {
        Parcelable.Creator<PassiveNotShowInfo> creator = PassiveNotShowInfo.CREATOR;
        this.a = parcel.createTypedArrayList(creator);
        this.b = parcel.createTypedArrayList(creator);
    }
}
