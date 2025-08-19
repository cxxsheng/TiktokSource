package com.ss.android.ugc.aweme.im.service.model;

import X.C1760680voF;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.im.service.model.SimpleRelationParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SimpleRelationParams implements Parcelable {
    public static final C1760680voF CREATOR = new Parcelable.Creator<SimpleRelationParams>() { // from class: X.0voF
        @Override // android.os.Parcelable.Creator
        public final SimpleRelationParams[] newArray(int i) {
            return new SimpleRelationParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SimpleRelationParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SimpleRelationParams(parcel);
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public SimpleRelationParams() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleRelationParams(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        this.a = string == null ? "" : string;
        String string2 = parcel.readString();
        this.b = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.c = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this.d = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        this.e = string5 != null ? string5 : "";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
    }
}
