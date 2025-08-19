package com.bytedance.ies.ugc.aweme.classroom.vm;

import X.InterfaceC844280WxT;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.datasource.AnchorInfo;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ClassroomPageState implements Serializable {
    public final List<InterfaceC844280WxT> allLessons;
    public final List<InterfaceC844280WxT> categories;
    public final Course course;
    public final AnchorInfo currentAnchorInfo;
    public final LessonCategoryState currentCategory;
    public final LessonState currentLesson;
    public final String epStudentUidStr;
    public final Boolean isTrialMode;
    public final boolean isUserBanned;
    public final OrientationType orientationType;

    public final ClassroomPageState copy(Course course, List<? extends InterfaceC844280WxT> allLessons, LessonCategoryState lessonCategoryState, List<? extends InterfaceC844280WxT> categories, LessonState lessonState, AnchorInfo anchorInfo, OrientationType orientationType, Boolean bool, String str, boolean z) {
        Intrinsics.checkNotNullParameter(allLessons, "allLessons");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        return new ClassroomPageState(course, allLessons, lessonCategoryState, categories, lessonState, anchorInfo, orientationType, bool, str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassroomPageState)) {
            return false;
        }
        ClassroomPageState classroomPageState = (ClassroomPageState) obj;
        return Intrinsics.areEqual(this.course, classroomPageState.course) && Intrinsics.areEqual(this.allLessons, classroomPageState.allLessons) && Intrinsics.areEqual(this.currentCategory, classroomPageState.currentCategory) && Intrinsics.areEqual(this.categories, classroomPageState.categories) && Intrinsics.areEqual(this.currentLesson, classroomPageState.currentLesson) && Intrinsics.areEqual(this.currentAnchorInfo, classroomPageState.currentAnchorInfo) && this.orientationType == classroomPageState.orientationType && Intrinsics.areEqual(this.isTrialMode, classroomPageState.isTrialMode) && Intrinsics.areEqual(this.epStudentUidStr, classroomPageState.epStudentUidStr) && this.isUserBanned == classroomPageState.isUserBanned;
    }

    public int hashCode() {
        Course course = this.course;
        int iHashCode = (((course == null ? 0 : course.hashCode()) * 31) + this.allLessons.hashCode()) * 31;
        LessonCategoryState lessonCategoryState = this.currentCategory;
        int iHashCode2 = (((iHashCode + (lessonCategoryState == null ? 0 : lessonCategoryState.hashCode())) * 31) + this.categories.hashCode()) * 31;
        LessonState lessonState = this.currentLesson;
        int iHashCode3 = (iHashCode2 + (lessonState == null ? 0 : lessonState.hashCode())) * 31;
        AnchorInfo anchorInfo = this.currentAnchorInfo;
        int iHashCode4 = (((iHashCode3 + (anchorInfo == null ? 0 : anchorInfo.hashCode())) * 31) + this.orientationType.hashCode()) * 31;
        Boolean bool = this.isTrialMode;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.epStudentUidStr;
        return ((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31) + (this.isUserBanned ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClassroomPageState(course=");
        sb.append(this.course);
        sb.append(", allLessons=");
        sb.append(this.allLessons);
        sb.append(", currentCategory=");
        sb.append(this.currentCategory);
        sb.append(", categories=");
        sb.append(this.categories);
        sb.append(", currentLesson=");
        sb.append(this.currentLesson);
        sb.append(", currentAnchorInfo=");
        sb.append(this.currentAnchorInfo);
        sb.append(", orientationType=");
        sb.append(this.orientationType);
        sb.append(", isTrialMode=");
        sb.append(this.isTrialMode);
        sb.append(", epStudentUidStr=");
        sb.append(this.epStudentUidStr);
        sb.append(", isUserBanned=");
        sb.append(this.isUserBanned);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<InterfaceC844280WxT> getAllLessons() {
        return this.allLessons;
    }

    public final List<InterfaceC844280WxT> getCategories() {
        return this.categories;
    }

    public final Course getCourse() {
        return this.course;
    }

    public final AnchorInfo getCurrentAnchorInfo() {
        return this.currentAnchorInfo;
    }

    public final LessonCategoryState getCurrentCategory() {
        return this.currentCategory;
    }

    public final LessonState getCurrentLesson() {
        return this.currentLesson;
    }

    public final String getEpStudentUidStr() {
        return this.epStudentUidStr;
    }

    public final OrientationType getOrientationType() {
        return this.orientationType;
    }

    public final Boolean isTrialMode() {
        return this.isTrialMode;
    }

    public final boolean isUserBanned() {
        return this.isUserBanned;
    }

    public ClassroomPageState() {
        this(null, CollectionsKt__CollectionsKt.emptyList(), null, CollectionsKt__CollectionsKt.emptyList(), null, null, OrientationType.HALF_SCREEN, null, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClassroomPageState(Course course, List<? extends InterfaceC844280WxT> allLessons, LessonCategoryState lessonCategoryState, List<? extends InterfaceC844280WxT> categories, LessonState lessonState, AnchorInfo anchorInfo, OrientationType orientationType, Boolean bool, String str, boolean z) {
        Intrinsics.checkNotNullParameter(allLessons, "allLessons");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        this.course = course;
        this.allLessons = allLessons;
        this.currentCategory = lessonCategoryState;
        this.categories = categories;
        this.currentLesson = lessonState;
        this.currentAnchorInfo = anchorInfo;
        this.orientationType = orientationType;
        this.isTrialMode = bool;
        this.epStudentUidStr = str;
        this.isUserBanned = z;
    }
}
