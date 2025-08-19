package com.ss.android.ugc.aweme.services.composer.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.social.composer.slabs.UiConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class UiConfigDSL extends UiConfig implements Parcelable {
    public static final Parcelable.Creator<UiConfigDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<UiConfigDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UiConfigDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new UiConfigDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UiConfigDSL[] newArray(int i) {
            return new UiConfigDSL[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
