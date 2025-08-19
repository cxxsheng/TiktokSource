package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ChallengeDsl extends ChallengeCompat implements Slab {
    public static final Parcelable.Creator<ChallengeDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<ChallengeDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ChallengeDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ChallengeDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ChallengeDsl[] newArray(int i) {
            return new ChallengeDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.common.ChallengeCompat, com.ss.ugc.aweme.creation.publish.Challenge, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
