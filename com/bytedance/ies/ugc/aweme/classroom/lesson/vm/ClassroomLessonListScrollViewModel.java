package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import X.AbstractC374180Eez;
import kotlin.jvm.internal.ALambdaS69S2100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes14.dex */
public final class ClassroomLessonListScrollViewModel extends AbstractC374180Eez<ScrollToLesson> {
    public final MutableSharedFlow<ScrollToLesson> b = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);

    @Override // X.AbstractC374180Eez
    public final MutableSharedFlow<ScrollToLesson> Yk1() {
        return this.b;
    }

    public final void gl1(String anchorId, String triggerId, ScrollTarget targetState) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        el1(new ALambdaS69S2100000_20(anchorId, triggerId, targetState, 0));
    }
}
