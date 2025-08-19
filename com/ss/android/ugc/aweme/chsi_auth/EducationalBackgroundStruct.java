package com.ss.android.ugc.aweme.chsi_auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class EducationalBackgroundStruct implements Serializable {

    @SerializedName("educational_level")
    public final String educationalLevel;

    @SerializedName("id_card_no")
    public final String idCardNo;

    @SerializedName("learning_style")
    public final String learningStyle;

    @SerializedName("leave_school_time")
    public final String leaveSchoolTime;

    @SerializedName("name")
    public final String name;

    @SerializedName("school_name")
    public final String schoolName;

    public final EducationalBackgroundStruct copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new EducationalBackgroundStruct(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EducationalBackgroundStruct)) {
            return false;
        }
        EducationalBackgroundStruct educationalBackgroundStruct = (EducationalBackgroundStruct) obj;
        return Intrinsics.areEqual(this.name, educationalBackgroundStruct.name) && Intrinsics.areEqual(this.idCardNo, educationalBackgroundStruct.idCardNo) && Intrinsics.areEqual(this.schoolName, educationalBackgroundStruct.schoolName) && Intrinsics.areEqual(this.leaveSchoolTime, educationalBackgroundStruct.leaveSchoolTime) && Intrinsics.areEqual(this.educationalLevel, educationalBackgroundStruct.educationalLevel) && Intrinsics.areEqual(this.learningStyle, educationalBackgroundStruct.learningStyle);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.idCardNo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schoolName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.leaveSchoolTime;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.educationalLevel;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.learningStyle;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EducationalBackgroundStruct(name=");
        sb.append(this.name);
        sb.append(", idCardNo=");
        sb.append(this.idCardNo);
        sb.append(", schoolName=");
        sb.append(this.schoolName);
        sb.append(", leaveSchoolTime=");
        sb.append(this.leaveSchoolTime);
        sb.append(", educationalLevel=");
        sb.append(this.educationalLevel);
        sb.append(", learningStyle=");
        sb.append(this.learningStyle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEducationalLevel() {
        return this.educationalLevel;
    }

    public final String getIdCardNo() {
        return this.idCardNo;
    }

    public final String getLearningStyle() {
        return this.learningStyle;
    }

    public final String getLeaveSchoolTime() {
        return this.leaveSchoolTime;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSchoolName() {
        return this.schoolName;
    }

    public EducationalBackgroundStruct() {
        this(null, null, null, null, null, null);
    }

    public EducationalBackgroundStruct(String str, String str2, String str3, String str4, String str5, String str6) {
        this.name = str;
        this.idCardNo = str2;
        this.schoolName = str3;
        this.leaveSchoolTime = str4;
        this.educationalLevel = str5;
        this.learningStyle = str6;
    }
}
