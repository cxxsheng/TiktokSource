package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import X.C0LS6;
import X.InterfaceC373960Eed;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LessonOperationState implements InterfaceC373960Eed, Serializable {
    public final ChangeVideoHeight changeVideoHeight;
    public final OpenCategory openCategory;
    public final OpenLessonPage openLessonPage;
    public final FilterCategory selectCategory;
    public final SwitchLesson switchLesson;
    public final C0LS6 updatePlayerRender;

    public final LessonOperationState copy(SwitchLesson switchLesson, OpenCategory openCategory, OpenLessonPage openLessonPage, FilterCategory filterCategory, ChangeVideoHeight changeVideoHeight, C0LS6 c0ls6) {
        return new LessonOperationState(switchLesson, openCategory, openLessonPage, filterCategory, changeVideoHeight, c0ls6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LessonOperationState)) {
            return false;
        }
        LessonOperationState lessonOperationState = (LessonOperationState) obj;
        return Intrinsics.areEqual(this.switchLesson, lessonOperationState.switchLesson) && Intrinsics.areEqual(this.openCategory, lessonOperationState.openCategory) && Intrinsics.areEqual(this.openLessonPage, lessonOperationState.openLessonPage) && Intrinsics.areEqual(this.selectCategory, lessonOperationState.selectCategory) && Intrinsics.areEqual(this.changeVideoHeight, lessonOperationState.changeVideoHeight) && Intrinsics.areEqual(this.updatePlayerRender, lessonOperationState.updatePlayerRender);
    }

    public int hashCode() {
        SwitchLesson switchLesson = this.switchLesson;
        int iHashCode = (switchLesson == null ? 0 : switchLesson.hashCode()) * 31;
        OpenCategory openCategory = this.openCategory;
        int iHashCode2 = (iHashCode + (openCategory == null ? 0 : openCategory.hashCode())) * 31;
        OpenLessonPage openLessonPage = this.openLessonPage;
        int iHashCode3 = (iHashCode2 + (openLessonPage == null ? 0 : openLessonPage.hashCode())) * 31;
        FilterCategory filterCategory = this.selectCategory;
        int iHashCode4 = (iHashCode3 + (filterCategory == null ? 0 : filterCategory.hashCode())) * 31;
        ChangeVideoHeight changeVideoHeight = this.changeVideoHeight;
        int iHashCode5 = (iHashCode4 + (changeVideoHeight == null ? 0 : changeVideoHeight.hashCode())) * 31;
        C0LS6 c0ls6 = this.updatePlayerRender;
        return iHashCode5 + (c0ls6 != null ? c0ls6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LessonOperationState(switchLesson=");
        sb.append(this.switchLesson);
        sb.append(", openCategory=");
        sb.append(this.openCategory);
        sb.append(", openLessonPage=");
        sb.append(this.openLessonPage);
        sb.append(", selectCategory=");
        sb.append(this.selectCategory);
        sb.append(", changeVideoHeight=");
        sb.append(this.changeVideoHeight);
        sb.append(", updatePlayerRender=");
        sb.append(this.updatePlayerRender);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ChangeVideoHeight getChangeVideoHeight() {
        return this.changeVideoHeight;
    }

    public final OpenCategory getOpenCategory() {
        return this.openCategory;
    }

    public final OpenLessonPage getOpenLessonPage() {
        return this.openLessonPage;
    }

    public final FilterCategory getSelectCategory() {
        return this.selectCategory;
    }

    public final SwitchLesson getSwitchLesson() {
        return this.switchLesson;
    }

    public final C0LS6 getUpdatePlayerRender() {
        return this.updatePlayerRender;
    }

    public LessonOperationState() {
        this(null, null, null, null, null, null);
    }

    public LessonOperationState(SwitchLesson switchLesson, OpenCategory openCategory, OpenLessonPage openLessonPage, FilterCategory filterCategory, ChangeVideoHeight changeVideoHeight, C0LS6 c0ls6) {
        this.switchLesson = switchLesson;
        this.openCategory = openCategory;
        this.openLessonPage = openLessonPage;
        this.selectCategory = filterCategory;
        this.changeVideoHeight = changeVideoHeight;
        this.updatePlayerRender = c0ls6;
    }
}
