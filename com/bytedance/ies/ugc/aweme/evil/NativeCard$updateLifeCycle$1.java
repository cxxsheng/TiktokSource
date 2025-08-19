package com.bytedance.ies.ugc.aweme.evil;

import com.bytedance.ies.ugc.aweme.script.core.jni.JData;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.NativeCard$updateLifeCycle$1", f = "NativeCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class NativeCard$updateLifeCycle$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map $lifeCycleData;
    public int label;
    public final /* synthetic */ NativeCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeCard$updateLifeCycle$1(NativeCard nativeCard, Map map, Continuation continuation) {
        super(1, continuation);
        this.this$0 = nativeCard;
        this.$lifeCycleData = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new NativeCard$updateLifeCycle$1(this.this$0, this.$lifeCycleData, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            JData jData = this.this$0.LJIIZILJ;
            Map<Object, ? extends Object> map = this.$lifeCycleData;
            if (map != null) {
                jData.putAll(map);
                return Unit.INSTANCE;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any?, kotlin.Any?>");
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
