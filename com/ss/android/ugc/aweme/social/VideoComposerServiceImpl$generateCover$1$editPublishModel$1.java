package com.ss.android.ugc.aweme.social;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$generateCover$1$editPublishModel$1", f = "VideoComposerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class VideoComposerServiceImpl$generateCover$1$editPublishModel$1 extends SuspendLambda implements Function2<Intent, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Intent, Boolean> $onComposeDone;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoComposerServiceImpl$generateCover$1$editPublishModel$1(Function1<? super Intent, Boolean> function1, Continuation<? super VideoComposerServiceImpl$generateCover$1$editPublishModel$1> continuation) {
        super(2, continuation);
        this.$onComposeDone = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoComposerServiceImpl$generateCover$1$editPublishModel$1 videoComposerServiceImpl$generateCover$1$editPublishModel$1 = new VideoComposerServiceImpl$generateCover$1$editPublishModel$1(this.$onComposeDone, continuation);
        videoComposerServiceImpl$generateCover$1$editPublishModel$1.L$0 = obj;
        return videoComposerServiceImpl$generateCover$1$editPublishModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Intent intent, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(intent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            Function1<Intent, Boolean> function1 = this.$onComposeDone;
            if (function1 != 0) {
                function1.invoke(obj2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
