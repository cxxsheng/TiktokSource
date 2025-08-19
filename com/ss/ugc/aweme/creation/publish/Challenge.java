package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.publish.Challenge;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Challenge implements Parcelable, Serializable {
    public static final Parcelable.Creator<Challenge> CREATOR = new Parcelable.Creator<Challenge>() { // from class: X.0L68
        @Override // android.os.Parcelable.Creator
        public final Challenge[] newArray(int i) {
            return new Challenge[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Challenge createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Challenge(parcel.readString(), parcel.createStringArrayList());
        }
    };

    @SerializedName("challenge_id")
    public String challengeId;

    @SerializedName("challenge_id_list")
    public List<String> challengeIdList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.challengeId);
        dest.writeStringList(this.challengeIdList);
    }

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final List<String> getChallengeIdList() {
        return this.challengeIdList;
    }

    public Challenge() {
        this(null, new ArrayList());
    }

    public final void setChallengeId(String str) {
        this.challengeId = str;
    }

    public final void setChallengeIdList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.challengeIdList = list;
    }

    public Challenge(String str, List<String> challengeIdList) {
        Intrinsics.checkNotNullParameter(challengeIdList, "challengeIdList");
        this.challengeId = str;
        this.challengeIdList = challengeIdList;
    }
}
