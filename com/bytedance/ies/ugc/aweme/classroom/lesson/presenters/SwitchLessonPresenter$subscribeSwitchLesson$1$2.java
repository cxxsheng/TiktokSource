package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.SwitchLessonPresenter$subscribeSwitchLesson$1$2", f = "SwitchLessonPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SwitchLessonPresenter$subscribeSwitchLesson$1$2 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SwitchLessonPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchLessonPresenter$subscribeSwitchLesson$1$2(SwitchLessonPresenter switchLessonPresenter, Continuation<? super SwitchLessonPresenter$subscribeSwitchLesson$1$2> continuation) {
        super(2, continuation);
        this.this$0 = switchLessonPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SwitchLessonPresenter$subscribeSwitchLesson$1$2 switchLessonPresenter$subscribeSwitchLesson$1$2 = new SwitchLessonPresenter$subscribeSwitchLesson$1$2(this.this$0, continuation);
        switchLessonPresenter$subscribeSwitchLesson$1$2.L$0 = obj;
        return switchLessonPresenter$subscribeSwitchLesson$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SwitchLesson switchLesson, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(switchLesson, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ff  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r39) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.SwitchLessonPresenter$subscribeSwitchLesson$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
