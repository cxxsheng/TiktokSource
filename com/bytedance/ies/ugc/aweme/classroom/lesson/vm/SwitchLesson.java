package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SwitchLesson implements Serializable {
    public final boolean fromFilterCategory;
    public final LessonState nextLesson;
    public final LessonState preLesson;
    public final SwitchLessonType switchType;

    public final SwitchLesson copy(SwitchLessonType switchType, LessonState lessonState, LessonState nextLesson, boolean z) {
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        Intrinsics.checkNotNullParameter(nextLesson, "nextLesson");
        return new SwitchLesson(switchType, lessonState, nextLesson, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SwitchLesson)) {
            return false;
        }
        SwitchLesson switchLesson = (SwitchLesson) obj;
        return this.switchType == switchLesson.switchType && Intrinsics.areEqual(this.preLesson, switchLesson.preLesson) && Intrinsics.areEqual(this.nextLesson, switchLesson.nextLesson) && this.fromFilterCategory == switchLesson.fromFilterCategory;
    }

    public int hashCode() {
        int iHashCode = this.switchType.hashCode() * 31;
        LessonState lessonState = this.preLesson;
        return ((((iHashCode + (lessonState == null ? 0 : lessonState.hashCode())) * 31) + this.nextLesson.hashCode()) * 31) + (this.fromFilterCategory ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchLesson(switchType=");
        sb.append(this.switchType);
        sb.append(", preLesson=");
        sb.append(this.preLesson);
        sb.append(", nextLesson=");
        sb.append(this.nextLesson);
        sb.append(", fromFilterCategory=");
        sb.append(this.fromFilterCategory);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getFromFilterCategory() {
        return this.fromFilterCategory;
    }

    public final LessonState getNextLesson() {
        return this.nextLesson;
    }

    public final LessonState getPreLesson() {
        return this.preLesson;
    }

    public final SwitchLessonType getSwitchType() {
        return this.switchType;
    }

    public SwitchLesson(SwitchLessonType switchType, LessonState lessonState, LessonState nextLesson, boolean z) {
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        Intrinsics.checkNotNullParameter(nextLesson, "nextLesson");
        this.switchType = switchType;
        this.preLesson = lessonState;
        this.nextLesson = nextLesson;
        this.fromFilterCategory = z;
    }
}
