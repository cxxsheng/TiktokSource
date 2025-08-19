package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestSubtitleResult$3", f = "SubtitleRecognitionComponent.kt", i = {}, l = {628, 629}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SubtitleRecognitionComponent$requestSubtitleResult$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SubtitleRecognitionComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleRecognitionComponent$requestSubtitleResult$3(SubtitleRecognitionComponent subtitleRecognitionComponent, Continuation<? super SubtitleRecognitionComponent$requestSubtitleResult$3> continuation) {
        super(2, continuation);
        this.this$0 = subtitleRecognitionComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubtitleRecognitionComponent$requestSubtitleResult$3(this.this$0, continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            SubtitleRecognitionComponent subtitleRecognitionComponent = this.this$0;
            this.label = 1;
            if (subtitleRecognitionComponent.E0(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        SubtitleRecognitionComponent subtitleRecognitionComponent2 = this.this$0;
        this.label = 2;
        subtitleRecognitionComponent2.getClass();
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new SubtitleRecognitionComponent$detectFaceInfo$2(subtitleRecognitionComponent2, null), this);
        if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objCoroutineScope = Unit.INSTANCE;
        }
        if (objCoroutineScope == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
