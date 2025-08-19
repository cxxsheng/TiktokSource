package com.bytedance.ies.ugc.aweme.classroom.datasource;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource", f = "ClassroomEzLessonListPagingSource.kt", i = {0, 0}, l = {94}, m = "commonHandleResponse", n = {"response", "lessonList"}, s = {"L$0", "L$1"})
/* loaded from: classes14.dex */
public final class ClassroomEzLessonListPagingSource$commonHandleResponse$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ClassroomEzLessonListPagingSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomEzLessonListPagingSource$commonHandleResponse$1(ClassroomEzLessonListPagingSource classroomEzLessonListPagingSource, Continuation<? super ClassroomEzLessonListPagingSource$commonHandleResponse$1> continuation) {
        super(continuation);
        this.this$0 = classroomEzLessonListPagingSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
