package com.bytedance.ies.ugc.aweme.cube;

import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.cube.CubeDelegateManager$startPreloadV2$1$3$1", f = "CubeDelegateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CubeDelegateManager$startPreloadV2$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CubeConfig $config;
    public final /* synthetic */ Ref.ObjectRef<Throwable> $error;
    public final /* synthetic */ Function2<CubeConfig, Throwable, Unit> $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CubeDelegateManager$startPreloadV2$1$3$1(Function2<? super CubeConfig, ? super Throwable, Unit> function2, CubeConfig cubeConfig, Ref.ObjectRef<Throwable> objectRef, Continuation<? super CubeDelegateManager$startPreloadV2$1$3$1> continuation) {
        super(2, continuation);
        this.$it = function2;
        this.$config = cubeConfig;
        this.$error = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CubeDelegateManager$startPreloadV2$1$3$1(this.$it, this.$config, this.$error, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$it.invoke(this.$config, this.$error.element);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
