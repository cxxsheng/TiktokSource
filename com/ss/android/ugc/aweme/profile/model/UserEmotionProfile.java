package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class UserEmotionProfile implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserEmotionProfile> CREATOR = new C445510HSg(UserEmotionProfile.class);

    @SerializedName("digg_status")
    public int colorEmotionDigged;

    @SerializedName("emotion_template")
    public EmotionTemplate emotionTemplate;

    @SerializedName("expire_timestamp")
    public Long expireTimestamp;

    @SerializedName("emo_res_code")
    public int statusCode;

    @SerializedName("user_emotion_id")
    public String userEmotionId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.userEmotionId);
        parcel.writeParcelable(this.emotionTemplate, i);
        parcel.writeInt(this.colorEmotionDigged);
        if (this.expireTimestamp == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.expireTimestamp.longValue());
        }
        parcel.writeInt(this.statusCode);
    }

    public final int getColorEmotionDigged() {
        return this.colorEmotionDigged;
    }

    public final EmotionTemplate getEmotionTemplate() {
        return this.emotionTemplate;
    }

    public final Long getExpireTimestamp() {
        return this.expireTimestamp;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getUserEmotionId() {
        return this.userEmotionId;
    }

    public UserEmotionProfile() {
        this.statusCode = 1;
    }

    public final void setColorEmotionDigged(int i) {
        this.colorEmotionDigged = i;
    }

    public final void setEmotionTemplate(EmotionTemplate emotionTemplate) {
        this.emotionTemplate = emotionTemplate;
    }

    public final void setExpireTimestamp(Long l) {
        this.expireTimestamp = l;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setUserEmotionId(String str) {
        this.userEmotionId = str;
    }

    public UserEmotionProfile(Parcel parcel) {
        Long lValueOf;
        this.statusCode = 1;
        this.userEmotionId = parcel.readString();
        this.emotionTemplate = (EmotionTemplate) parcel.readParcelable(EmotionTemplate.class.getClassLoader());
        this.colorEmotionDigged = parcel.readInt();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.expireTimestamp = lValueOf;
        this.statusCode = parcel.readInt();
    }
}
