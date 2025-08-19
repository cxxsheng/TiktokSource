package com.bytedance.ies.ugc.aweme.classroom.course;

import X.C843610WwO;
import X.C845180Wyv;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.PlayerLayerVisibilityDispatcherVM;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomPreloadViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import kotlin.jvm.internal.ALambdaS41S0310000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ClassroomVideoManagerExtension extends C843610WwO {
    public final PlayerLayerVisibilityDispatcherVM LIZLLL;
    public final ClassroomLessonOperationViewModel LJ;

    public final void LJ(SwitchLessonType type, LessonState lessonState, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (lessonState != null) {
            this.LJ.el1(new ALambdaS41S0310000_20(type, this, lessonState, z, 2));
            return;
        }
        PlayerLayerVisibilityDispatcherVM playerLayerVisibilityDispatcherVM = this.LIZLLL;
        if (playerLayerVisibilityDispatcherVM == null) {
            return;
        }
        playerLayerVisibilityDispatcherVM.jl1(Intrinsics.areEqual(this.LIZ.hl1().isTrialMode(), Boolean.TRUE), this.LIZ.hl1().getCurrentLesson());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomVideoManagerExtension(PlayerLayerVisibilityDispatcherVM playerLayerVisibilityDispatcherVM, ClassroomLessonOperationViewModel operationViewModel, C845180Wyv pageViewModel, ClassroomPreloadViewModel preloadViewModel, ClassroomMonitor$Value$CourseType courseType) {
        super(pageViewModel, preloadViewModel, courseType);
        Intrinsics.checkNotNullParameter(operationViewModel, "operationViewModel");
        Intrinsics.checkNotNullParameter(pageViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(preloadViewModel, "preloadViewModel");
        Intrinsics.checkNotNullParameter(courseType, "courseType");
        this.LIZLLL = playerLayerVisibilityDispatcherVM;
        this.LJ = operationViewModel;
    }
}
