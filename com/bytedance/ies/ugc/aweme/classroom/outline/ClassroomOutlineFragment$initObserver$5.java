package com.bytedance.ies.ugc.aweme.classroom.outline;

import X.C844430Wxi;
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

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$5", f = "ClassroomOutlineFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomOutlineFragment$initObserver$5 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ ClassroomOutlineFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomOutlineFragment$initObserver$5(ClassroomOutlineFragment classroomOutlineFragment, Continuation<? super ClassroomOutlineFragment$initObserver$5> continuation) {
        super(2, continuation);
        this.this$0 = classroomOutlineFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClassroomOutlineFragment$initObserver$5 classroomOutlineFragment$initObserver$5 = new ClassroomOutlineFragment$initObserver$5(this.this$0, continuation);
        classroomOutlineFragment$initObserver$5.Z$0 = ((Boolean) obj).booleanValue();
        return classroomOutlineFragment$initObserver$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.Z$0) {
                return Unit.INSTANCE;
            }
            if (this.this$0.AV().hl1().getRecommendListLoadState() != LoadState.Success) {
                C844430Wxi c844430WxiAV = this.this$0.AV();
                LoadState loadState = LoadState.Loading;
                c844430WxiAV.getClass();
                Intrinsics.checkNotNullParameter(loadState, "loadState");
                c844430WxiAV.il1(new ALambdaS904S0100000_20(loadState, 80));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
