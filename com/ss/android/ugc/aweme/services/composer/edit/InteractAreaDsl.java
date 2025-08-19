package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InteractAreaDsl extends InteractAreaCompat {
    public static final Parcelable.Creator<InteractAreaDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<InteractAreaDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InteractAreaDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new InteractAreaDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InteractAreaDsl[] newArray(int i) {
            return new InteractAreaDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.InteractAreaCompat, com.ss.ugc.aweme.creation.base.InteractArea, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final AreaCompat areas(Function1<? super AreaDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        AreaDsl areaDsl = new AreaDsl();
        init.invoke(areaDsl);
        getAreas().add(areaDsl);
        return areaDsl;
    }
}
