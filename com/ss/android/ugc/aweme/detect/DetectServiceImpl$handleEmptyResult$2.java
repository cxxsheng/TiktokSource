package com.ss.android.ugc.aweme.detect;

import X.InterfaceC549040LYl;
import com.ss.android.ugc.aweme.mob.DetectServiceMob;
import com.ss.android.ugc.aweme.port.in.common.DetectError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detect.DetectServiceImpl$handleEmptyResult$2", f = "DetectServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DetectServiceImpl$handleEmptyResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC549040LYl $callback;
    public final /* synthetic */ DetectError $error;
    public int label;
    public final /* synthetic */ DetectServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectServiceImpl$handleEmptyResult$2(DetectServiceImpl detectServiceImpl, InterfaceC549040LYl interfaceC549040LYl, DetectError detectError, Continuation<? super DetectServiceImpl$handleEmptyResult$2> continuation) {
        super(2, continuation);
        this.this$0 = detectServiceImpl;
        this.$callback = interfaceC549040LYl;
        this.$error = detectError;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DetectServiceImpl$handleEmptyResult$2(this.this$0, this.$callback, this.$error, continuation);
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
            this.this$0.LIZLLL = true;
            DetectServiceMob detectServiceMobLIZJ = this.this$0.LIZJ();
            detectServiceMobLIZJ.LJFF = this.$error;
            detectServiceMobLIZJ.LIZJ(false);
            this.$callback.LIZ(new IllegalArgumentException(this.$error.getMsg()), this.$error);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
