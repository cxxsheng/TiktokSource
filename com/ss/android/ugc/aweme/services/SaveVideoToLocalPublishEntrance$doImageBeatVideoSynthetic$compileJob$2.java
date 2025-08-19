package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.aweme.shortvideo.images.ImagesEditBeatSaveLocalEntrance;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance$doImageBeatVideoSynthetic$compileJob$2", f = "SaveVideoToLocalPublishEntrance.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SaveVideoToLocalPublishEntrance$doImageBeatVideoSynthetic$compileJob$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SaveVideoToLocalPublishEntrance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveVideoToLocalPublishEntrance$doImageBeatVideoSynthetic$compileJob$2(SaveVideoToLocalPublishEntrance saveVideoToLocalPublishEntrance, Continuation<? super SaveVideoToLocalPublishEntrance$doImageBeatVideoSynthetic$compileJob$2> continuation) {
        super(2, continuation);
        this.this$0 = saveVideoToLocalPublishEntrance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SaveVideoToLocalPublishEntrance$doImageBeatVideoSynthetic$compileJob$2(this.this$0, continuation);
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
            ImagesEditBeatSaveLocalEntrance imagesEditBeatSaveLocalEntrance = new ImagesEditBeatSaveLocalEntrance(this.this$0.getModel());
            imagesEditBeatSaveLocalEntrance.LIZIZ = new ALambdaS896S0100000_12(this.this$0, 785);
            this.label = 1;
            if (imagesEditBeatSaveLocalEntrance.LIZ(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.onCompileComplete();
        return Unit.INSTANCE;
    }
}
