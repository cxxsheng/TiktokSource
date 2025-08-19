package com.ss.android.ugc.aweme.shortvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.filter.StrArray;
import com.ss.android.ugc.aweme.shortvideo.RecordContext;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordContext implements Parcelable {
    public static final Parcelable.Creator<RecordContext> CREATOR = new Parcelable.Creator<RecordContext>() { // from class: X.0Qbr
        @Override // android.os.Parcelable.Creator
        public final RecordContext[] newArray(int i) {
            return new RecordContext[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecordContext createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RecordContext((StrArray) parcel.readParcelable(RecordContext.class.getClassLoader()), (StrArray) parcel.readParcelable(RecordContext.class.getClassLoader()), (StrArray) parcel.readParcelable(RecordContext.class.getClassLoader()), (StrArray) parcel.readParcelable(RecordContext.class.getClassLoader()), (StrArray) parcel.readParcelable(RecordContext.class.getClassLoader()), (StrArray) parcel.readParcelable(RecordContext.class.getClassLoader()), (StrArray) parcel.readParcelable(RecordContext.class.getClassLoader()), (StrArray) parcel.readParcelable(RecordContext.class.getClassLoader()));
        }
    };
    public final StrArray a;
    public final StrArray b;
    public final StrArray c;
    public final StrArray d;
    public final StrArray e;
    public final StrArray f;
    public final StrArray g;
    public final StrArray h;

    /* JADX WARN: Illegal instructions before constructor call */
    public RecordContext() {
        StrArray strArray = null;
        this(strArray, strArray, strArray, strArray, strArray, strArray, 255);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecordContext(StrArray filterLabels, StrArray filterIds, StrArray filterValues, StrArray filterEnterMethod, StrArray smoothSkinLabels, StrArray reshapeLabels) {
        this(filterLabels, filterIds, filterValues, filterEnterMethod, smoothSkinLabels, reshapeLabels, 192);
        Intrinsics.checkNotNullParameter(filterLabels, "filterLabels");
        Intrinsics.checkNotNullParameter(filterIds, "filterIds");
        Intrinsics.checkNotNullParameter(filterValues, "filterValues");
        Intrinsics.checkNotNullParameter(filterEnterMethod, "filterEnterMethod");
        Intrinsics.checkNotNullParameter(smoothSkinLabels, "smoothSkinLabels");
        Intrinsics.checkNotNullParameter(reshapeLabels, "reshapeLabels");
    }

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecordContext) {
            return CheckNpe.checkEqual(((RecordContext) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordContext:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.a, i);
        dest.writeParcelable(this.b, i);
        dest.writeParcelable(this.c, i);
        dest.writeParcelable(this.d, i);
        dest.writeParcelable(this.e, i);
        dest.writeParcelable(this.f, i);
        dest.writeParcelable(this.g, i);
        dest.writeParcelable(this.h, i);
    }

    public /* synthetic */ RecordContext(StrArray strArray, StrArray strArray2, StrArray strArray3, StrArray strArray4, StrArray strArray5, StrArray strArray6, int i) {
        StrArray strArray7;
        StrArray strArray8 = strArray6;
        StrArray strArray9 = strArray5;
        StrArray strArray10 = strArray4;
        StrArray strArray11 = strArray3;
        StrArray strArray12 = strArray2;
        StrArray strArray13 = (i & 1) != 0 ? new StrArray() : strArray;
        strArray12 = (i & 2) != 0 ? new StrArray() : strArray12;
        strArray11 = (i & 4) != 0 ? new StrArray() : strArray11;
        strArray10 = (i & 8) != 0 ? new StrArray() : strArray10;
        strArray9 = (i & 16) != 0 ? new StrArray() : strArray9;
        strArray8 = (i & 32) != 0 ? new StrArray() : strArray8;
        if ((i & 64) != 0) {
            strArray7 = new StrArray();
        } else {
            strArray7 = null;
        }
        this(strArray13, strArray12, strArray11, strArray10, strArray9, strArray8, strArray7, (i & 128) != 0 ? new StrArray() : null);
    }

    public RecordContext(StrArray filterLabels, StrArray filterIds, StrArray filterValues, StrArray filterEnterMethod, StrArray smoothSkinLabels, StrArray reshapeLabels, StrArray eyesLables, StrArray tanningLabels) {
        Intrinsics.checkNotNullParameter(filterLabels, "filterLabels");
        Intrinsics.checkNotNullParameter(filterIds, "filterIds");
        Intrinsics.checkNotNullParameter(filterValues, "filterValues");
        Intrinsics.checkNotNullParameter(filterEnterMethod, "filterEnterMethod");
        Intrinsics.checkNotNullParameter(smoothSkinLabels, "smoothSkinLabels");
        Intrinsics.checkNotNullParameter(reshapeLabels, "reshapeLabels");
        Intrinsics.checkNotNullParameter(eyesLables, "eyesLables");
        Intrinsics.checkNotNullParameter(tanningLabels, "tanningLabels");
        this.a = filterLabels;
        this.b = filterIds;
        this.c = filterValues;
        this.d = filterEnterMethod;
        this.e = smoothSkinLabels;
        this.f = reshapeLabels;
        this.g = eyesLables;
        this.h = tanningLabels;
    }
}
