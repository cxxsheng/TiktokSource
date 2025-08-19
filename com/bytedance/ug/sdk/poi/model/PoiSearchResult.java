package com.bytedance.ug.sdk.poi.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ug.sdk.poi.model.PoiSearchResult;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class PoiSearchResult implements Parcelable {
    public static final Parcelable.Creator<PoiSearchResult> CREATOR = new Parcelable.Creator<PoiSearchResult>() { // from class: X.0vib
        @Override // android.os.Parcelable.Creator
        public final PoiSearchResult[] newArray(int i) {
            return new PoiSearchResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PoiSearchResult createFromParcel(Parcel parcel) {
            return new PoiSearchResult(parcel);
        }
    };
    public final List<PoiItem> a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public PoiSearchResult() {
    }

    public PoiSearchResult(Parcel parcel) {
        boolean z;
        if (this.a == null) {
            this.a = new ArrayList();
        }
        parcel.readList(this.a, PoiItem.class.getClassLoader());
        this.b = parcel.readLong();
        this.c = parcel.readLong();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.a);
        parcel.writeLong(this.b);
        parcel.writeLong(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
    }
}
