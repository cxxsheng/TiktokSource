package com.bytedance.ies.ugc.aweme.classroom.outline;

import X.C383960Eul;
import X.C844430Wxi;
import X.InterfaceC780500Ucn;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$4", f = "ClassroomOutlineFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomOutlineFragment$initObserver$4 extends SuspendLambda implements Function2<C383960Eul<InterfaceC780500Ucn>, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ClassroomOutlineFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomOutlineFragment$initObserver$4(ClassroomOutlineFragment classroomOutlineFragment, Continuation<? super ClassroomOutlineFragment$initObserver$4> continuation) {
        super(2, continuation);
        this.this$0 = classroomOutlineFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClassroomOutlineFragment$initObserver$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C383960Eul<InterfaceC780500Ucn> c383960Eul, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c383960Eul, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.AV().hl1().getRecommendListLoadState() != LoadState.Success) {
                C844430Wxi c844430WxiAV = this.this$0.AV();
                LoadState loadState = LoadState.Error;
                c844430WxiAV.getClass();
                Intrinsics.checkNotNullParameter(loadState, "loadState");
                c844430WxiAV.il1(new ALambdaS904S0100000_20(loadState, 80));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
