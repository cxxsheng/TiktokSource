package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1880220yv3;
import X.C1880290yvA;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$doSyncAfter$2$onChanged$1", f = "ImagePreDecodeFirstMediaProcessor.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class ImagePreDecodeFirstMediaProcessor$doSyncAfter$2$onChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1880220yv3 $pipelineContext;
    public final /* synthetic */ C1880290yvA $taskContext;
    public int label;
    public final /* synthetic */ ImagePreDecodeFirstMediaProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePreDecodeFirstMediaProcessor$doSyncAfter$2$onChanged$1(C1880290yvA c1880290yvA, ImagePreDecodeFirstMediaProcessor imagePreDecodeFirstMediaProcessor, C1880220yv3 c1880220yv3, Continuation<? super ImagePreDecodeFirstMediaProcessor$doSyncAfter$2$onChanged$1> continuation) {
        super(2, continuation);
        this.$taskContext = c1880290yvA;
        this.this$0 = imagePreDecodeFirstMediaProcessor;
        this.$pipelineContext = c1880220yv3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImagePreDecodeFirstMediaProcessor$doSyncAfter$2$onChanged$1(this.$taskContext, this.this$0, this.$pipelineContext, continuation);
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
            C1880290yvA c1880290yvA = this.$taskContext;
            if (c1880290yvA.LIZLLL == null) {
                return Unit.INSTANCE;
            }
            ImagePreDecodeFirstMediaProcessor imagePreDecodeFirstMediaProcessor = this.this$0;
            C1880220yv3 c1880220yv3 = this.$pipelineContext;
            this.label = 1;
            if (imagePreDecodeFirstMediaProcessor.LJI(c1880220yv3, c1880290yvA, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
