package com.ss.android.ugc.aweme.aigc;

import X.C0GF6;
import X.C0GFD;
import com.ss.android.ugc.aweme.aigc.model.AigcProcessResponseJson;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.property.ToolsAigcEffectTaskTimeout;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1", f = "AigcTaskServiceImpl.kt", i = {}, l = {367}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aigcType;
    public final /* synthetic */ C0GFD $commonConfig;
    public final /* synthetic */ String $downloadDir;
    public final /* synthetic */ C0GF6 $listener;
    public final /* synthetic */ Boolean $needClientReview;
    public final /* synthetic */ Boolean $onlyClientReview;
    public final /* synthetic */ AigcProcessResponse $serverResponse;
    public final /* synthetic */ String $taskId;
    public int label;
    public final /* synthetic */ AigcTaskServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1(AigcProcessResponse aigcProcessResponse, Boolean bool, AigcTaskServiceImpl aigcTaskServiceImpl, C0GFD c0gfd, String str, Boolean bool2, String str2, String str3, C0GF6 c0gf6, Continuation<? super AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1> continuation) {
        super(2, continuation);
        this.$serverResponse = aigcProcessResponse;
        this.$onlyClientReview = bool;
        this.this$0 = aigcTaskServiceImpl;
        this.$commonConfig = c0gfd;
        this.$downloadDir = str;
        this.$needClientReview = bool2;
        this.$aigcType = str2;
        this.$taskId = str3;
        this.$listener = c0gf6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1(this.$serverResponse, this.$onlyClientReview, this.this$0, this.$commonConfig, this.$downloadDir, this.$needClientReview, this.$aigcType, this.$taskId, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1$1", f = "AigcTaskServiceImpl.kt", i = {0, 1}, l = {410, 412, 424}, m = "invokeSuspend", n = {"clientReviewTask", "downloadResources"}, s = {"L$0", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $aigcType;
        public final /* synthetic */ C0GFD $commonConfig;
        public final /* synthetic */ String $downloadDir;
        public final /* synthetic */ C0GF6 $listener;
        public final /* synthetic */ Boolean $needClientReview;
        public final /* synthetic */ Boolean $onlyClientReview;
        public final /* synthetic */ AigcProcessResponse $serverResponse;
        public final /* synthetic */ String $taskId;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ AigcTaskServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AigcProcessResponse aigcProcessResponse, Boolean bool, AigcTaskServiceImpl aigcTaskServiceImpl, C0GFD c0gfd, String str, Boolean bool2, String str2, String str3, C0GF6 c0gf6, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$serverResponse = aigcProcessResponse;
            this.$onlyClientReview = bool;
            this.this$0 = aigcTaskServiceImpl;
            this.$commonConfig = c0gfd;
            this.$downloadDir = str;
            this.$needClientReview = bool2;
            this.$aigcType = str2;
            this.$taskId = str3;
            this.$listener = c0gf6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$serverResponse, this.$onlyClientReview, this.this$0, this.$commonConfig, this.$downloadDir, this.$needClientReview, this.$aigcType, this.$taskId, this.$listener, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1$1$3", f = "AigcTaskServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C0GF6 $listener;
            public final /* synthetic */ LocalAigcProcessResponse $result;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(C0GF6 c0gf6, LocalAigcProcessResponse localAigcProcessResponse, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$listener = c0gf6;
                this.$result = localAigcProcessResponse;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$listener, this.$result, continuation);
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
                    this.$listener.LIZLLL(0, this.$result, null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1$1$1", f = "AigcTaskServiceImpl.kt", i = {}, l = {412}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes45.dex */
        public static final class C02171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends AigcProcessResponse, ? extends AigcProcessResponseJson>>, Object> {
            public final /* synthetic */ Deferred<Pair<AigcProcessResponse, AigcProcessResponseJson>> $clientReviewTask;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02171(Deferred<Pair<AigcProcessResponse, AigcProcessResponseJson>> deferred, Continuation<? super C02171> continuation) {
                super(2, continuation);
                this.$clientReviewTask = deferred;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02171(this.$clientReviewTask, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends AigcProcessResponse, ? extends AigcProcessResponseJson>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Pair<AigcProcessResponse, AigcProcessResponseJson>>) continuation);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<AigcProcessResponse, AigcProcessResponseJson>> continuation) {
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
                    Deferred<Pair<AigcProcessResponse, AigcProcessResponseJson>> deferred = this.$clientReviewTask;
                    this.label = 1;
                    obj = deferred.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return obj;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x010d  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x01af A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r28) {
            /*
                Method dump skipped, instructions count: 440
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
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
            long jLIZ = ToolsAigcEffectTaskTimeout.LIZ() * 1000 * 2;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$serverResponse, this.$onlyClientReview, this.this$0, this.$commonConfig, this.$downloadDir, this.$needClientReview, this.$aigcType, this.$taskId, this.$listener, null);
            this.label = 1;
            if (TimeoutKt.withTimeoutOrNull(jLIZ, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
