package com.ss.android.ugc.aweme.shortvideo;

import X.C1FEY;
import X.C693570R2i;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.vesdk.VERecordData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RetakeVideoContext implements Parcelable {
    public static final C693570R2i CREATOR = new Parcelable.Creator<RetakeVideoContext>() { // from class: X.0R2i
        @Override // android.os.Parcelable.Creator
        public final RetakeVideoContext[] newArray(int i) {
            return new RetakeVideoContext[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RetakeVideoContext createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RetakeVideoContext(parcel);
        }
    };
    public long a;
    public long b;
    public int c;
    public VERecordData d;
    public MultiEditVideoStatusRecordData e;
    public String f;
    public boolean g;
    public boolean h;
    public final String i;
    public String j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public RetakeVideoContext() {
        String sTmpDir = C1FEY.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(sTmpDir, "sTmpDir");
        this.f = sTmpDir;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RetakeVideoContext(Parcel parcel) {
        boolean z;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.a = parcel.readLong();
        this.b = parcel.readLong();
        this.c = parcel.readInt();
        this.d = (VERecordData) parcel.readParcelable(VERecordData.class.getClassLoader());
        String sTmpDir = parcel.readString();
        if (sTmpDir == null) {
            sTmpDir = C1FEY.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(sTmpDir, "sTmpDir");
        }
        this.f = sTmpDir;
        this.e = (MultiEditVideoStatusRecordData) parcel.readParcelable(MultiEditVideoStatusRecordData.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        this.h = parcel.readByte() != 0;
        this.i = parcel.readString();
        this.j = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
        parcel.writeInt(this.c);
        parcel.writeParcelable(this.d, i);
        parcel.writeString(this.f);
        parcel.writeParcelable(this.e, i);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
    }
}
