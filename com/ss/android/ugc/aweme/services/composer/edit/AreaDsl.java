package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AreaDsl extends AreaCompat {
    public static final Parcelable.Creator<AreaDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<AreaDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AreaDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new AreaDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AreaDsl[] newArray(int i) {
            return new AreaDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.AreaCompat, com.ss.ugc.aweme.creation.base.Area, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
