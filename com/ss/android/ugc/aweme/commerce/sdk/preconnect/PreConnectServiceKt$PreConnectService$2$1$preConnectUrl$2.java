package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.InterfaceC415660GBl;
import X.InterfaceC415770GBw;
import androidx.lifecycle.LifecycleOwner;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2$1$preConnectUrl$2", f = "PreConnectService.kt", i = {}, l = {428}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PreConnectServiceKt$PreConnectService$2$1$preConnectUrl$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC415770GBw $controller;
    public final /* synthetic */ IPreConnectModel.LaunchType $launchType;
    public final /* synthetic */ LifecycleOwner $owner;
    public int label;
    public final /* synthetic */ PreConnectServiceKt$PreConnectService$2.AnonymousClass1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectServiceKt$PreConnectService$2$1$preConnectUrl$2(PreConnectServiceKt$PreConnectService$2.AnonymousClass1 anonymousClass1, LifecycleOwner lifecycleOwner, IPreConnectModel.LaunchType launchType, InterfaceC415770GBw interfaceC415770GBw, Continuation<? super PreConnectServiceKt$PreConnectService$2$1$preConnectUrl$2> continuation) {
        super(2, continuation);
        this.this$0 = anonymousClass1;
        this.$owner = lifecycleOwner;
        this.$launchType = launchType;
        this.$controller = interfaceC415770GBw;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreConnectServiceKt$PreConnectService$2$1$preConnectUrl$2(this.this$0, this.$owner, this.$launchType, this.$controller, continuation);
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
        ((InterfaceC415660GBl) obj).LIZ(this.$owner, this.$launchType, this.$controller);
        return Unit.INSTANCE;
    }
}
