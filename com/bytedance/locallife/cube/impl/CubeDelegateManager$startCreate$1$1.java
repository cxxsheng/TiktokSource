package com.bytedance.locallife.cube.impl;

import X.C527070Kf0;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.cube.impl.CubeDelegateManager$startCreate$1$1", f = "CubeDelegateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CubeDelegateManager$startCreate$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CubeConfig $config;
    public final /* synthetic */ int $key;
    public final /* synthetic */ Function1<Throwable, Unit> $onCompletion;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CubeDelegateManager$startCreate$1$1(int i, CubeConfig cubeConfig, Function1<? super Throwable, Unit> function1, Continuation<? super CubeDelegateManager$startCreate$1$1> continuation) {
        super(2, continuation);
        this.$key = i;
        this.$config = cubeConfig;
        this.$onCompletion = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CubeDelegateManager$startCreate$1$1(this.$key, this.$config, this.$onCompletion, continuation);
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
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            int i = this.$key;
            CubeConfig cubeConfig = this.$config;
            IPoiLynxKitDelegate iPoiLynxKitDelegateLJII = CubeDelegateManager.LJII(i, null, cubeConfig, OperationType.OPERATION_PRE_CREATE, new ALambdaS485S0200000_12(cubeConfig, (CubeConfig) objectRef, (Ref.ObjectRef<Throwable>) 16));
            if (iPoiLynxKitDelegateLJII != null) {
                List<IPoiLynxKitDelegate> list = CubeDelegateManager.LIZ.get(Boxing.boxInt(this.$key));
                if (list != null) {
                    Boxing.boxBoolean(list.add(iPoiLynxKitDelegateLJII));
                }
            }
            Function1<Throwable, Unit> function1 = this.$onCompletion;
            if (function1 != null) {
                BuildersKt__Builders_commonKt.launch$default(C527070Kf0.LIZIZ, null, null, new CubeDelegateManager$startCreate$1$1$3$1(function1, objectRef, null), 3, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
