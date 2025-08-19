package com.ss.android.ugc.aweme.im.sdk.relations.core.reduce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes12.dex */
public final class ReduceRecommendInfo implements Parcelable {
    public static final Parcelable.Creator<ReduceRecommendInfo> CREATOR = new C445510HSg(ReduceRecommendInfo.class);

    @SerializedName("use_result")
    public final boolean a;

    @SerializedName("users")
    public final List<String> b;

    @SerializedName("groups")
    public final List<String> c;

    @SerializedName("passive_info")
    public final PassiveInfo d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.b);
        parcel.writeStringList(this.c);
        parcel.writeParcelable(this.d, i);
    }

    public ReduceRecommendInfo() {
    }

    public final boolean LIZ() {
        return this.a;
    }

    public final List<String> LIZIZ() {
        return this.b;
    }

    public ReduceRecommendInfo(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.createStringArrayList();
        this.c = parcel.createStringArrayList();
        this.d = (PassiveInfo) parcel.readParcelable(PassiveInfo.class.getClassLoader());
    }
}
