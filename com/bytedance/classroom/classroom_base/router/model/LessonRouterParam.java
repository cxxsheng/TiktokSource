package com.bytedance.classroom.classroom_base.router.model;

import android.content.Intent;
import com.bytedance.classroom.classroom_base.router.annotation.TargetFragment;
import kotlin.jvm.internal.Intrinsics;

@TargetFragment(name = "com.bytedance.ies.ugc.aweme.classroom.course.video.VideoCourseFragment")
/* loaded from: classes14.dex */
public class LessonRouterParam extends AbsLessonRouterParam {
    public LessonRouterParam(Intent intent) {
        super(intent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonRouterParam(long j, long j2, long j3, long j4, String action, boolean z, String sourcePage, int i) {
        super(j, j2, j3, j4, action, z, sourcePage, i);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
    }
}
