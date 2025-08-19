package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FilterConfigDsl extends FilterConfigCompat {
    public static final Parcelable.Creator<FilterConfigDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FilterConfigDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FilterConfigDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FilterConfigDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FilterConfigDsl[] newArray(int i) {
            return new FilterConfigDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.FilterConfigCompat, com.ss.ugc.aweme.filter.FilterConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
