package com.bytedance.android.shopping.abscontainer.commonbiz.module;

import X.C355770DqO;
import X.C355810DqS;
import X.C356480DrX;
import X.InterfaceC354840Dot;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.commonbiz.module.ElevatorGuideModule$calculateVisibility$3$1", f = "ElevatorGuideModule.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class ElevatorGuideModule$calculateVisibility$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $it;
    public int label;
    public final /* synthetic */ ElevatorGuideModule<InterfaceC354840Dot, C355810DqS> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElevatorGuideModule$calculateVisibility$3$1(long j, ElevatorGuideModule<InterfaceC354840Dot, C355810DqS> elevatorGuideModule, Continuation<? super ElevatorGuideModule$calculateVisibility$3$1> continuation) {
        super(2, continuation);
        this.$it = j;
        this.this$0 = elevatorGuideModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ElevatorGuideModule$calculateVisibility$3$1(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            long j = this.$it;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C355770DqO c355770DqO = this.this$0.LIZLLL;
        if (c355770DqO != null) {
            c355770DqO.LIZIZ(new C356480DrX(false));
        }
        this.this$0.LIZJ = false;
        return Unit.INSTANCE;
    }
}
