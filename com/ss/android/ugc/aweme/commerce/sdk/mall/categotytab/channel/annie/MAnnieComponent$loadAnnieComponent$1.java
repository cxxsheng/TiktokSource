package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.annie;

import X.C0N99;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.annie.MAnnieComponent$loadAnnieComponent$1", f = "MAnnieComponent.kt", i = {}, l = {283}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class MAnnieComponent$loadAnnieComponent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MAnnieComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MAnnieComponent$loadAnnieComponent$1(MAnnieComponent mAnnieComponent, Continuation<? super MAnnieComponent$loadAnnieComponent$1> continuation) {
        super(2, continuation);
        this.this$0 = mAnnieComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MAnnieComponent$loadAnnieComponent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            this.label = 1;
            if (DelayKt.delay(30000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MAnnieComponent mAnnieComponent = this.this$0;
        if (!mAnnieComponent.p) {
            ((C0N99) mAnnieComponent.LIZLLL()).LIZLLL.setValue("error");
        }
        return Unit.INSTANCE;
    }
}
