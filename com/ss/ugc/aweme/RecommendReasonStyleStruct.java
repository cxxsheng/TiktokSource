package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class RecommendReasonStyleStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<RecommendReasonStyleStruct> CREATOR = new C445510HSg(RecommendReasonStyleStruct.class);

    @SerializedName("font")
    public final FontStyleStruct font;

    @SerializedName("position")
    public final RecommendReasonStylePositionStruct position;

    @SerializedName("profile_link")
    public final ProfileLinkSytleStruct profileLink;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.position, i);
        parcel.writeParcelable(this.font, i);
        parcel.writeParcelable(this.profileLink, i);
    }

    public RecommendReasonStyleStruct() {
    }

    public final FontStyleStruct getFont() {
        return this.font;
    }

    public final RecommendReasonStylePositionStruct getPosition() {
        return this.position;
    }

    public final ProfileLinkSytleStruct getProfileLink() {
        return this.profileLink;
    }

    public RecommendReasonStyleStruct(Parcel parcel) {
        this.position = (RecommendReasonStylePositionStruct) parcel.readParcelable(RecommendReasonStylePositionStruct.class.getClassLoader());
        this.font = (FontStyleStruct) parcel.readParcelable(FontStyleStruct.class.getClassLoader());
        this.profileLink = (ProfileLinkSytleStruct) parcel.readParcelable(ProfileLinkSytleStruct.class.getClassLoader());
    }
}
