package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.FragmentChallengeData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class FragmentChallengeData implements Parcelable, Serializable {
    public static final Parcelable.Creator<FragmentChallengeData> CREATOR = new Parcelable.Creator<FragmentChallengeData>() { // from class: X.0TRB
        @Override // android.os.Parcelable.Creator
        public final FragmentChallengeData[] newArray(int i) {
            return new FragmentChallengeData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FragmentChallengeData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FragmentChallengeData(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("challenge_id")
    public String challengeId;

    @SerializedName("challenge_name")
    public String challengeName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.challengeId);
        dest.writeString(this.challengeName);
    }

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final String getChallengeName() {
        return this.challengeName;
    }

    public FragmentChallengeData() {
        this(null, null);
    }

    public final void setChallengeId(String str) {
        this.challengeId = str;
    }

    public final void setChallengeName(String str) {
        this.challengeName = str;
    }

    public FragmentChallengeData(String str, String str2) {
        this.challengeId = str;
        this.challengeName = str2;
    }
}
