package com.ss.android.ugc.aweme.publish;

import X.C1G59;
import X.C20726415wp;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$compileJob$1", f = "InfiniEditSceneSaveAllPackToVideoTask.kt", i = {}, l = {263}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$compileJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ CreationData $creationData;
    public int label;
    public final /* synthetic */ InfiniEditSceneSaveAllPackToVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$compileJob$1(InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask, CreationData creationData, Continuation<? super InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$compileJob$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniEditSceneSaveAllPackToVideoTask;
        this.$creationData = creationData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$compileJob$1(this.this$0, this.$creationData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$creationData, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(60000L, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$compileJob$1$1", f = "InfiniEditSceneSaveAllPackToVideoTask.kt", i = {}, l = {264}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$compileJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        public final /* synthetic */ CreationData $creationData;
        public int label;
        public final /* synthetic */ InfiniEditSceneSaveAllPackToVideoTask this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask, CreationData creationData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = infiniEditSceneSaveAllPackToVideoTask;
            this.$creationData = creationData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$creationData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object result = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(result);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(result);
                InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask = this.this$0;
                CreationData creationData = this.$creationData;
                this.label = 1;
                infiniEditSceneSaveAllPackToVideoTask.getClass();
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = creationData.getEditorData().getPackData().size();
                C20726415wp c20726415wp = C20726415wp.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start split compile all packs ======> task size = ");
                sb.append(intRef.element);
                C1G59.LIZLLL(c20726415wp, "infiniSplitCompileAllPacks", StringBuilderCache.release(sb));
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniEditSceneSaveAllPackToVideoTask$infiniSplitCompileAllPacks$2$1(creationData, cancellableContinuationImpl, intRef, infiniEditSceneSaveAllPackToVideoTask, null), 3, null);
                result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return result;
        }
    }
}
