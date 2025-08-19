package com.ss.android.ugc.aweme.shortvideo.recommend;

import X.C097A;
import X.C428700Gkj;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$startUploadFrame$1$3$1", f = "RecommendFrameUploadServiceImpl.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RecommendFrameUploadServiceImpl$startUploadFrame$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C428700Gkj $contentUnderstandingResultData;
    public int label;
    public final /* synthetic */ RecommendFrameUploadServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFrameUploadServiceImpl$startUploadFrame$1$3$1(RecommendFrameUploadServiceImpl recommendFrameUploadServiceImpl, C428700Gkj c428700Gkj, Continuation<? super RecommendFrameUploadServiceImpl$startUploadFrame$1$3$1> continuation) {
        super(2, continuation);
        this.this$0 = recommendFrameUploadServiceImpl;
        this.$contentUnderstandingResultData = c428700Gkj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendFrameUploadServiceImpl$startUploadFrame$1$3$1(this.this$0, this.$contentUnderstandingResultData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$startUploadFrame$1$3$1$1", f = "RecommendFrameUploadServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$startUploadFrame$1$3$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C428700Gkj $contentUnderstandingResultData;
        public int label;
        public final /* synthetic */ RecommendFrameUploadServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RecommendFrameUploadServiceImpl recommendFrameUploadServiceImpl, C428700Gkj c428700Gkj, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = recommendFrameUploadServiceImpl;
            this.$contentUnderstandingResultData = c428700Gkj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$contentUnderstandingResultData, continuation);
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
                RecommendFrameUploadServiceImpl recommendFrameUploadServiceImpl = this.this$0;
                C428700Gkj c428700Gkj = this.$contentUnderstandingResultData;
                Iterator it = ((ArrayList) recommendFrameUploadServiceImpl.LJIIIZ).iterator();
                while (it.hasNext()) {
                    C097A c097a = (C097A) it.next();
                    if (c097a != null) {
                        c097a.LIZJ(c428700Gkj);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$contentUnderstandingResultData, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
