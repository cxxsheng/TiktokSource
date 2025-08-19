package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.creation.base.Area;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AreaCompat extends Area {
    public static final Parcelable.Creator<AreaCompat> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<AreaCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AreaCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new AreaCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AreaCompat[] newArray(int i) {
            return new AreaCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.base.Area, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public AreaCompat() {
        super(null, null, null, null, null, null, null, null, null, null, null);
    }
}
