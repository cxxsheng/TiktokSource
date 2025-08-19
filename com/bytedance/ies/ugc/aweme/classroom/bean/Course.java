package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Course implements Serializable {

    @SerializedName("biz_type")
    public final Integer bizType;

    @SerializedName("copyright_owner")
    public final String copyrightOwner;

    @SerializedName("course_id")
    public final long courseId;

    @SerializedName("course_id_str")
    public final String courseIdStr;

    @SerializedName("labels")
    public final List<CourseLabel> courseLabel;

    @SerializedName("user_course_status")
    public final int courseStatus;

    @SerializedName("course_type")
    public final int courseType;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String description;

    @SerializedName("enable_anti_theater_rip")
    public final Boolean enableAntiTheaterRip;

    @SerializedName("enable_copyright_statement")
    public final Boolean enableCopyrightStatement;

    @SerializedName("enable_screen_prohibited")
    public final Boolean enableScreenProhibited;

    @SerializedName("enable_watermark")
    public final Boolean enableWatermark;

    @SerializedName("study_expire_time")
    public final long expireTime;

    @SerializedName("has_expire")
    public final Boolean hasExpire;

    @SerializedName("im_info")
    public final CourseIMInfo imInfo;

    @SerializedName("learning_info")
    public final CourseLearningInfo learningInfo;

    @SerializedName("lesson_num")
    public final Long lessonNum;

    @SerializedName("material_info")
    public final CourseMaterialInfo materialInfo;

    @SerializedName("preset_lesson_num")
    public final Long presetLessonNum;

    @SerializedName("square_cover")
    public final List<ImageInfo> squareCover;

    @SerializedName("square_cover_blur")
    public final List<ImageInfo> squareCoverBlur;

    @SerializedName("student_paper_info")
    public final CourseStudentPaperInfo studentPaperInfo;

    @SerializedName("study_expire_time_copywriter_plans")
    public final String studyExpireTimeCopywriterPlans;

    @SerializedName("teacher_list")
    public final List<UserInfo> teacherList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("version")
    public final long version;

    @SerializedName("watermark")
    public final String watermark;

    public final Course copy(long j, String str, long j2, int i, String str2, List<ImageInfo> list, List<ImageInfo> list2, String str3, List<UserInfo> list3, Boolean bool, int i2, List<CourseLabel> list4, Integer num, Boolean bool2, String str4, Boolean bool3, Boolean bool4, String str5, Boolean bool5, Long l, Long l2, CourseStudentPaperInfo courseStudentPaperInfo, CourseIMInfo courseIMInfo, CourseLearningInfo courseLearningInfo, CourseMaterialInfo courseMaterialInfo, long j3, String str6) {
        return new Course(j, str, j2, i, str2, list, list2, str3, list3, bool, i2, list4, num, bool2, str4, bool3, bool4, str5, bool5, l, l2, courseStudentPaperInfo, courseIMInfo, courseLearningInfo, courseMaterialInfo, j3, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Course)) {
            return false;
        }
        Course course = (Course) obj;
        return this.courseId == course.courseId && Intrinsics.areEqual(this.courseIdStr, course.courseIdStr) && this.version == course.version && this.courseType == course.courseType && Intrinsics.areEqual(this.title, course.title) && Intrinsics.areEqual(this.squareCover, course.squareCover) && Intrinsics.areEqual(this.squareCoverBlur, course.squareCoverBlur) && Intrinsics.areEqual(this.description, course.description) && Intrinsics.areEqual(this.teacherList, course.teacherList) && Intrinsics.areEqual(this.hasExpire, course.hasExpire) && this.courseStatus == course.courseStatus && Intrinsics.areEqual(this.courseLabel, course.courseLabel) && Intrinsics.areEqual(this.bizType, course.bizType) && Intrinsics.areEqual(this.enableWatermark, course.enableWatermark) && Intrinsics.areEqual(this.watermark, course.watermark) && Intrinsics.areEqual(this.enableAntiTheaterRip, course.enableAntiTheaterRip) && Intrinsics.areEqual(this.enableCopyrightStatement, course.enableCopyrightStatement) && Intrinsics.areEqual(this.copyrightOwner, course.copyrightOwner) && Intrinsics.areEqual(this.enableScreenProhibited, course.enableScreenProhibited) && Intrinsics.areEqual(this.presetLessonNum, course.presetLessonNum) && Intrinsics.areEqual(this.lessonNum, course.lessonNum) && Intrinsics.areEqual(this.studentPaperInfo, course.studentPaperInfo) && Intrinsics.areEqual(this.imInfo, course.imInfo) && Intrinsics.areEqual(this.learningInfo, course.learningInfo) && Intrinsics.areEqual(this.materialInfo, course.materialInfo) && this.expireTime == course.expireTime && Intrinsics.areEqual(this.studyExpireTimeCopywriterPlans, course.studyExpireTimeCopywriterPlans);
    }

    public int hashCode() {
        long j = this.courseId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.courseIdStr;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.version;
        int i2 = (((((i + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.courseType) * 31;
        String str2 = this.title;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ImageInfo> list = this.squareCover;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<ImageInfo> list2 = this.squareCoverBlur;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<UserInfo> list3 = this.teacherList;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool = this.hasExpire;
        int iHashCode7 = (((iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31) + this.courseStatus) * 31;
        List<CourseLabel> list4 = this.courseLabel;
        int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Integer num = this.bizType;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.enableWatermark;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.watermark;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool3 = this.enableAntiTheaterRip;
        int iHashCode12 = (iHashCode11 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.enableCopyrightStatement;
        int iHashCode13 = (iHashCode12 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str5 = this.copyrightOwner;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool5 = this.enableScreenProhibited;
        int iHashCode15 = (iHashCode14 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Long l = this.presetLessonNum;
        int iHashCode16 = (iHashCode15 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.lessonNum;
        int iHashCode17 = (iHashCode16 + (l2 == null ? 0 : l2.hashCode())) * 31;
        CourseStudentPaperInfo courseStudentPaperInfo = this.studentPaperInfo;
        int iHashCode18 = (iHashCode17 + (courseStudentPaperInfo == null ? 0 : courseStudentPaperInfo.hashCode())) * 31;
        CourseIMInfo courseIMInfo = this.imInfo;
        int iHashCode19 = (iHashCode18 + (courseIMInfo == null ? 0 : courseIMInfo.hashCode())) * 31;
        CourseLearningInfo courseLearningInfo = this.learningInfo;
        int iHashCode20 = (iHashCode19 + (courseLearningInfo == null ? 0 : courseLearningInfo.hashCode())) * 31;
        CourseMaterialInfo courseMaterialInfo = this.materialInfo;
        int iHashCode21 = courseMaterialInfo == null ? 0 : courseMaterialInfo.hashCode();
        long j3 = this.expireTime;
        int i3 = (((iHashCode20 + iHashCode21) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        String str6 = this.studyExpireTimeCopywriterPlans;
        return i3 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "Course(courseId=" + this.courseId + ", courseIdStr=" + this.courseIdStr + ", version=" + this.version + ", courseType=" + this.courseType + ", title=" + this.title + ", squareCover=" + this.squareCover + ", squareCoverBlur=" + this.squareCoverBlur + ", description=" + this.description + ", teacherList=" + this.teacherList + ", hasExpire=" + this.hasExpire + ", courseStatus=" + this.courseStatus + ", courseLabel=" + this.courseLabel + ", bizType=" + this.bizType + ", enableWatermark=" + this.enableWatermark + ", watermark=" + this.watermark + ", enableAntiTheaterRip=" + this.enableAntiTheaterRip + ", enableCopyrightStatement=" + this.enableCopyrightStatement + ", copyrightOwner=" + this.copyrightOwner + ", enableScreenProhibited=" + this.enableScreenProhibited + ", presetLessonNum=" + this.presetLessonNum + ", lessonNum=" + this.lessonNum + ", studentPaperInfo=" + this.studentPaperInfo + ", imInfo=" + this.imInfo + ", learningInfo=" + this.learningInfo + ", materialInfo=" + this.materialInfo + ", expireTime=" + this.expireTime + ", studyExpireTimeCopywriterPlans=" + this.studyExpireTimeCopywriterPlans + ')';
    }

    public final Integer getBizType() {
        return this.bizType;
    }

    public final String getCopyrightOwner() {
        return this.copyrightOwner;
    }

    public final long getCourseId() {
        return this.courseId;
    }

    public final String getCourseIdStr() {
        return this.courseIdStr;
    }

    public final List<CourseLabel> getCourseLabel() {
        return this.courseLabel;
    }

    public final int getCourseStatus() {
        return this.courseStatus;
    }

    public final int getCourseType() {
        return this.courseType;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Boolean getEnableAntiTheaterRip() {
        return this.enableAntiTheaterRip;
    }

    public final Boolean getEnableCopyrightStatement() {
        return this.enableCopyrightStatement;
    }

    public final Boolean getEnableScreenProhibited() {
        return this.enableScreenProhibited;
    }

    public final Boolean getEnableWatermark() {
        return this.enableWatermark;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final Boolean getHasExpire() {
        return this.hasExpire;
    }

    public final CourseIMInfo getImInfo() {
        return this.imInfo;
    }

    public final CourseLearningInfo getLearningInfo() {
        return this.learningInfo;
    }

    public final Long getLessonNum() {
        return this.lessonNum;
    }

    public final CourseMaterialInfo getMaterialInfo() {
        return this.materialInfo;
    }

    public final Long getPresetLessonNum() {
        return this.presetLessonNum;
    }

    public final List<ImageInfo> getSquareCover() {
        return this.squareCover;
    }

    public final List<ImageInfo> getSquareCoverBlur() {
        return this.squareCoverBlur;
    }

    public final CourseStudentPaperInfo getStudentPaperInfo() {
        return this.studentPaperInfo;
    }

    public final String getStudyExpireTimeCopywriterPlans() {
        return this.studyExpireTimeCopywriterPlans;
    }

    public final List<UserInfo> getTeacherList() {
        return this.teacherList;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getVersion() {
        return this.version;
    }

    public final String getWatermark() {
        return this.watermark;
    }

    public Course() {
        this(0L, null, 0L, 0, "", null, null, null, null, Boolean.FALSE, 1, null, null, Boolean.FALSE, null, Boolean.FALSE, Boolean.FALSE, null, Boolean.FALSE, 0L, 0L, null, null, null, null, 0L, null);
    }

    public Course(long j, String str, long j2, int i, String str2, List<ImageInfo> list, List<ImageInfo> list2, String str3, List<UserInfo> list3, Boolean bool, int i2, List<CourseLabel> list4, Integer num, Boolean bool2, String str4, Boolean bool3, Boolean bool4, String str5, Boolean bool5, Long l, Long l2, CourseStudentPaperInfo courseStudentPaperInfo, CourseIMInfo courseIMInfo, CourseLearningInfo courseLearningInfo, CourseMaterialInfo courseMaterialInfo, long j3, String str6) {
        this.courseId = j;
        this.courseIdStr = str;
        this.version = j2;
        this.courseType = i;
        this.title = str2;
        this.squareCover = list;
        this.squareCoverBlur = list2;
        this.description = str3;
        this.teacherList = list3;
        this.hasExpire = bool;
        this.courseStatus = i2;
        this.courseLabel = list4;
        this.bizType = num;
        this.enableWatermark = bool2;
        this.watermark = str4;
        this.enableAntiTheaterRip = bool3;
        this.enableCopyrightStatement = bool4;
        this.copyrightOwner = str5;
        this.enableScreenProhibited = bool5;
        this.presetLessonNum = l;
        this.lessonNum = l2;
        this.studentPaperInfo = courseStudentPaperInfo;
        this.imInfo = courseIMInfo;
        this.learningInfo = courseLearningInfo;
        this.materialInfo = courseMaterialInfo;
        this.expireTime = j3;
        this.studyExpireTimeCopywriterPlans = str6;
    }
}
