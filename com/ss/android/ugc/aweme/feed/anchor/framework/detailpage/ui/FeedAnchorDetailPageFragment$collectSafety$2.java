package com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui;

import X.C2237841Cbb;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2", f = "FeedAnchorDetailPageFragment.kt", i = {}, l = {577}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FeedAnchorDetailPageFragment$collectSafety$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Object, Unit> $block;
    public final /* synthetic */ KProperty1<C2237841Cbb, Object> $prop;
    public int label;
    public final /* synthetic */ FeedAnchorDetailPageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAnchorDetailPageFragment$collectSafety$2(FeedAnchorDetailPageFragment feedAnchorDetailPageFragment, KProperty1<C2237841Cbb, Object> kProperty1, Function1<Object, Unit> function1, Continuation<? super FeedAnchorDetailPageFragment$collectSafety$2> continuation) {
        super(2, continuation);
        this.this$0 = feedAnchorDetailPageFragment;
        this.$prop = kProperty1;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedAnchorDetailPageFragment$collectSafety$2(this.this$0, this.$prop, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2$2", f = "FeedAnchorDetailPageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Object, Unit> $block;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1<Object, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$block.invoke(this.L$0);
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
            final StateFlow<C2237841Cbb> stateFlow = this.this$0.zV().b;
            final KProperty1<C2237841Cbb, Object> kProperty1 = this.$prop;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<Object>() { // from class: com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2$invokeSuspend$$inlined$map$1
                @Override // kotlinx.coroutines.flow.Flow
                public final Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                    Object objCollect = stateFlow.collect(new AnonymousClass2(flowCollector, kProperty1), continuation);
                    if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objCollect;
                    }
                    return Unit.INSTANCE;
                }

                /* renamed from: com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector a;
                    public final /* synthetic */ KProperty1 b;

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2$invokeSuspend$$inlined$map$1$2", f = "FeedAnchorDetailPageFragment.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        public Object L$0;
                        public int label;
                        public /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector, KProperty1 kProperty1) {
                        this.a = flowCollector;
                        this.b = kProperty1;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L39
                            r4 = r7
                            com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2$invokeSuspend$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                            int r2 = r4.label
                            r1 = -2147483648(0xffffffff80000000, float:-0.0)
                            r0 = r2 & r1
                            if (r0 == 0) goto L39
                            int r2 = r2 - r1
                            r4.label = r2
                        L12:
                            java.lang.Object r1 = r4.result
                            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r0 = r4.label
                            r2 = 1
                            if (r0 == 0) goto L25
                            if (r0 != r2) goto L3f
                            kotlin.ResultKt.throwOnFailure(r1)
                        L22:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L25:
                            kotlin.ResultKt.throwOnFailure(r1)
                            kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                            kotlin.reflect.KProperty1 r0 = r5.b
                            java.lang.Object r0 = r0.get(r6)
                            r4.label = r2
                            java.lang.Object r0 = r1.emit(r0, r4)
                            if (r0 != r3) goto L22
                            return r3
                        L39:
                            com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2$invokeSuspend$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2$invokeSuspend$$inlined$map$1$2$1
                            r4.<init>(r7)
                            goto L12
                        L3f:
                            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r0)
                            throw r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$collectSafety$2$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }
            });
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, null);
            this.label = 1;
            if (FlowKt.collectLatest(flowDistinctUntilChanged, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
