package com.ss.android.ugc.aweme.publish;

import X.AbstractC752550TXe;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.io.FileNotFoundException;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$videoJob$1", f = "OptimizedInfiniEditSceneSaveAllPackToVideoTask.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$videoJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC752550TXe>, Object> {
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ Deferred<String> $downloadEffectJob;
    public final /* synthetic */ long $start;
    public int label;
    public final /* synthetic */ OptimizedInfiniEditSceneSaveAllPackToVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$videoJob$1(OptimizedInfiniEditSceneSaveAllPackToVideoTask optimizedInfiniEditSceneSaveAllPackToVideoTask, CreationData creationData, Deferred<String> deferred, long j, Continuation<? super OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$videoJob$1> continuation) {
        super(2, continuation);
        this.this$0 = optimizedInfiniEditSceneSaveAllPackToVideoTask;
        this.$creationData = creationData;
        this.$downloadEffectJob = deferred;
        this.$start = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$videoJob$1(this.this$0, this.$creationData, this.$downloadEffectJob, this.$start, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC752550TXe> continuation) {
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$creationData, this.$downloadEffectJob, this.$start, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(60000L, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$videoJob$1$1", f = "OptimizedInfiniEditSceneSaveAllPackToVideoTask.kt", i = {}, l = {53, 53}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$videoJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC752550TXe>, Object> {
        public final /* synthetic */ CreationData $creationData;
        public final /* synthetic */ Deferred<String> $downloadEffectJob;
        public final /* synthetic */ long $start;
        public Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ OptimizedInfiniEditSceneSaveAllPackToVideoTask this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OptimizedInfiniEditSceneSaveAllPackToVideoTask optimizedInfiniEditSceneSaveAllPackToVideoTask, CreationData creationData, Deferred<String> deferred, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = optimizedInfiniEditSceneSaveAllPackToVideoTask;
            this.$creationData = creationData;
            this.$downloadEffectJob = deferred;
            this.$start = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$creationData, this.$downloadEffectJob, this.$start, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC752550TXe> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws FileNotFoundException {
            InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask;
            CreationData creationData;
            Object objAwait = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(objAwait);
                        return objAwait;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                creationData = (CreationData) this.L$1;
                infiniEditSceneSaveAllPackToVideoTask = (InfiniEditSceneSaveAllPackToVideoTask) this.L$0;
                ResultKt.throwOnFailure(objAwait);
            } else {
                ResultKt.throwOnFailure(objAwait);
                infiniEditSceneSaveAllPackToVideoTask = this.this$0;
                creationData = this.$creationData;
                Deferred<String> deferred = this.$downloadEffectJob;
                this.L$0 = infiniEditSceneSaveAllPackToVideoTask;
                this.L$1 = creationData;
                this.label = 1;
                objAwait = deferred.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            long j = this.$start;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            objAwait = infiniEditSceneSaveAllPackToVideoTask.LJIJJLI(creationData, (String) objAwait, j, this);
            if (objAwait != coroutine_suspended) {
                return objAwait;
            }
            return coroutine_suspended;
        }
    }
}
