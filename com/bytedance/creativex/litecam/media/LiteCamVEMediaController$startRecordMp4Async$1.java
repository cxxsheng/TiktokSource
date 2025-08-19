package com.bytedance.creativex.litecam.media;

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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.creativex.litecam.media.LiteCamVEMediaController$startRecordMp4Async$1", f = "LiteCamVEMediaController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LiteCamVEMediaController$startRecordMp4Async$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Integer, Unit> $callback;
    public final /* synthetic */ boolean $micOpenTriggerByThis;
    public final /* synthetic */ String $mp4File;
    public final /* synthetic */ double $speed;
    public int label;
    public final /* synthetic */ LiteCamVEMediaController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LiteCamVEMediaController$startRecordMp4Async$1(LiteCamVEMediaController liteCamVEMediaController, String str, double d, Function1<? super Integer, Unit> function1, boolean z, Continuation<? super LiteCamVEMediaController$startRecordMp4Async$1> continuation) {
        super(2, continuation);
        this.this$0 = liteCamVEMediaController;
        this.$mp4File = str;
        this.$speed = d;
        this.$callback = function1;
        this.$micOpenTriggerByThis = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiteCamVEMediaController$startRecordMp4Async$1(this.this$0, this.$mp4File, this.$speed, this.$callback, this.$micOpenTriggerByThis, continuation);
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
            int iLJIILL = this.this$0.LIZ.LJIILL(this.$mp4File, (float) this.$speed);
            this.$callback.invoke(Boxing.boxInt(iLJIILL));
            if (this.$micOpenTriggerByThis) {
                if (iLJIILL == 0) {
                    this.this$0.getClass();
                } else {
                    this.this$0.getClass();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
