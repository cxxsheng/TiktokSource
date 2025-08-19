package com.ss.android.ugc.aweme.sticker.preset.effectugc;

import O.O;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MediaUserInfo implements Serializable {

    @SerializedName("age")
    public final String age;

    @SerializedName("avatar")
    public final String avatar;

    @SerializedName("birthday")
    public final String birthday;

    @SerializedName("city")
    public final String city;

    @SerializedName("cn_zodiac")
    public final String cnZodiac;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("gender")
    public final String gender;

    @SerializedName("school_name")
    public final String schoolName;

    @SerializedName("uid")
    public final long uid;

    @SerializedName("user_name")
    public final String userName;

    @SerializedName("zodiac")
    public final String zodiac;

    public final MediaUserInfo copy(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        return new MediaUserInfo(j, str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaUserInfo)) {
            return false;
        }
        MediaUserInfo mediaUserInfo = (MediaUserInfo) obj;
        return this.uid == mediaUserInfo.uid && Intrinsics.areEqual(this.userName, mediaUserInfo.userName) && Intrinsics.areEqual(this.avatar, mediaUserInfo.avatar) && Intrinsics.areEqual(this.gender, mediaUserInfo.gender) && Intrinsics.areEqual(this.desc, mediaUserInfo.desc) && Intrinsics.areEqual(this.birthday, mediaUserInfo.birthday) && Intrinsics.areEqual(this.city, mediaUserInfo.city) && Intrinsics.areEqual(this.age, mediaUserInfo.age) && Intrinsics.areEqual(this.zodiac, mediaUserInfo.zodiac) && Intrinsics.areEqual(this.cnZodiac, mediaUserInfo.cnZodiac) && Intrinsics.areEqual(this.schoolName, mediaUserInfo.schoolName);
    }

    public int hashCode() {
        long j = this.uid;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.userName;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.avatar;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gender;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.desc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.birthday;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.city;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.age;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.zodiac;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.cnZodiac;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.schoolName;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return O.C("MediaUserInfo(uid=", Long.valueOf(this.uid), ", userName=", this.userName, ", avatar=", this.avatar, ", gender=", this.gender, ", desc=", this.desc, ", birthday=", this.birthday, ", city=", this.city, ", age=", this.age, ", zodiac=", this.zodiac, ", cnZodiac=", this.cnZodiac, ", schoolName=", this.schoolName, ')');
    }

    public final String getAge() {
        return this.age;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCnZodiac() {
        return this.cnZodiac;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getSchoolName() {
        return this.schoolName;
    }

    public final long getUid() {
        return this.uid;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getZodiac() {
        return this.zodiac;
    }

    public MediaUserInfo() {
        this(-1L, "", "", "", "", "", "", "", "", "", "");
    }

    public MediaUserInfo(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.uid = j;
        this.userName = str;
        this.avatar = str2;
        this.gender = str3;
        this.desc = str4;
        this.birthday = str5;
        this.city = str6;
        this.age = str7;
        this.zodiac = str8;
        this.cnZodiac = str9;
        this.schoolName = str10;
    }
}
