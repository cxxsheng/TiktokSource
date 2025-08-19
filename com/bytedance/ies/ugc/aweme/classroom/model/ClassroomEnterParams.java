package com.bytedance.ies.ugc.aweme.classroom.model;

import X.C844080Wx9;
import com.bytedance.ies.ugc.aweme.classroom.datasource.AnchorInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ClassroomEnterParams implements QModel, Serializable {
    public String action;
    public Long authorId;
    public Long categoryId;
    public Long courseId;
    public Integer courseType;
    public AnchorInfo enterAnchorInfo;
    public Boolean enterFromClass;
    public Long lessonId;
    public int popupCardType;
    public String sourcePage = "";
    public Long teacherId;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 0;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ClassroomEnterAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ClassroomEnterAction[] $VALUES;
        public static final ClassroomEnterAction OPEN_ALL_NOTE;
        public static final ClassroomEnterAction OPEN_LESSON_PAGE;
        public static final ClassroomEnterAction OPEN_MY_NOTE;
        public static final ClassroomEnterAction OPEN_NOTE_EDIT;
        public final String value;

        public static EnumEntries<ClassroomEnterAction> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ClassroomEnterAction[] values() {
            return (ClassroomEnterAction[]) $VALUES.clone();
        }

        static {
            ClassroomEnterAction classroomEnterAction = new ClassroomEnterAction("OPEN_LESSON_PAGE", 0, "open_category");
            OPEN_LESSON_PAGE = classroomEnterAction;
            ClassroomEnterAction classroomEnterAction2 = new ClassroomEnterAction("OPEN_NOTE_EDIT", 1, "open_note_edit");
            OPEN_NOTE_EDIT = classroomEnterAction2;
            ClassroomEnterAction classroomEnterAction3 = new ClassroomEnterAction("OPEN_ALL_NOTE", 2, "open_all_note");
            OPEN_ALL_NOTE = classroomEnterAction3;
            ClassroomEnterAction classroomEnterAction4 = new ClassroomEnterAction("OPEN_MY_NOTE", 3, "open_my_note");
            OPEN_MY_NOTE = classroomEnterAction4;
            ClassroomEnterAction[] classroomEnterActionArr = {classroomEnterAction, classroomEnterAction2, classroomEnterAction3, classroomEnterAction4};
            $VALUES = classroomEnterActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(classroomEnterActionArr);
        }

        public static ClassroomEnterAction valueOf(String str) {
            return (ClassroomEnterAction) Enum.valueOf(ClassroomEnterAction.class, str);
        }

        public ClassroomEnterAction(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public final String getAction() {
        return this.action;
    }

    public final Long getAuthorId() {
        return this.authorId;
    }

    public final Long getCategoryId() {
        return this.categoryId;
    }

    public final Long getCourseId() {
        return this.courseId;
    }

    public final Integer getCourseType() {
        return this.courseType;
    }

    public final Boolean getEnterFromClass() {
        return this.enterFromClass;
    }

    public final Long getLessonId() {
        return this.lessonId;
    }

    public final int getPopupCardType() {
        return this.popupCardType;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final Long getTeacherId() {
        return this.teacherId;
    }

    public final AnchorInfo enterAnchorInfo$aweme_classroom_release() {
        AnchorInfo anchorInfoCopy;
        AnchorInfo anchorInfo = this.enterAnchorInfo;
        if (anchorInfo != null) {
            return anchorInfo;
        }
        Long l = this.lessonId;
        Long l2 = this.categoryId;
        if (l2 != null && l2.longValue() > 0) {
            anchorInfoCopy = new AnchorInfo(l2, null, 1);
        } else {
            anchorInfoCopy = null;
        }
        if (l != null && l.longValue() > 0) {
            if (anchorInfoCopy == null) {
                anchorInfoCopy = new AnchorInfo(null, null, 0);
            }
            anchorInfoCopy = anchorInfoCopy.copy(anchorInfoCopy.anchorCategoryId, l, 2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("路由传入锚点课时信息为 anchorCategoryId ");
        sb.append(l2);
        sb.append("  anchorLessonId ");
        sb.append(l);
        sb.append(" result ");
        sb.append(anchorInfoCopy);
        C844080Wx9.LIZ("Classroom", StringBuilderCache.release(sb));
        this.enterAnchorInfo = anchorInfoCopy;
        return anchorInfoCopy;
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setAuthorId(Long l) {
        this.authorId = l;
    }

    public final void setCategoryId(Long l) {
        this.categoryId = l;
    }

    public final void setCourseId(Long l) {
        this.courseId = l;
    }

    public final void setCourseType(Integer num) {
        this.courseType = num;
    }

    public final void setEnterFromClass(Boolean bool) {
        this.enterFromClass = bool;
    }

    public final void setLessonId(Long l) {
        this.lessonId = l;
    }

    public final void setPopupCardType(int i) {
        this.popupCardType = i;
    }

    public final void setTeacherId(Long l) {
        this.teacherId = l;
    }

    public final void setSourcePage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sourcePage = str;
    }
}
