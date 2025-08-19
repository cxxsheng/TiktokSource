package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.C1528710pm6;
import X.C1868540ycD;
import X.InterfaceC838600WoJ;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.ugc.aweme.evil.engine.Type;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.LoadResourceTaskKt$loadResourceTask$resLoaderData$2", f = "LoadResourceTask.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class LoadResourceTaskKt$loadResourceTask$resLoaderData$2 extends SuspendLambda implements Function1<Continuation<? super C1528710pm6>, Object> {
    public final /* synthetic */ C1868540ycD $loadContext;
    public final /* synthetic */ InterfaceC838600WoJ $resLoaderV2;
    public final /* synthetic */ String $uri;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadResourceTaskKt$loadResourceTask$resLoaderData$2(C1868540ycD c1868540ycD, InterfaceC838600WoJ interfaceC838600WoJ, String str, Continuation continuation) {
        super(1, continuation);
        this.$loadContext = c1868540ycD;
        this.$resLoaderV2 = interfaceC838600WoJ;
        this.$uri = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new LoadResourceTaskKt$loadResourceTask$resLoaderData$2(this.$loadContext, this.$resLoaderV2, this.$uri, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super C1528710pm6> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            this.$loadContext.LJIIL.logLoadDebug(new ALambdaS868S0100000_37(this, 125));
            InterfaceC838600WoJ interfaceC838600WoJ = this.$resLoaderV2;
            String str = this.$uri;
            this.label = 1;
            obj = interfaceC838600WoJ.LIZIZ(str, Type.TEMPLATE, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
