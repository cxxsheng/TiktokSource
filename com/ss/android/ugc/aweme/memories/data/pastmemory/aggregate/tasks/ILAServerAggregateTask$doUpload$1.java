package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks;

import X.C1387700m6f;
import X.C535420KsT;
import com.bytedance.ilasdk.jni.PastMemoryResultVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.HashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS114S0400000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$doUpload$1", f = "ILAServerAggregateTask.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ILAServerAggregateTask$doUpload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Set<String> $lastUpload;
    public final /* synthetic */ PastMemoryResultVector $pastMemoryResultVector;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAServerAggregateTask$doUpload$1(PastMemoryResultVector pastMemoryResultVector, Set<String> set, Continuation<? super ILAServerAggregateTask$doUpload$1> continuation) {
        super(2, continuation);
        this.$pastMemoryResultVector = pastMemoryResultVector;
        this.$lastUpload = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAServerAggregateTask$doUpload$1(this.$pastMemoryResultVector, this.$lastUpload, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$doUpload$1$2", f = "ILAServerAggregateTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$doUpload$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Set<String>>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Set<String> $lastUpload;
        public final /* synthetic */ PastMemoryResultVector $pastMemoryResultVector;
        public final /* synthetic */ Set<String> $uploadSuccessSet;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Set<String> set, PastMemoryResultVector pastMemoryResultVector, Set<String> set2, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$lastUpload = set;
            this.$pastMemoryResultVector = pastMemoryResultVector;
            this.$uploadSuccessSet = set2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Set<String>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$lastUpload, this.$pastMemoryResultVector, this.$uploadSuccessSet, continuation);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.L$0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[ILAServerAggregateTask:doUpload] error! cause:");
                sb.append(th.getMessage());
                sb.append(']');
                C1387700m6f.LJ(StringBuilderCache.release(sb));
                C1387700m6f.LJFF(th);
                C535420KsT.LIZ.set(false);
                CreativeMonitorExperiment.LJII("event_memories_upload_media_task", new ALambdaS114S0400000_37(this.$pastMemoryResultVector, (PastMemoryResultVector) th, (Throwable) this.$lastUpload, this.$uploadSuccessSet, (Set<String>) 6));
                this.$lastUpload.clear();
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
            HashSet hashSet = new HashSet();
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flow(new AnonymousClass1(this.$pastMemoryResultVector, hashSet, this.$lastUpload, null)), new AnonymousClass2(this.$lastUpload, this.$pastMemoryResultVector, hashSet, null));
            final Set<String> set = this.$lastUpload;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0KiV
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Set set2 = (Set) obj2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("upload success set size:");
                    sb.append(set2.size());
                    sb.append(" last upload asset size:");
                    sb.append(set2.size());
                    C1387700m6f.LIZLLL("ILAServerAggregateTask", StringBuilderCache.release(sb));
                    set.addAll(set2);
                    Set<String> assetIDs = set;
                    Intrinsics.checkNotNullParameter(assetIDs, "assetIDs");
                    if (!assetIDs.isEmpty()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("key_upload_asset_v2");
                        sb2.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
                        C535270KsE.LIZIZ.storeStringSet(StringBuilderCache.release(sb2), assetIDs);
                    }
                    C535270KsE.LIZIZ.storeLong("key_last_upload", System.currentTimeMillis());
                    C535420KsT.LIZ.set(false);
                    set.clear();
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$doUpload$1$1", f = "ILAServerAggregateTask.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {224, 245, 248}, m = "invokeSuspend", n = {"$this$flow", "isFirstUpload", "vector", "index$iv", "idx", "startTime", "$this$flow", "isFirstUpload", "index$iv"}, s = {"L$0", "L$1", "L$6", "I$0", "I$1", "J$0", "L$0", "L$1", "I$0"})
    /* renamed from: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$doUpload$1$1, reason: invalid class name */
    /* loaded from: classes32.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Set<String>>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Set<String> $lastUpload;
        public final /* synthetic */ PastMemoryResultVector $pastMemoryResultVector;
        public final /* synthetic */ Set<String> $uploadSuccessSet;
        public int I$0;
        public int I$1;
        public long J$0;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PastMemoryResultVector pastMemoryResultVector, Set<String> set, Set<String> set2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pastMemoryResultVector = pastMemoryResultVector;
            this.$uploadSuccessSet = set;
            this.$lastUpload = set2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pastMemoryResultVector, this.$uploadSuccessSet, this.$lastUpload, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Set<String>> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:57:0x0284  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0326 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0327  */
        /* JADX WARN: Type inference failed for: r16v1, types: [X.01IG] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0327 -> B:12:0x0088). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r50) {
            /*
                Method dump skipped, instructions count: 845
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$doUpload$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
