package com.bytedance.android.shopping.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.shopping.model.BoughtParam;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class BoughtParam implements Parcelable {
    public static final Parcelable.Creator<BoughtParam> CREATOR = new Parcelable.Creator<BoughtParam>() { // from class: X.0Fgp
        @Override // android.os.Parcelable.Creator
        public final BoughtParam[] newArray(int i) {
            return new BoughtParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BoughtParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BoughtParam(parcel.readString());
        }
    };
    public final String id;

    private Object[] getObjects() {
        return new Object[]{this.id};
    }

    public final BoughtParam copy(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new BoughtParam(id);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BoughtParam) {
            return CheckNpe.checkEqual(((BoughtParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BoughtParam:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
    }

    public final String getId() {
        return this.id;
    }

    public BoughtParam(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
    }
}
