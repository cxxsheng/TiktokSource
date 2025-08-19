package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PhotoMvDsl extends PhotoMvCompat {
    public static final Parcelable.Creator<PhotoMvDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PhotoMvDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PhotoMvDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PhotoMvDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PhotoMvDsl[] newArray(int i) {
            return new PhotoMvDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.PhotoMvCompat, com.ss.ugc.aweme.mv.PhotoMv, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
