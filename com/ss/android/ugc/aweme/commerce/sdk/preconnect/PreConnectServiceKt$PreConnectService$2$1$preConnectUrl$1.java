package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.InterfaceC415660GBl;
import com.bytedance.android.shopping.api.preconnect.IPreConnectModel;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2$1$preConnectUrl$1", f = "PreConnectService.kt", i = {}, l = {422}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PreConnectServiceKt$PreConnectService$2$1$preConnectUrl$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ IPreConnectModel.LaunchType $launchType;
    public int label;
    public final /* synthetic */ PreConnectServiceKt$PreConnectService$2.AnonymousClass1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectServiceKt$PreConnectService$2$1$preConnectUrl$1(PreConnectServiceKt$PreConnectService$2.AnonymousClass1 anonymousClass1, long j, IPreConnectModel.LaunchType launchType, Continuation<? super PreConnectServiceKt$PreConnectService$2$1$preConnectUrl$1> continuation) {
        super(2, continuation);
        this.this$0 = anonymousClass1;
        this.$duration = j;
        this.$launchType = launchType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreConnectServiceKt$PreConnectService$2$1$preConnectUrl$1(this.this$0, this.$duration, this.$launchType, continuation);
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
            PreConnectServiceKt$PreConnectService$2.AnonymousClass1 anonymousClass1 = this.this$0;
            this.label = 1;
            obj = anonymousClass1.LIZJ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ((InterfaceC415660GBl) obj).LIZIZ(this.$duration, this.$launchType);
        return Unit.INSTANCE;
    }
}
