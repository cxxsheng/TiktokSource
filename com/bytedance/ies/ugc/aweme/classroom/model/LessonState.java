package com.bytedance.ies.ugc.aweme.classroom.model;

import X.InterfaceC844280WxT;
import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.ies.ugc.aweme.classroom.bean.AwemeLessonNoteInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonHistory;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType;
import com.bytedance.ies.ugc.aweme.classroom.bean.UserInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LessonState implements Serializable, InterfaceC844280WxT {
    public final String courseId;
    public final LessonHistory history;
    public final LessonStatus lessonStatus;
    public final LessonType lessonType;
    public final String liveRoomSchema;
    public final AwemeLessonNoteInfo noteInfo;
    public final LessonCategoryState parentCategory;
    public final LessonVideoPlayState playState;
    public final Number sequence;
    public final int studyStatus;
    public final UserInfo teacherInfo;
    public final double timeInfo;
    public final String title;
    public final LessonTrialType trial;
    public final String uniqueId;
    public final String unitId;
    public final VideoInfo video;

    public final LessonState copy(String uniqueId, String str, String title, double d, Number sequence, int i, LessonVideoPlayState playState, LessonCategoryState lessonCategoryState, VideoInfo videoInfo, LessonHistory lessonHistory, UserInfo userInfo, LessonStatus lessonStatus, LessonTrialType lessonTrialType, String str2, AwemeLessonNoteInfo awemeLessonNoteInfo, String liveRoomSchema, LessonType lessonType) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(playState, "playState");
        Intrinsics.checkNotNullParameter(lessonStatus, "lessonStatus");
        Intrinsics.checkNotNullParameter(liveRoomSchema, "liveRoomSchema");
        return new LessonState(uniqueId, str, title, d, sequence, i, playState, lessonCategoryState, videoInfo, lessonHistory, userInfo, lessonStatus, lessonTrialType, str2, awemeLessonNoteInfo, liveRoomSchema, lessonType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LessonState)) {
            return false;
        }
        LessonState lessonState = (LessonState) obj;
        return Intrinsics.areEqual(this.uniqueId, lessonState.uniqueId) && Intrinsics.areEqual(this.courseId, lessonState.courseId) && Intrinsics.areEqual(this.title, lessonState.title) && Double.compare(this.timeInfo, lessonState.timeInfo) == 0 && Intrinsics.areEqual(this.sequence, lessonState.sequence) && this.studyStatus == lessonState.studyStatus && this.playState == lessonState.playState && Intrinsics.areEqual(this.parentCategory, lessonState.parentCategory) && Intrinsics.areEqual(this.video, lessonState.video) && Intrinsics.areEqual(this.history, lessonState.history) && Intrinsics.areEqual(this.teacherInfo, lessonState.teacherInfo) && this.lessonStatus == lessonState.lessonStatus && this.trial == lessonState.trial && Intrinsics.areEqual(this.unitId, lessonState.unitId) && Intrinsics.areEqual(this.noteInfo, lessonState.noteInfo) && Intrinsics.areEqual(this.liveRoomSchema, lessonState.liveRoomSchema) && this.lessonType == lessonState.lessonType;
    }

    public int hashCode() {
        int iHashCode = this.uniqueId.hashCode() * 31;
        String str = this.courseId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.title.hashCode()) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.timeInfo);
        int iHashCode3 = (((((((iHashCode2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.sequence.hashCode()) * 31) + this.studyStatus) * 31) + this.playState.hashCode()) * 31;
        LessonCategoryState lessonCategoryState = this.parentCategory;
        int iHashCode4 = (iHashCode3 + (lessonCategoryState == null ? 0 : lessonCategoryState.hashCode())) * 31;
        VideoInfo videoInfo = this.video;
        int iHashCode5 = (iHashCode4 + (videoInfo == null ? 0 : videoInfo.hashCode())) * 31;
        LessonHistory lessonHistory = this.history;
        int iHashCode6 = (iHashCode5 + (lessonHistory == null ? 0 : lessonHistory.hashCode())) * 31;
        UserInfo userInfo = this.teacherInfo;
        int iHashCode7 = (((iHashCode6 + (userInfo == null ? 0 : userInfo.hashCode())) * 31) + this.lessonStatus.hashCode()) * 31;
        LessonTrialType lessonTrialType = this.trial;
        int iHashCode8 = (iHashCode7 + (lessonTrialType == null ? 0 : lessonTrialType.hashCode())) * 31;
        String str2 = this.unitId;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AwemeLessonNoteInfo awemeLessonNoteInfo = this.noteInfo;
        int iHashCode10 = (((iHashCode9 + (awemeLessonNoteInfo == null ? 0 : awemeLessonNoteInfo.hashCode())) * 31) + this.liveRoomSchema.hashCode()) * 31;
        LessonType lessonType = this.lessonType;
        return iHashCode10 + (lessonType != null ? lessonType.hashCode() : 0);
    }

    public String toString() {
        return "LessonState(uniqueId=" + this.uniqueId + ", courseId=" + this.courseId + ", title=" + this.title + ", timeInfo=" + this.timeInfo + ", sequence=" + this.sequence + ", studyStatus=" + this.studyStatus + ", playState=" + this.playState + ", parentCategory=" + this.parentCategory + ", video=" + this.video + ", history=" + this.history + ", teacherInfo=" + this.teacherInfo + ", lessonStatus=" + this.lessonStatus + ", trial=" + this.trial + ", unitId=" + this.unitId + ", noteInfo=" + this.noteInfo + ", liveRoomSchema=" + this.liveRoomSchema + ", lessonType=" + this.lessonType + ')';
    }

    public final String getCourseId() {
        return this.courseId;
    }

    public final LessonHistory getHistory() {
        return this.history;
    }

    public final LessonStatus getLessonStatus() {
        return this.lessonStatus;
    }

    public final LessonType getLessonType() {
        return this.lessonType;
    }

    public final String getLiveRoomSchema() {
        return this.liveRoomSchema;
    }

    public final AwemeLessonNoteInfo getNoteInfo() {
        return this.noteInfo;
    }

    public final LessonCategoryState getParentCategory() {
        return this.parentCategory;
    }

    public final LessonVideoPlayState getPlayState() {
        return this.playState;
    }

    public final Number getSequence() {
        return this.sequence;
    }

    public final int getStudyStatus() {
        return this.studyStatus;
    }

    public final UserInfo getTeacherInfo() {
        return this.teacherInfo;
    }

    public final double getTimeInfo() {
        return this.timeInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    public final LessonTrialType getTrial() {
        return this.trial;
    }

    @Override // X.InterfaceC844280WxT
    public String getUniqueId() {
        return this.uniqueId;
    }

    public final String getUnitId() {
        return this.unitId;
    }

    public final VideoInfo getVideo() {
        return this.video;
    }

    public LessonState() {
        this("", "", "", 0.0d, 0, 0, LessonVideoPlayState.NOT_PLAYED, null, null, null, null, LessonStatus.VIDEO, null, null, null, "", null);
    }

    public LessonState(String uniqueId, String str, String title, double d, Number sequence, int i, LessonVideoPlayState playState, LessonCategoryState lessonCategoryState, VideoInfo videoInfo, LessonHistory lessonHistory, UserInfo userInfo, LessonStatus lessonStatus, LessonTrialType lessonTrialType, String str2, AwemeLessonNoteInfo awemeLessonNoteInfo, String liveRoomSchema, LessonType lessonType) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(playState, "playState");
        Intrinsics.checkNotNullParameter(lessonStatus, "lessonStatus");
        Intrinsics.checkNotNullParameter(liveRoomSchema, "liveRoomSchema");
        this.uniqueId = uniqueId;
        this.courseId = str;
        this.title = title;
        this.timeInfo = d;
        this.sequence = sequence;
        this.studyStatus = i;
        this.playState = playState;
        this.parentCategory = lessonCategoryState;
        this.video = videoInfo;
        this.history = lessonHistory;
        this.teacherInfo = userInfo;
        this.lessonStatus = lessonStatus;
        this.trial = lessonTrialType;
        this.unitId = str2;
        this.noteInfo = awemeLessonNoteInfo;
        this.liveRoomSchema = liveRoomSchema;
        this.lessonType = lessonType;
    }
}
