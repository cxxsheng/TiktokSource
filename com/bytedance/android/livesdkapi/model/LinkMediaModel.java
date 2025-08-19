package com.bytedance.android.livesdkapi.model;

import X.C1780530wKG;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdkapi.model.LinkMediaModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LinkMediaModel implements Parcelable {
    public static final C1780530wKG CREATOR = new Parcelable.Creator<LinkMediaModel>() { // from class: X.0wKG
        @Override // android.os.Parcelable.Creator
        public final LinkMediaModel[] newArray(int i) {
            return new LinkMediaModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LinkMediaModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            LinkMediaModel linkMediaModel = new LinkMediaModel();
            linkMediaModel.a = parcel.readString();
            linkMediaModel.b = parcel.readString();
            linkMediaModel.c = parcel.readString();
            linkMediaModel.d = parcel.readLong();
            linkMediaModel.e = parcel.readString();
            return linkMediaModel;
        }
    };
    public String a;
    public String b;
    public String c;
    public long d;
    public String e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeLong(this.d);
        dest.writeString(this.e);
    }
}
