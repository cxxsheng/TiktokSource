package com.bytedance.classroom.classroom_base.router.model;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.classroom.classroom_base.router.annotation.TargetFragment;
import com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam;
import kotlin.jvm.internal.Intrinsics;

@TargetFragment(name = "com.bytedance.ies.ugc.aweme.classroom.homework.fragment.PaperEditFragment")
/* loaded from: classes14.dex */
public final class PaperEditRouterParam extends AbsClassroomRouterParam {
    public final String authorId;
    public final String courseId;
    public final String courseName;
    public final long itemId;
    public final long paperId;

    @Override // com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam
    public void appendBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getCourseId() {
        return this.courseId;
    }

    public final String getCourseName() {
        return this.courseName;
    }

    public final long getItemId() {
        return this.itemId;
    }

    public final long getPaperId() {
        return this.paperId;
    }

    @Override // com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam
    public boolean checkValid() {
        if (this.paperId > 0 && this.itemId > 0) {
            return true;
        }
        return false;
    }

    public PaperEditRouterParam(Intent intent) {
        String stringExtra;
        String stringExtra2;
        long longExtra;
        super(intent);
        if (intent != null) {
            stringExtra = intent.getStringExtra("course_id");
        } else {
            stringExtra = null;
        }
        this.courseId = stringExtra;
        if (intent != null) {
            stringExtra2 = intent.getStringExtra("author_id");
        } else {
            stringExtra2 = null;
        }
        this.authorId = stringExtra2;
        this.courseName = intent != null ? intent.getStringExtra("course_name") : null;
        if (intent != null) {
            longExtra = intent.getLongExtra("paper_id", 0L);
        } else {
            longExtra = 0;
        }
        this.paperId = longExtra;
        this.itemId = intent != null ? intent.getLongExtra("item_id", 0L) : 0L;
    }
}
