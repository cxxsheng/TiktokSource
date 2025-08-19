package com.bytedance.kmp.live.commonui.feed.vm;

import X.C385640ExT;
import com.bytedance.kmp.live.commonui.feed.QueryType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel$listQuery$1", f = "FlexListViewModel.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FlexListViewModel$listQuery$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FlexListViewModel<Object, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexListViewModel$listQuery$1(FlexListViewModel<Object, Object> flexListViewModel, Continuation<? super FlexListViewModel$listQuery$1> continuation) {
        super(2, continuation);
        this.this$0 = flexListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlexListViewModel$listQuery$1(this.this$0, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            final StateFlow<C385640ExT<Object, Object>> stateFlow = this.this$0.d;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<QueryType>() { // from class: com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel$listQuery$1$invokeSuspend$$inlined$mapNotNull$1
                @Override // kotlinx.coroutines.flow.Flow
                public final Object collect(FlowCollector<? super QueryType> flowCollector, Continuation continuation) {
                    Object objCollect = stateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                    if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objCollect;
                    }
                    return Unit.INSTANCE;
                }

                /* renamed from: com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel$listQuery$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector a;

                    @DebugMetadata(c = "com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel$listQuery$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "FlexListViewModel.kt", i = {}, l = {221}, m = "emit", n = {}, s = {})
                    /* renamed from: com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel$listQuery$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.a = flowCollector;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel$listQuery$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L39
                            r4 = r7
                            com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel$listQuery$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r4 = (com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel$listQuery$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r4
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
                            X.0ExT r6 = (X.C385640ExT) r6
                            com.bytedance.kmp.live.commonui.feed.QueryType r0 = r6.LIZLLL
                            if (r0 == 0) goto L22
                            r4.label = r2
                            java.lang.Object r0 = r1.emit(r0, r4)
                            if (r0 != r3) goto L22
                            return r3
                        L39:
                            com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel$listQuery$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r4 = new com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel$listQuery$1$invokeSuspend$$inlined$mapNotNull$1$2$1
                            r4.<init>(r7)
                            goto L12
                        L3f:
                            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r0)
                            throw r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel$listQuery$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }
            });
            final FlexListViewModel<Object, Object> flexListViewModel = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0ExQ
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    QueryType queryType = (QueryType) obj2;
                    int i2 = C385600ExP.LIZ[queryType.ordinal()];
                    if (i2 != 1 && i2 != 2) {
                        if (i2 == 3) {
                            flexListViewModel.f.LIZ(queryType);
                        }
                    } else {
                        flexListViewModel.f.LIZIZ(queryType);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
