package com.ss.android.ugc.aweme.challenge;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.challenge.ChallengeWrapper;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ChallengeWrapper implements Parcelable, Serializable {
    public static final Parcelable.Creator<ChallengeWrapper> CREATOR = new Parcelable.Creator<ChallengeWrapper>() { // from class: X.0Thh
        @Override // android.os.Parcelable.Creator
        public final ChallengeWrapper[] newArray(int i) {
            return new ChallengeWrapper[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ChallengeWrapper createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ChallengeWrapper(IChallengeCenter.Type.valueOf(parcel.readString()), IChallengeCenter.Status.valueOf(parcel.readString()), (AVChallenge) parcel.readParcelable(ChallengeWrapper.class.getClassLoader()));
        }
    };

    @SerializedName("d")
    public final AVChallenge challenge;

    @SerializedName("c")
    public final IChallengeCenter.Status status;

    @SerializedName("b")
    public final IChallengeCenter.Type type;

    public final Object[] LIZ() {
        return new Object[]{this.type, this.status, this.challenge};
    }

    public final ChallengeWrapper copy(IChallengeCenter.Type type, IChallengeCenter.Status status, AVChallenge challenge) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        return new ChallengeWrapper(type, status, challenge);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChallengeWrapper) {
            return CheckNpe.checkEqual(((ChallengeWrapper) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ChallengeWrapper:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        dest.writeString(this.status.name());
        dest.writeParcelable(this.challenge, i);
    }

    public final AVChallenge getChallenge() {
        return this.challenge;
    }

    public final IChallengeCenter.Status getStatus() {
        return this.status;
    }

    public final IChallengeCenter.Type getType() {
        return this.type;
    }

    public ChallengeWrapper(IChallengeCenter.Type type, IChallengeCenter.Status status, AVChallenge challenge) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        this.type = type;
        this.status = status;
        this.challenge = challenge;
    }
}
