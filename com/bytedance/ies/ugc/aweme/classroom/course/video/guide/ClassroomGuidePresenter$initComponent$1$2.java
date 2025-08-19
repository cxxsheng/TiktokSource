package com.bytedance.ies.ugc.aweme.classroom.course.video.guide;

import X.AbstractC844450Wxk;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.guide.ClassroomGuidePresenter$initComponent$1$2", f = "ClassroomGuidePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomGuidePresenter$initComponent$1$2 extends SuspendLambda implements Function2<AbstractC844450Wxk, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ClassroomGuidePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomGuidePresenter$initComponent$1$2(ClassroomGuidePresenter classroomGuidePresenter, Continuation<? super ClassroomGuidePresenter$initComponent$1$2> continuation) {
        super(2, continuation);
        this.this$0 = classroomGuidePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClassroomGuidePresenter$initComponent$1$2 classroomGuidePresenter$initComponent$1$2 = new ClassroomGuidePresenter$initComponent$1$2(this.this$0, continuation);
        classroomGuidePresenter$initComponent$1$2.L$0 = obj;
        return classroomGuidePresenter$initComponent$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC844450Wxk abstractC844450Wxk, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC844450Wxk, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.course.video.guide.ClassroomGuidePresenter$initComponent$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
