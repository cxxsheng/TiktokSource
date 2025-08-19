package kotlinx.coroutines.flow;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes45.dex */
public final class StartedWhileSubscribed implements SharingStarted {
    public final long replayExpiration;
    public final long stopTimeout;

    public int hashCode() {
        long j = this.stopTimeout;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.replayExpiration;
        return i + ((int) ((j2 >>> 32) ^ j2));
    }

    public String toString() {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder(2);
        if (this.stopTimeout > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopTimeout=");
            sb.append(this.stopTimeout);
            sb.append("ms");
            listCreateListBuilder.add(StringBuilderCache.release(sb));
        }
        if (this.replayExpiration < Long.MAX_VALUE) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("replayExpiration=");
            sb2.append(this.replayExpiration);
            sb2.append("ms");
            listCreateListBuilder.add(StringBuilderCache.release(sb2));
        }
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("SharingStarted.WhileSubscribed(");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(listBuild, null, null, null, 0, null, null, 63, null));
        sb3.append(')');
        return StringBuilderCache.release(sb3);
    }

    @DebugMetadata(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", f = "SharingStarted.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: kotlinx.coroutines.flow.StartedWhileSubscribed$command$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<SharingCommand, Continuation<? super Boolean>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SharingCommand sharingCommand, Continuation<? super Boolean> continuation) {
            return ((BaseContinuationImpl) create(sharingCommand, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.L$0 != SharingCommand.START) {
                    z = true;
                } else {
                    z = false;
                }
                return Boxing.boxBoolean(z);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlinx.coroutines.flow.SharingStarted
    public Flow<SharingCommand> command(StateFlow<Integer> stateFlow) {
        return FlowKt.distinctUntilChanged(FlowKt.dropWhile(FlowKt.transformLatest(stateFlow, new AnonymousClass1(null)), new AnonymousClass2(null)));
    }

    public boolean equals(Object obj) {
        if (obj instanceof StartedWhileSubscribed) {
            StartedWhileSubscribed startedWhileSubscribed = (StartedWhileSubscribed) obj;
            if (this.stopTimeout == startedWhileSubscribed.stopTimeout && this.replayExpiration == startedWhileSubscribed.replayExpiration) {
                return true;
            }
            return false;
        }
        return false;
    }

    @DebugMetadata(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", i = {1, 2, 3}, l = {174, 176, 178, 179, 181}, m = "invokeSuspend", n = {"$this$transformLatest", "$this$transformLatest", "$this$transformLatest"}, s = {"L$0", "L$0", "L$0"})
    /* renamed from: kotlinx.coroutines.flow.StartedWhileSubscribed$command$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super SharingCommand>, Integer, Continuation<? super Unit>, Object> {
        public /* synthetic */ int I$0;
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super SharingCommand> flowCollector, Integer num, Continuation<? super Unit> continuation) {
            return invoke(flowCollector, num.intValue(), continuation);
        }

        public final Object invoke(FlowCollector<? super SharingCommand> flowCollector, int i, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = StartedWhileSubscribed.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = flowCollector;
            anonymousClass1.I$0 = i;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0077 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x008c A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r10.label
                r4 = 5
                r6 = 4
                r9 = 3
                r2 = 2
                r1 = 1
                if (r0 == 0) goto L1f
                if (r0 == r1) goto L8d
                if (r0 == r2) goto L44
                if (r0 == r9) goto L62
                if (r0 == r6) goto L78
                if (r0 == r4) goto L8d
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L1f:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r3 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                int r0 = r10.I$0
                if (r0 <= 0) goto L35
                kotlinx.coroutines.flow.SharingCommand r0 = kotlinx.coroutines.flow.SharingCommand.START
                r10.label = r1
                java.lang.Object r0 = r3.emit(r0, r10)
                if (r0 != r5) goto L90
                return r5
            L35:
                kotlinx.coroutines.flow.StartedWhileSubscribed r0 = kotlinx.coroutines.flow.StartedWhileSubscribed.this
                long r0 = r0.stopTimeout
                r10.L$0 = r3
                r10.label = r2
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r10)
                if (r0 != r5) goto L4b
                return r5
            L44:
                java.lang.Object r3 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                kotlin.ResultKt.throwOnFailure(r11)
            L4b:
                kotlinx.coroutines.flow.StartedWhileSubscribed r0 = kotlinx.coroutines.flow.StartedWhileSubscribed.this
                long r1 = r0.replayExpiration
                r7 = 0
                int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
                if (r0 <= 0) goto L7f
                kotlinx.coroutines.flow.SharingCommand r0 = kotlinx.coroutines.flow.SharingCommand.STOP
                r10.L$0 = r3
                r10.label = r9
                java.lang.Object r0 = r3.emit(r0, r10)
                if (r0 != r5) goto L69
                return r5
            L62:
                java.lang.Object r3 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                kotlin.ResultKt.throwOnFailure(r11)
            L69:
                kotlinx.coroutines.flow.StartedWhileSubscribed r0 = kotlinx.coroutines.flow.StartedWhileSubscribed.this
                long r0 = r0.replayExpiration
                r10.L$0 = r3
                r10.label = r6
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r10)
                if (r0 != r5) goto L7f
                return r5
            L78:
                java.lang.Object r3 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                kotlin.ResultKt.throwOnFailure(r11)
            L7f:
                kotlinx.coroutines.flow.SharingCommand r1 = kotlinx.coroutines.flow.SharingCommand.STOP_AND_RESET_REPLAY_CACHE
                r0 = 0
                r10.L$0 = r0
                r10.label = r4
                java.lang.Object r0 = r3.emit(r1, r10)
                if (r0 != r5) goto L90
                return r5
            L8d:
                kotlin.ResultKt.throwOnFailure(r11)
            L90:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StartedWhileSubscribed.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public StartedWhileSubscribed(long j, long j2) {
        boolean z;
        this.stopTimeout = j;
        this.replayExpiration = j2;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (j2 >= 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replayExpiration(");
            sb.append(j2);
            sb.append(" ms) cannot be negative");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stopTimeout(");
        sb2.append(j);
        sb2.append(" ms) cannot be negative");
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }
}
