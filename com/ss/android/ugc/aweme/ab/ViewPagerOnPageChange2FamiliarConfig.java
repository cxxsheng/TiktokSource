package com.ss.android.ugc.aweme.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class ViewPagerOnPageChange2FamiliarConfig implements Parcelable {
    public static final Parcelable.Creator<ViewPagerOnPageChange2FamiliarConfig> CREATOR = new C445510HSg(ViewPagerOnPageChange2FamiliarConfig.class);

    @SerializedName("enable")
    public final int a;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.a)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ViewPagerOnPageChange2FamiliarConfig) {
            return CheckNpe.checkEqual(((ViewPagerOnPageChange2FamiliarConfig) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewPagerOnPageChange2FamiliarConfig:%s", LIZIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
    }

    public final int LIZ() {
        return this.a;
    }

    public ViewPagerOnPageChange2FamiliarConfig() {
        this(1);
    }

    public ViewPagerOnPageChange2FamiliarConfig(int i) {
        this.a = i;
    }

    public ViewPagerOnPageChange2FamiliarConfig(Parcel parcel) {
        this(1);
        this.a = parcel.readInt();
    }
}
