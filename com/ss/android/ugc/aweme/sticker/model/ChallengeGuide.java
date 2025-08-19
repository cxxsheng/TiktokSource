package com.ss.android.ugc.aweme.sticker.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes9.dex */
public final class ChallengeGuide extends BaseResponse implements Serializable {
    public static final Parcelable.Creator<ChallengeGuide> CREATOR = new C445510HSg(ChallengeGuide.class);

    @SerializedName("challenge_id")
    public final String challengeId;

    @SerializedName("challenge_name")
    public final String challengeName;

    @SerializedName("guide_desc")
    public final String guideDesc;

    @SerializedName("open_url")
    public final String openUrl;

    @SerializedName("profile_image")
    public final String profileImage;

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.challengeId);
        parcel.writeString(this.challengeName);
        parcel.writeString(this.profileImage);
        parcel.writeString(this.guideDesc);
        parcel.writeString(this.openUrl);
    }

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final String getChallengeName() {
        return this.challengeName;
    }

    public final String getGuideDesc() {
        return this.guideDesc;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getProfileImage() {
        return this.profileImage;
    }

    public ChallengeGuide() {
        this.challengeId = "";
        this.challengeName = "";
        this.profileImage = "";
        this.guideDesc = "";
        this.openUrl = "";
    }

    public ChallengeGuide(Parcel parcel) {
        super(parcel);
        this.challengeId = "";
        this.challengeName = "";
        this.profileImage = "";
        this.guideDesc = "";
        this.openUrl = "";
        this.challengeId = parcel.readString();
        this.challengeName = parcel.readString();
        this.profileImage = parcel.readString();
        this.guideDesc = parcel.readString();
        this.openUrl = parcel.readString();
    }
}
