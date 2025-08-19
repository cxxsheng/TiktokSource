package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.InterestGroupModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class InterestGroupModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<InterestGroupModel> CREATOR = new Parcelable.Creator<InterestGroupModel>() { // from class: X.1Acp
        @Override // android.os.Parcelable.Creator
        public final InterestGroupModel[] newArray(int i) {
            return new InterestGroupModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InterestGroupModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InterestGroupModel(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("interest_group_id")
    public String interestGroupId;

    @SerializedName("interest_group_name")
    public String interestGroupName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.interestGroupId);
        dest.writeString(this.interestGroupName);
    }

    public final String getInterestGroupId() {
        return this.interestGroupId;
    }

    public final String getInterestGroupName() {
        return this.interestGroupName;
    }

    public InterestGroupModel() {
        this(null, null);
    }

    public final void setInterestGroupId(String str) {
        this.interestGroupId = str;
    }

    public final void setInterestGroupName(String str) {
        this.interestGroupName = str;
    }

    public InterestGroupModel(String str, String str2) {
        this.interestGroupId = str;
        this.interestGroupName = str2;
    }
}
