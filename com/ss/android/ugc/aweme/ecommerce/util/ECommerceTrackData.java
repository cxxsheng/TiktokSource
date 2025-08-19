package com.ss.android.ugc.aweme.ecommerce.util;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ECommerceTrackData implements Parcelable {
    public static final Parcelable.Creator<ECommerceTrackData> CREATOR = new Parcelable.Creator<ECommerceTrackData>() { // from class: X.0RZR
        @Override // android.os.Parcelable.Creator
        public final ECommerceTrackData[] newArray(int i) {
            return new ECommerceTrackData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ECommerceTrackData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ECommerceTrackData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public ECommerceTrackData() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c, this.d, this.e, this.f};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECommerceTrackData) {
            return CheckNpe.checkEqual(((ECommerceTrackData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECommerceTrackData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
    }

    public /* synthetic */ ECommerceTrackData(int i) {
        this("", "", "", "", "", "");
    }

    public ECommerceTrackData(String tabName, String eventOriginFeature, String previousPage, String enterFrom, String pageName, String orderId) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(eventOriginFeature, "eventOriginFeature");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        this.a = tabName;
        this.b = eventOriginFeature;
        this.c = previousPage;
        this.d = enterFrom;
        this.e = pageName;
        this.f = orderId;
    }
}
