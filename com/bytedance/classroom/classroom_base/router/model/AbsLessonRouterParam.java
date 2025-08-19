package com.bytedance.classroom.classroom_base.router.model;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam;
import com.bytedance.classroom.classroom_base.tools.constant.ClassroomConstants$Router$Params$PopupCardType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class AbsLessonRouterParam extends AbsClassroomRouterParam {
    public final String action;
    public final long authorId;
    public final long categoryId;
    public final long courseId;
    public final boolean enterFromClass;
    public final long lessonId;
    public final int popupCard;
    public final String sourcePage;

    public final String getAction() {
        return this.action;
    }

    public final long getAuthorId() {
        return this.authorId;
    }

    public final long getCategoryId() {
        return this.categoryId;
    }

    public final long getCourseId() {
        return this.courseId;
    }

    public final boolean getEnterFromClass() {
        return this.enterFromClass;
    }

    public final long getLessonId() {
        return this.lessonId;
    }

    public final int getPopupCard() {
        return this.popupCard;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    @Override // com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam
    public boolean checkValid() {
        if (this.courseId > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam
    public void appendBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putLong("course_id", this.courseId);
        bundle.putLong("author_id", this.authorId);
        bundle.putLong("anchor_lesson_id", this.lessonId);
        bundle.putLong("unit_id", this.categoryId);
        bundle.putString("action", this.action);
        bundle.putBoolean("enter_from_class", this.enterFromClass);
        bundle.putString("source_page", this.sourcePage);
        bundle.putInt("popup_card", this.popupCard);
    }

    public AbsLessonRouterParam(Intent intent) {
        long longExtra;
        long longExtra2;
        long longExtra3;
        int value;
        String stringExtra;
        String stringExtra2;
        super(intent);
        if (intent != null) {
            longExtra = intent.getLongExtra("course_id", -1L);
        } else {
            longExtra = -1;
        }
        this.courseId = longExtra;
        if (intent != null) {
            longExtra2 = intent.getLongExtra("author_id", -1L);
        } else {
            longExtra2 = -1;
        }
        this.authorId = longExtra2;
        if (intent != null) {
            longExtra3 = intent.getLongExtra("anchor_lesson_id", -1L);
        } else {
            longExtra3 = -1;
        }
        this.lessonId = longExtra3;
        this.categoryId = intent != null ? intent.getLongExtra("unit_id", -1L) : -1L;
        String str = "";
        this.action = (intent == null || (stringExtra2 = intent.getStringExtra("action")) == null) ? "" : stringExtra2;
        this.enterFromClass = intent != null ? intent.getBooleanExtra("enter_from_class", false) : false;
        if (intent != null && (stringExtra = intent.getStringExtra("source_page")) != null) {
            str = stringExtra;
        }
        this.sourcePage = str;
        if (intent != null) {
            value = intent.getIntExtra("popup_card", ClassroomConstants$Router$Params$PopupCardType.UNKNOWN.getValue());
        } else {
            value = ClassroomConstants$Router$Params$PopupCardType.UNKNOWN.getValue();
        }
        this.popupCard = value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsLessonRouterParam(long j, long j2, long j3, long j4, String action, boolean z, String sourcePage, int i) {
        super(null);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        this.courseId = j;
        this.authorId = j2;
        this.lessonId = j3;
        this.categoryId = j4;
        this.action = action;
        this.enterFromClass = z;
        this.sourcePage = sourcePage;
        this.popupCard = i;
    }
}
