package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.publish.Challenge;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ChallengeCompat extends Challenge {
    public static final Parcelable.Creator<ChallengeCompat> CREATOR = new Creator();

    @SerializedName("challenge_model")
    public com.ss.android.ugc.aweme.discover.model.Challenge challengeModel;

    public static final class Creator implements Parcelable.Creator<ChallengeCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ChallengeCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ChallengeCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ChallengeCompat[] newArray(int i) {
            return new ChallengeCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.publish.Challenge, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final com.ss.android.ugc.aweme.discover.model.Challenge getChallengeModel() {
        return this.challengeModel;
    }

    public ChallengeCompat() {
        super(null, new ArrayList());
    }

    public final void setChallengeModel(com.ss.android.ugc.aweme.discover.model.Challenge challenge) {
        this.challengeModel = challenge;
    }
}
