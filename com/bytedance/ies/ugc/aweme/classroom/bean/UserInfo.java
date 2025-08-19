package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class UserInfo implements Serializable {

    @SerializedName("avatar_url")
    public final String avatarUrl;

    @SerializedName("aweme_schema")
    public final String awemeSchema;

    @SerializedName("ep_uid")
    public final long epUID;

    @SerializedName("ep_uid_str")
    public final String epUIDStr;

    @SerializedName("intro")
    public final String intro;

    @SerializedName("labels")
    public final List<UserLabel> labels;

    @SerializedName("on_sale_goods_number")
    public final Long onSaleGoodsNum;

    @SerializedName("study_student_number")
    public final Long studyStudentNumber;

    @SerializedName("teacher_profile_schema")
    public final String teacherProfileSchema;

    @SerializedName("nick_name")
    public final String userName;

    @SerializedName("user_status")
    public final Integer userStatus;

    public final UserInfo copy(long j, String str, String str2, String str3, String str4, Integer num, List<UserLabel> list, Long l, Long l2, String str5, String str6) {
        return new UserInfo(j, str, str2, str3, str4, num, list, l, l2, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) obj;
        return this.epUID == userInfo.epUID && Intrinsics.areEqual(this.epUIDStr, userInfo.epUIDStr) && Intrinsics.areEqual(this.userName, userInfo.userName) && Intrinsics.areEqual(this.avatarUrl, userInfo.avatarUrl) && Intrinsics.areEqual(this.intro, userInfo.intro) && Intrinsics.areEqual(this.userStatus, userInfo.userStatus) && Intrinsics.areEqual(this.labels, userInfo.labels) && Intrinsics.areEqual(this.onSaleGoodsNum, userInfo.onSaleGoodsNum) && Intrinsics.areEqual(this.studyStudentNumber, userInfo.studyStudentNumber) && Intrinsics.areEqual(this.awemeSchema, userInfo.awemeSchema) && Intrinsics.areEqual(this.teacherProfileSchema, userInfo.teacherProfileSchema);
    }

    public int hashCode() {
        long j = this.epUID;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.epUIDStr;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.userName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.avatarUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.intro;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.userStatus;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        List<UserLabel> list = this.labels;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.onSaleGoodsNum;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.studyStudentNumber;
        int iHashCode8 = (iHashCode7 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str5 = this.awemeSchema;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.teacherProfileSchema;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "UserInfo(epUID=" + this.epUID + ", epUIDStr=" + this.epUIDStr + ", userName=" + this.userName + ", avatarUrl=" + this.avatarUrl + ", intro=" + this.intro + ", userStatus=" + this.userStatus + ", labels=" + this.labels + ", onSaleGoodsNum=" + this.onSaleGoodsNum + ", studyStudentNumber=" + this.studyStudentNumber + ", awemeSchema=" + this.awemeSchema + ", teacherProfileSchema=" + this.teacherProfileSchema + ')';
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getAwemeSchema() {
        return this.awemeSchema;
    }

    public final long getEpUID() {
        return this.epUID;
    }

    public final String getEpUIDStr() {
        return this.epUIDStr;
    }

    public final String getIntro() {
        return this.intro;
    }

    public final List<UserLabel> getLabels() {
        return this.labels;
    }

    public final Long getOnSaleGoodsNum() {
        return this.onSaleGoodsNum;
    }

    public final Long getStudyStudentNumber() {
        return this.studyStudentNumber;
    }

    public final String getTeacherProfileSchema() {
        return this.teacherProfileSchema;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final Integer getUserStatus() {
        return this.userStatus;
    }

    public UserInfo() {
        this(0L, null, "", "", "", 1, null, 0L, 0L, null, null);
    }

    public UserInfo(long j, String str, String str2, String str3, String str4, Integer num, List<UserLabel> list, Long l, Long l2, String str5, String str6) {
        this.epUID = j;
        this.epUIDStr = str;
        this.userName = str2;
        this.avatarUrl = str3;
        this.intro = str4;
        this.userStatus = num;
        this.labels = list;
        this.onSaleGoodsNum = l;
        this.studyStudentNumber = l2;
        this.awemeSchema = str5;
        this.teacherProfileSchema = str6;
    }
}
