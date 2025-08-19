package com.ss.android.ugc.cut_ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.cut_ui.CutSourceType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public enum CutSourceType implements Parcelable {
    URL("url"),
    PATH("zip"),
    JSON("json"),
    WORKSPACE("workspace"),
    NEW("new");

    public static final Parcelable.Creator<CutSourceType> CREATOR = new Parcelable.Creator<CutSourceType>() { // from class: X.0eyt
        @Override // android.os.Parcelable.Creator
        public final CutSourceType[] newArray(int i) {
            return new CutSourceType[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CutSourceType createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return CutSourceType.valueOf(parcel.readString());
        }
    };
    public final String desc;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(name());
    }

    public final String getDesc() {
        return this.desc;
    }

    CutSourceType(String str) {
        this.desc = str;
    }
}
