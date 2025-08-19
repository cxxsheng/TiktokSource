package com.ss.android.ugc.aweme.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class ViewPagerOnPageChange2LiveConfig implements Parcelable {
    public static final Parcelable.Creator<ViewPagerOnPageChange2LiveConfig> CREATOR = new C445510HSg(ViewPagerOnPageChange2LiveConfig.class);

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
        if (obj instanceof ViewPagerOnPageChange2LiveConfig) {
            return CheckNpe.checkEqual(((ViewPagerOnPageChange2LiveConfig) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewPagerOnPageChange2LiveConfig:%s", LIZIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
    }

    public final int LIZ() {
        return this.a;
    }

    public ViewPagerOnPageChange2LiveConfig() {
        this(1);
    }

    public ViewPagerOnPageChange2LiveConfig(int i) {
        this.a = i;
    }

    public ViewPagerOnPageChange2LiveConfig(Parcel parcel) {
        this(1);
        this.a = parcel.readInt();
    }
}
