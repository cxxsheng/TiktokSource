package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Lesson implements Serializable {

    @SerializedName("course_id")
    public final long courseId;

    @SerializedName("course_id_str")
    public final String courseIdStr;

    @SerializedName("user_course_status")
    public final int courseStatus;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("history")
    public final LessonHistory history;

    @SerializedName("lesson_id")
    public final long lessonId;

    @SerializedName("lesson_id_str")
    public final String lessonIdStr;

    @SerializedName("lesson_number")
    public final Integer lessonNumber;

    @SerializedName("lesson_type")
    public final Integer lessonType;

    @SerializedName("next_lesson_id")
    public final long nextLessonId;

    @SerializedName("next_lesson_id_str")
    public final String nextLessonIdStr;

    @SerializedName("note_info")
    public final AwemeLessonNoteInfo noteInfo;

    @SerializedName("playback_status")
    public final int playbackStatus;

    @SerializedName("room_schema")
    public final String roomSchema;

    @SerializedName("room_status")
    public final int roomStatus;

    @SerializedName("start_time")
    public final long startTime;

    @SerializedName("teacher_info")
    public final UserInfo teacherInfo;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("trial_type")
    public final int trialType;

    @SerializedName("unit")
    public final LessonUnit unit;

    @SerializedName("version")
    public final int version;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final VideoInfo videoInfo;

    public final Lesson copy(long j, String str, Integer num, Integer num2, String str2, long j2, String str3, VideoInfo videoInfo, LessonHistory lessonHistory, LessonUnit lessonUnit, int i, long j3, String str4, UserInfo userInfo, int i2, int i3, AwemeLessonNoteInfo awemeLessonNoteInfo, int i4, long j4, long j5, int i5, String roomSchema) {
        Intrinsics.checkNotNullParameter(roomSchema, "roomSchema");
        return new Lesson(j, str, num, num2, str2, j2, str3, videoInfo, lessonHistory, lessonUnit, i, j3, str4, userInfo, i2, i3, awemeLessonNoteInfo, i4, j4, j5, i5, roomSchema);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lesson)) {
            return false;
        }
        Lesson lesson = (Lesson) obj;
        return this.lessonId == lesson.lessonId && Intrinsics.areEqual(this.lessonIdStr, lesson.lessonIdStr) && Intrinsics.areEqual(this.lessonType, lesson.lessonType) && Intrinsics.areEqual(this.lessonNumber, lesson.lessonNumber) && Intrinsics.areEqual(this.title, lesson.title) && this.courseId == lesson.courseId && Intrinsics.areEqual(this.courseIdStr, lesson.courseIdStr) && Intrinsics.areEqual(this.videoInfo, lesson.videoInfo) && Intrinsics.areEqual(this.history, lesson.history) && Intrinsics.areEqual(this.unit, lesson.unit) && this.courseStatus == lesson.courseStatus && this.nextLessonId == lesson.nextLessonId && Intrinsics.areEqual(this.nextLessonIdStr, lesson.nextLessonIdStr) && Intrinsics.areEqual(this.teacherInfo, lesson.teacherInfo) && this.trialType == lesson.trialType && this.version == lesson.version && Intrinsics.areEqual(this.noteInfo, lesson.noteInfo) && this.roomStatus == lesson.roomStatus && this.startTime == lesson.startTime && this.endTime == lesson.endTime && this.playbackStatus == lesson.playbackStatus && Intrinsics.areEqual(this.roomSchema, lesson.roomSchema);
    }

    public int hashCode() {
        long j = this.lessonId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.lessonIdStr;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.lessonType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.lessonNumber;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        long j2 = this.courseId;
        int i2 = (((iHashCode3 + iHashCode4) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str3 = this.courseIdStr;
        int iHashCode5 = (i2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        VideoInfo videoInfo = this.videoInfo;
        int iHashCode6 = (iHashCode5 + (videoInfo == null ? 0 : videoInfo.hashCode())) * 31;
        LessonHistory lessonHistory = this.history;
        int iHashCode7 = (iHashCode6 + (lessonHistory == null ? 0 : lessonHistory.hashCode())) * 31;
        LessonUnit lessonUnit = this.unit;
        int iHashCode8 = (((iHashCode7 + (lessonUnit == null ? 0 : lessonUnit.hashCode())) * 31) + this.courseStatus) * 31;
        long j3 = this.nextLessonId;
        int i3 = (iHashCode8 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str4 = this.nextLessonIdStr;
        int iHashCode9 = (i3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UserInfo userInfo = this.teacherInfo;
        int iHashCode10 = (((((iHashCode9 + (userInfo == null ? 0 : userInfo.hashCode())) * 31) + this.trialType) * 31) + this.version) * 31;
        AwemeLessonNoteInfo awemeLessonNoteInfo = this.noteInfo;
        int iHashCode11 = (((iHashCode10 + (awemeLessonNoteInfo != null ? awemeLessonNoteInfo.hashCode() : 0)) * 31) + this.roomStatus) * 31;
        long j4 = this.startTime;
        long j5 = this.endTime;
        return ((((((iHashCode11 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) ((j5 >>> 32) ^ j5))) * 31) + this.playbackStatus) * 31) + this.roomSchema.hashCode();
    }

    public String toString() {
        return "Lesson(lessonId=" + this.lessonId + ", lessonIdStr=" + this.lessonIdStr + ", lessonType=" + this.lessonType + ", lessonNumber=" + this.lessonNumber + ", title=" + this.title + ", courseId=" + this.courseId + ", courseIdStr=" + this.courseIdStr + ", videoInfo=" + this.videoInfo + ", history=" + this.history + ", unit=" + this.unit + ", courseStatus=" + this.courseStatus + ", nextLessonId=" + this.nextLessonId + ", nextLessonIdStr=" + this.nextLessonIdStr + ", teacherInfo=" + this.teacherInfo + ", trialType=" + this.trialType + ", version=" + this.version + ", noteInfo=" + this.noteInfo + ", roomStatus=" + this.roomStatus + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", playbackStatus=" + this.playbackStatus + ", roomSchema=" + this.roomSchema + ')';
    }

    public final long getCourseId() {
        return this.courseId;
    }

    public final String getCourseIdStr() {
        return this.courseIdStr;
    }

    public final int getCourseStatus() {
        return this.courseStatus;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final LessonHistory getHistory() {
        return this.history;
    }

    public final long getLessonId() {
        return this.lessonId;
    }

    public final String getLessonIdStr() {
        return this.lessonIdStr;
    }

    public final Integer getLessonNumber() {
        return this.lessonNumber;
    }

    public final Integer getLessonType() {
        return this.lessonType;
    }

    public final long getNextLessonId() {
        return this.nextLessonId;
    }

    public final String getNextLessonIdStr() {
        return this.nextLessonIdStr;
    }

    public final AwemeLessonNoteInfo getNoteInfo() {
        return this.noteInfo;
    }

    public final int getPlaybackStatus() {
        return this.playbackStatus;
    }

    public final String getRoomSchema() {
        return this.roomSchema;
    }

    public final int getRoomStatus() {
        return this.roomStatus;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final UserInfo getTeacherInfo() {
        return this.teacherInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTrialType() {
        return this.trialType;
    }

    public final LessonUnit getUnit() {
        return this.unit;
    }

    public final int getVersion() {
        return this.version;
    }

    public final VideoInfo getVideoInfo() {
        return this.videoInfo;
    }

    public Lesson() {
        this(0L, null, null, null, null, 0L, "", null, null, null, 1, 0L, "", null, 0, 0, null, 0, 0L, 0L, 0, "");
    }

    public Lesson(long j, String str, Integer num, Integer num2, String str2, long j2, String str3, VideoInfo videoInfo, LessonHistory lessonHistory, LessonUnit lessonUnit, int i, long j3, String str4, UserInfo userInfo, int i2, int i3, AwemeLessonNoteInfo awemeLessonNoteInfo, int i4, long j4, long j5, int i5, String roomSchema) {
        Intrinsics.checkNotNullParameter(roomSchema, "roomSchema");
        this.lessonId = j;
        this.lessonIdStr = str;
        this.lessonType = num;
        this.lessonNumber = num2;
        this.title = str2;
        this.courseId = j2;
        this.courseIdStr = str3;
        this.videoInfo = videoInfo;
        this.history = lessonHistory;
        this.unit = lessonUnit;
        this.courseStatus = i;
        this.nextLessonId = j3;
        this.nextLessonIdStr = str4;
        this.teacherInfo = userInfo;
        this.trialType = i2;
        this.version = i3;
        this.noteInfo = awemeLessonNoteInfo;
        this.roomStatus = i4;
        this.startTime = j4;
        this.endTime = j5;
        this.playbackStatus = i5;
        this.roomSchema = roomSchema;
    }
}
