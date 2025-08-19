package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class ProfilePerfection {

    @SerializedName("avatar")
    public Float avatar;

    @SerializedName("birthday")
    public Float birthday;

    @SerializedName("gender")
    public Float gender;

    @SerializedName("location")
    public Float location;

    @SerializedName("nickname")
    public Float nickname;

    @SerializedName("school")
    public Float school;

    @SerializedName("short_id")
    public Float shortId;

    @SerializedName("signature")
    public Float signature;

    public Float getAvatar() throws NullValueException {
        Float f = this.avatar;
        if (f != null) {
            return f;
        }
        throw new NullValueException();
    }

    public Float getBirthday() throws NullValueException {
        Float f = this.birthday;
        if (f != null) {
            return f;
        }
        throw new NullValueException();
    }

    public Float getGender() throws NullValueException {
        Float f = this.gender;
        if (f != null) {
            return f;
        }
        throw new NullValueException();
    }

    public Float getLocation() throws NullValueException {
        Float f = this.location;
        if (f != null) {
            return f;
        }
        throw new NullValueException();
    }

    public Float getNickname() throws NullValueException {
        Float f = this.nickname;
        if (f != null) {
            return f;
        }
        throw new NullValueException();
    }

    public Float getSchool() throws NullValueException {
        Float f = this.school;
        if (f != null) {
            return f;
        }
        throw new NullValueException();
    }

    public Float getShortId() throws NullValueException {
        Float f = this.shortId;
        if (f != null) {
            return f;
        }
        throw new NullValueException();
    }

    public Float getSignature() throws NullValueException {
        Float f = this.signature;
        if (f != null) {
            return f;
        }
        throw new NullValueException();
    }
}
