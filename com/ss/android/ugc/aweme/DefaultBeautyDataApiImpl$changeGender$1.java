package com.ss.android.ugc.aweme;

import X.C698360RKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.DefaultBeautyDataApiImpl$changeGender$1", f = "DefaultBeautyDataApiImpl.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class DefaultBeautyDataApiImpl$changeGender$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DefaultBeautyDataApiImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultBeautyDataApiImpl$changeGender$1(DefaultBeautyDataApiImpl defaultBeautyDataApiImpl, Continuation<? super DefaultBeautyDataApiImpl$changeGender$1> continuation) {
        super(2, continuation);
        this.this$0 = defaultBeautyDataApiImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultBeautyDataApiImpl$changeGender$1(this.this$0, continuation);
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
            C698360RKt c698360RKtLIZ = this.this$0.LIZ.LIZ();
            if (c698360RKtLIZ.LIZ.isEmpty()) {
                return Unit.INSTANCE;
            }
            this.this$0.LIZIZ.h0(c698360RKtLIZ);
            this.this$0.LIZ(c698360RKtLIZ);
            CKBeautyContextImpl cKBeautyContextImpl = this.this$0.LIZ;
            this.label = 1;
            if (cKBeautyContextImpl.LIZJ(c698360RKtLIZ, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
