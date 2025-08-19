package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class ChallengeGuider implements Serializable, Parcelable {
    public static final Parcelable.Creator<ChallengeGuider> CREATOR = new C445510HSg(ChallengeGuider.class);

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("challenge_schema")
    public String challengeSchema;

    @SerializedName("challenge_title")
    public String challengeTitle;

    @SerializedName("challenge_type")
    public String challengeType;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.challengeTitle);
        parcel.writeString(this.challengeType);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.challengeSchema);
        parcel.writeParcelable(this.iconUrl, i);
    }

    public ChallengeGuider() {
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public String getChallengeSchema() {
        return this.challengeSchema;
    }

    public String getChallengeTitle() {
        return this.challengeTitle;
    }

    public String getChallengeType() {
        return this.challengeType;
    }

    public UrlModel getIconUrls() {
        return this.iconUrl;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public void setChallengeSchema(String str) {
        this.challengeSchema = str;
    }

    public void setChallengeTitle(String str) {
        this.challengeTitle = str;
    }

    public void setChallengeType(String str) {
        this.challengeType = str;
    }

    public void setIconUrls(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public ChallengeGuider(Parcel parcel) {
        this.challengeTitle = parcel.readString();
        this.challengeType = parcel.readString();
        this.buttonText = parcel.readString();
        this.challengeSchema = parcel.readString();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
