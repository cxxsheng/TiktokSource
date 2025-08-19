package com.bytedance.ies.ugc.aweme.classroom.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes14.dex */
public final class HistoryRecord implements Serializable {

    @SerializedName("end_ts")
    public long endTs;

    @SerializedName("lesson_type")
    public int lessonType;

    @SerializedName("play_end_sec")
    public long playEndSec;

    @SerializedName("play_start_sec")
    public long playStartSec;

    @SerializedName("start_ts")
    public long startTs;

    @SerializedName("lesson_id")
    public String lessonId = "";

    @SerializedName("course_id")
    public String courseId = "";

    @SerializedName("vid")
    public String vid = "";

    public final String getCourseId() {
        return this.courseId;
    }

    public final long getEndTs() {
        return this.endTs;
    }

    public final String getLessonId() {
        return this.lessonId;
    }

    public final int getLessonType() {
        return this.lessonType;
    }

    public final long getPlayEndSec() {
        return this.playEndSec;
    }

    public final long getPlayStartSec() {
        return this.playStartSec;
    }

    public final long getStartTs() {
        return this.startTs;
    }

    public final String getVid() {
        return this.vid;
    }

    public final void setCourseId(String str) {
        this.courseId = str;
    }

    public final void setEndTs(long j) {
        this.endTs = j;
    }

    public final void setLessonId(String str) {
        this.lessonId = str;
    }

    public final void setLessonType(int i) {
        this.lessonType = i;
    }

    public final void setPlayEndSec(long j) {
        this.playEndSec = j;
    }

    public final void setPlayStartSec(long j) {
        this.playStartSec = j;
    }

    public final void setStartTs(long j) {
        this.startTs = j;
    }

    public final void setVid(String str) {
        this.vid = str;
    }
}
