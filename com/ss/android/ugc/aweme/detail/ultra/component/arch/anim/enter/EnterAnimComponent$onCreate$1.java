package com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.enter;

import com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.enter.EnterAnimComponent$onCreate$1", f = "EnterAnimComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class EnterAnimComponent$onCreate$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ EnterAnimComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterAnimComponent$onCreate$1(EnterAnimComponent enterAnimComponent, Continuation<? super EnterAnimComponent$onCreate$1> continuation) {
        super(2, continuation);
        this.this$0 = enterAnimComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EnterAnimComponent$onCreate$1 enterAnimComponent$onCreate$1 = new EnterAnimComponent$onCreate$1(this.this$0, continuation);
        enterAnimComponent$onCreate$1.Z$0 = ((Boolean) obj).booleanValue();
        return enterAnimComponent$onCreate$1;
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
            if (this.Z$0) {
                ((ViewPagerFragmentComponent) this.this$0.LJIILL().XR0(Reflection.getOrCreateKotlinClass(ViewPagerFragmentComponent.class))).LJJ();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
