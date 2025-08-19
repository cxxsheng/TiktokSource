package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CourseLearningInfo implements Serializable {

    @SerializedName("learning_lesson")
    public final Lesson learningLesson;

    @SerializedName("learning_progress")
    public final Long learningProgress;

    public final CourseLearningInfo copy(Long l, Lesson lesson) {
        return new CourseLearningInfo(l, lesson);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CourseLearningInfo)) {
            return false;
        }
        CourseLearningInfo courseLearningInfo = (CourseLearningInfo) obj;
        return Intrinsics.areEqual(this.learningProgress, courseLearningInfo.learningProgress) && Intrinsics.areEqual(this.learningLesson, courseLearningInfo.learningLesson);
    }

    public int hashCode() {
        Long l = this.learningProgress;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Lesson lesson = this.learningLesson;
        return iHashCode + (lesson != null ? lesson.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CourseLearningInfo(learningProgress=");
        sb.append(this.learningProgress);
        sb.append(", learningLesson=");
        sb.append(this.learningLesson);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Lesson getLearningLesson() {
        return this.learningLesson;
    }

    public final Long getLearningProgress() {
        return this.learningProgress;
    }

    public CourseLearningInfo() {
        this(0L, null);
    }

    public CourseLearningInfo(Long l, Lesson lesson) {
        this.learningProgress = l;
        this.learningLesson = lesson;
    }
}
