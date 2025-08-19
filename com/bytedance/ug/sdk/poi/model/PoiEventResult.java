package com.bytedance.ug.sdk.poi.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ug.sdk.poi.model.PoiEventResult;

/* loaded from: classes26.dex */
public class PoiEventResult implements Parcelable {
    public static final Parcelable.Creator<PoiEventResult> CREATOR = new Parcelable.Creator<PoiEventResult>() { // from class: X.0q8e
        @Override // android.os.Parcelable.Creator
        public final PoiEventResult[] newArray(int i) {
            return new PoiEventResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PoiEventResult createFromParcel(Parcel parcel) {
            return new PoiEventResult(parcel);
        }
    };
    public String a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public PoiEventResult() {
    }

    public PoiEventResult(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }
}
