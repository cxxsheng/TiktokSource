package com.bytedance.ies.ugc.aweme.classroom.outline;

import X.AbstractC844450Wxk;
import X.AbstractC844520Wxr;
import X.C844430Wxi;
import X.C844460Wxl;
import X.C844470Wxm;
import X.C844480Wxn;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$2$2", f = "ClassroomOutlineFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomOutlineFragment$initObserver$2$2 extends SuspendLambda implements Function2<AbstractC844450Wxk, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ClassroomOutlineFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomOutlineFragment$initObserver$2$2(ClassroomOutlineFragment classroomOutlineFragment, Continuation<? super ClassroomOutlineFragment$initObserver$2$2> continuation) {
        super(2, continuation);
        this.this$0 = classroomOutlineFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClassroomOutlineFragment$initObserver$2$2 classroomOutlineFragment$initObserver$2$2 = new ClassroomOutlineFragment$initObserver$2$2(this.this$0, continuation);
        classroomOutlineFragment$initObserver$2$2.L$0 = obj;
        return classroomOutlineFragment$initObserver$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC844450Wxk abstractC844450Wxk, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC844450Wxk, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LoadState loadState;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC844450Wxk abstractC844450Wxk = (AbstractC844450Wxk) this.L$0;
            if (!(abstractC844450Wxk instanceof C844480Wxn) && !(abstractC844450Wxk instanceof C844460Wxl)) {
                if (abstractC844450Wxk instanceof C844470Wxm) {
                    loadState = LoadState.Error;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                loadState = LoadState.Success;
            }
            C844430Wxi c844430WxiAV = this.this$0.AV();
            AbstractC844520Wxr requestSourceType = abstractC844450Wxk.LIZ;
            c844430WxiAV.getClass();
            Intrinsics.checkNotNullParameter(loadState, "loadState");
            Intrinsics.checkNotNullParameter(requestSourceType, "requestSourceType");
            c844430WxiAV.il1(new ALambdaS493S0200000_20(loadState, requestSourceType, 32));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
