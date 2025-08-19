package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import X.AbstractC972300bIf;
import X.C370490EXs;
import X.C972460bIv;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine$start$1", f = "GrouponRefreshEngine.kt", i = {}, l = {105, 107, 113}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GrouponRefreshEngine$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<C370490EXs, Unit> $callback;
    public final /* synthetic */ List<AbstractC972300bIf> $interceptorList;
    public final /* synthetic */ C972460bIv $trace;
    public Object L$0;
    public int label;
    public final /* synthetic */ GrouponRefreshEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GrouponRefreshEngine$start$1(C972460bIv c972460bIv, List<? extends AbstractC972300bIf> list, GrouponRefreshEngine grouponRefreshEngine, Function1<? super C370490EXs, Unit> function1, Continuation<? super GrouponRefreshEngine$start$1> continuation) {
        super(2, continuation);
        this.$trace = c972460bIv;
        this.$interceptorList = list;
        this.this$0 = grouponRefreshEngine;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrouponRefreshEngine$start$1(this.$trace, this.$interceptorList, this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine$start$1$1", f = "GrouponRefreshEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine$start$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<C370490EXs, Unit> $callback;
        public final /* synthetic */ C370490EXs $result;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super C370490EXs, Unit> function1, C370490EXs c370490EXs, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = function1;
            this.$result = c370490EXs;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callback, this.$result, continuation);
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
                Function1<C370490EXs, Unit> function1 = this.$callback;
                if (function1 != null) {
                    function1.invoke(this.$result);
                    return Unit.INSTANCE;
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine$start$1$2", f = "GrouponRefreshEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine$start$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<C370490EXs, Unit> $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super C370490EXs, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, continuation);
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
                Function1<C370490EXs, Unit> function1 = this.$callback;
                if (function1 != null) {
                    function1.invoke(new C370490EXs());
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0042 -> B:20:0x004c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r5 = 0
            r7 = 3
            r8 = 1
            r6 = 2
            if (r0 == 0) goto L18
            if (r0 == r8) goto L45
            if (r0 == r6) goto L84
            if (r0 != r7) goto L7c
            kotlin.ResultKt.throwOnFailure(r10)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r10)
            X.0bIv r1 = r9.$trace
            if (r1 == 0) goto L24
            java.lang.String r0 = "GrouponRefreshEngine_start"
            X.C972460bIv.LIZ(r1, r0)
        L24:
            java.util.List<X.0bIf> r0 = r9.$interceptorList
            java.util.Iterator r3 = r0.iterator()
        L2a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r2 = r3.next()
            X.0bIf r2 = (X.AbstractC972300bIf) r2
            com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine r1 = r9.this$0
            X.0bIv r0 = r9.$trace
            r9.L$0 = r3
            r9.label = r8
            java.lang.Object r10 = r2.LIZ(r1, r0, r9)
            if (r10 != r4) goto L4c
            return r4
        L45:
            java.lang.Object r3 = r9.L$0
            java.util.Iterator r3 = (java.util.Iterator) r3
            kotlin.ResultKt.throwOnFailure(r10)
        L4c:
            X.0EXs r10 = (X.C370490EXs) r10
            if (r10 == 0) goto L2a
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine$start$1$1 r1 = new com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine$start$1$1
            kotlin.jvm.functions.Function1<X.0EXs, kotlin.Unit> r0 = r9.$callback
            r1.<init>(r0, r10, r5)
            r9.L$0 = r5
            r9.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r9)
            if (r0 != r4) goto L87
            return r4
        L66:
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine$start$1$2 r1 = new com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine$start$1$2
            kotlin.jvm.functions.Function1<X.0EXs, kotlin.Unit> r0 = r9.$callback
            r1.<init>(r0, r5)
            r9.L$0 = r5
            r9.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r9)
            if (r0 != r4) goto L15
            return r4
        L7c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L84:
            kotlin.ResultKt.throwOnFailure(r10)
        L87:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
