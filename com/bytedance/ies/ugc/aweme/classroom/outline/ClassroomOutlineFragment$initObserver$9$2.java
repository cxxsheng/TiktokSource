package com.bytedance.ies.ugc.aweme.classroom.outline;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$9$2", f = "ClassroomOutlineFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomOutlineFragment$initObserver$9$2 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ClassroomOutlineFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomOutlineFragment$initObserver$9$2(ClassroomOutlineFragment classroomOutlineFragment, Continuation<? super ClassroomOutlineFragment$initObserver$9$2> continuation) {
        super(2, continuation);
        this.this$0 = classroomOutlineFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClassroomOutlineFragment$initObserver$9$2 classroomOutlineFragment$initObserver$9$2 = new ClassroomOutlineFragment$initObserver$9$2(this.this$0, continuation);
        classroomOutlineFragment$initObserver$9$2.L$0 = obj;
        return classroomOutlineFragment$initObserver$9$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SwitchLesson switchLesson, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(switchLesson, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SwitchLesson switchLesson = (SwitchLesson) this.L$0;
            if (Intrinsics.areEqual(((ClassroomPageState) ((BaseStateViewModel) this.this$0.n.getValue()).hl1()).isTrialMode(), Boxing.boxBoolean(true))) {
                return Unit.INSTANCE;
            }
            this.this$0.CV(switchLesson.getNextLesson());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
