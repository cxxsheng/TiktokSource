package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CourseResponse implements Serializable {

    @SerializedName("buy_schema")
    public final String buySchema;

    @SerializedName("course")
    public final Course course;

    @SerializedName("course_expire_time_display")
    public final int courseExpireTimeDisplay;

    @SerializedName("ep_class_schema")
    public final String epClassSchema;

    @SerializedName("ep_student_uid")
    public final String epStudentUidStr;

    @SerializedName("punishment_status")
    public final int punishmentStatus;

    @SerializedName("service_entrance_list")
    public final List<ServiceEntrance> serviceEntranceList;

    public final CourseResponse copy(Course course, List<ServiceEntrance> list, String str, String str2, String str3, int i, int i2) {
        return new CourseResponse(course, list, str, str2, str3, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CourseResponse)) {
            return false;
        }
        CourseResponse courseResponse = (CourseResponse) obj;
        return Intrinsics.areEqual(this.course, courseResponse.course) && Intrinsics.areEqual(this.serviceEntranceList, courseResponse.serviceEntranceList) && Intrinsics.areEqual(this.buySchema, courseResponse.buySchema) && Intrinsics.areEqual(this.epStudentUidStr, courseResponse.epStudentUidStr) && Intrinsics.areEqual(this.epClassSchema, courseResponse.epClassSchema) && this.punishmentStatus == courseResponse.punishmentStatus && this.courseExpireTimeDisplay == courseResponse.courseExpireTimeDisplay;
    }

    public int hashCode() {
        Course course = this.course;
        int iHashCode = (course == null ? 0 : course.hashCode()) * 31;
        List<ServiceEntrance> list = this.serviceEntranceList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.buySchema;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.epStudentUidStr;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.epClassSchema;
        return ((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.punishmentStatus) * 31) + this.courseExpireTimeDisplay;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CourseResponse(course=");
        sb.append(this.course);
        sb.append(", serviceEntranceList=");
        sb.append(this.serviceEntranceList);
        sb.append(", buySchema=");
        sb.append(this.buySchema);
        sb.append(", epStudentUidStr=");
        sb.append(this.epStudentUidStr);
        sb.append(", epClassSchema=");
        sb.append(this.epClassSchema);
        sb.append(", punishmentStatus=");
        sb.append(this.punishmentStatus);
        sb.append(", courseExpireTimeDisplay=");
        sb.append(this.courseExpireTimeDisplay);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBuySchema() {
        return this.buySchema;
    }

    public final Course getCourse() {
        return this.course;
    }

    public final int getCourseExpireTimeDisplay() {
        return this.courseExpireTimeDisplay;
    }

    public final String getEpClassSchema() {
        return this.epClassSchema;
    }

    public final String getEpStudentUidStr() {
        return this.epStudentUidStr;
    }

    public final int getPunishmentStatus() {
        return this.punishmentStatus;
    }

    public final List<ServiceEntrance> getServiceEntranceList() {
        return this.serviceEntranceList;
    }

    public CourseResponse() {
        this(null, null, null, null, null, 0, 0);
    }

    public CourseResponse(Course course, List<ServiceEntrance> list, String str, String str2, String str3, int i, int i2) {
        this.course = course;
        this.serviceEntranceList = list;
        this.buySchema = str;
        this.epStudentUidStr = str2;
        this.epClassSchema = str3;
        this.punishmentStatus = i;
        this.courseExpireTimeDisplay = i2;
    }
}
