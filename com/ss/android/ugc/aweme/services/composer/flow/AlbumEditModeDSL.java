package com.ss.android.ugc.aweme.services.composer.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AlbumEditModeDSL extends AlbumEditMode implements Slab {
    public static final Parcelable.Creator<AlbumEditModeDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<AlbumEditModeDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumEditModeDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new AlbumEditModeDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumEditModeDSL[] newArray(int i) {
            return new AlbumEditModeDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.AlbumEditMode, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.AlbumEditMode, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public AlbumEditModeDSL() {
        super(null, null, null, null, null, null, null);
    }
}
