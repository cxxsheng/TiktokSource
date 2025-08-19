package com.bytedance.ies.ugc.aweme.classroom.datasource;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseDataSource", f = "ClassroomCourseDataSource.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "queryCourseInfo", n = {"event"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class ClassroomCourseDataSource$queryCourseInfo$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ClassroomCourseDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomCourseDataSource$queryCourseInfo$1(ClassroomCourseDataSource classroomCourseDataSource, Continuation<? super ClassroomCourseDataSource$queryCourseInfo$1> continuation) {
        super(continuation);
        this.this$0 = classroomCourseDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(0L, false, null, null, this);
    }
}
