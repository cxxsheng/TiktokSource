package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAuthKey$result$1", f = "SubtitleRecognitionComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class SubtitleRecognitionComponent$requestAuthKey$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VideoCreation>, Object> {
    public final /* synthetic */ ListenableFuture<VideoCreation> $authKeyFuture;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleRecognitionComponent$requestAuthKey$result$1(ListenableFuture<VideoCreation> listenableFuture, Continuation<? super SubtitleRecognitionComponent$requestAuthKey$result$1> continuation) {
        super(2, continuation);
        this.$authKeyFuture = listenableFuture;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubtitleRecognitionComponent$requestAuthKey$result$1(this.$authKeyFuture, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VideoCreation> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.$authKeyFuture.get();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
