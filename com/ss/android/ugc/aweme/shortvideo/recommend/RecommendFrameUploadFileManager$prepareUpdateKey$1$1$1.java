package com.ss.android.ugc.aweme.shortvideo.recommend;

import X.C0LS5;
import X.C1382860lyr;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadFileManager$prepareUpdateKey$1$1$1", f = "RecommendFrameUploadFileManager.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RecommendFrameUploadFileManager$prepareUpdateKey$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ C1382860lyr this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFrameUploadFileManager$prepareUpdateKey$1$1$1(C1382860lyr c1382860lyr, Continuation<? super RecommendFrameUploadFileManager$prepareUpdateKey$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c1382860lyr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendFrameUploadFileManager$prepareUpdateKey$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1382860lyr c1382860lyr;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c1382860lyr = (C1382860lyr) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            c1382860lyr = this.this$0;
            this.L$0 = c1382860lyr;
            this.label = 1;
            obj = c1382860lyr.LJFF(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        c1382860lyr.LIZ = ((C0LS5) obj).LIZ;
        this.this$0.LIZIZ = false;
        return Unit.INSTANCE;
    }
}
