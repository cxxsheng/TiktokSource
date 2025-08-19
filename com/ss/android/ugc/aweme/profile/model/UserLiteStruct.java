package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes33.dex */
public final class UserLiteStruct extends User {
    public static final Parcelable.Creator<UserLiteStruct> CREATOR = new C445510HSg(UserLiteStruct.class);

    @SerializedName("relation_desc_text")
    public String relationDescText;

    public UserLiteStruct(Parcel parcel) {
        super(parcel);
        this.relationDescText = parcel.readString();
    }

    @Override // com.ss.android.ugc.aweme.profile.model.User, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.profile.model.User, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.relationDescText);
    }

    public UserLiteStruct() {
    }

    public final String getRelationDescText() {
        return this.relationDescText;
    }

    public final void setRelationDescText(String str) {
        this.relationDescText = str;
    }
}
