package com.ss.android.ugc.aweme.utils;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class AbstractParcelableAdapter implements Parcelable {
    public static final Parcelable.Creator<AbstractParcelableAdapter> CREATOR = new C445510HSg(AbstractParcelableAdapter.class);
    public final int VALUE_NON_NULL;
    public final int VALUE_NULL;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.VALUE_NULL);
        parcel.writeInt(this.VALUE_NON_NULL);
    }

    public AbstractParcelableAdapter() {
        this.VALUE_NON_NULL = 1;
    }

    public AbstractParcelableAdapter(Parcel parcel) {
        this.VALUE_NON_NULL = 1;
        this.VALUE_NULL = parcel.readInt();
        this.VALUE_NON_NULL = parcel.readInt();
    }

    public final <T> T readValue(Parcel source, Function1<? super Parcel, ? extends T> readNonNullValue) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(readNonNullValue, "readNonNullValue");
        if (this.VALUE_NULL == source.readInt()) {
            return null;
        }
        return readNonNullValue.invoke(source);
    }

    public final /* synthetic */ <T> T[] readArrayValue(Parcel source, Function1<? super Parcel, ? extends T> readValue) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(readValue, "readValue");
        int i = source.readInt();
        if (i == 0) {
            return null;
        }
        Intrinsics.reifiedOperationMarker(0, "T?");
        T[] tArr = (T[]) new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            tArr[i2] = readValue.invoke(source);
        }
        return tArr;
    }

    public final <T> void writeArrayValue(Parcel dest, T[] tArr, Function2<? super Parcel, ? super T, Unit> writeValue) {
        int length;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Intrinsics.checkNotNullParameter(writeValue, "writeValue");
        if (tArr != null) {
            length = tArr.length;
        } else {
            length = 0;
        }
        dest.writeInt(length);
        if (length > 0) {
            Intrinsics.checkNotNull(tArr);
            for (T t2 : tArr) {
                writeValue.invoke(dest, t2);
            }
        }
    }

    public final <T> void writeValue(Parcel dest, T t2, Function1<? super T, Boolean> isNull, Function2<? super Parcel, ? super T, Unit> writeNonNullValue) {
        int i;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Intrinsics.checkNotNullParameter(isNull, "isNull");
        Intrinsics.checkNotNullParameter(writeNonNullValue, "writeNonNullValue");
        if (isNull.invoke(t2).booleanValue()) {
            i = this.VALUE_NULL;
        } else {
            i = this.VALUE_NON_NULL;
        }
        dest.writeInt(i);
        if (this.VALUE_NON_NULL == i) {
            Intrinsics.checkNotNull(t2);
            writeNonNullValue.invoke(dest, t2);
        }
    }
}
