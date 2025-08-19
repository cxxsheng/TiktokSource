package com.bytedance.kmp.live.commonui.feed.vm;

import com.bytedance.kmp.live.commonui.feed.DuxListFooterStatusEnum;
import com.bytedance.kmp.live.commonui.feed.QueryType;
import com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.util.OperationPageALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel$listenResult$1", f = "FlexListViewModel.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FlexListViewModel$listenResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FlexListViewModel<Object, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexListViewModel$listenResult$1(FlexListViewModel<Object, Object> flexListViewModel, Continuation<? super FlexListViewModel$listenResult$1> continuation) {
        super(2, continuation);
        this.this$0 = flexListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlexListViewModel$listenResult$1(this.this$0, continuation);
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
            Flow flowDrop = FlowKt.drop(this.this$0.f.LJ, 1);
            final FlexListViewModel<Object, Object> flexListViewModel = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0ExS
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    C385640ExT<Object, Object> value;
                    C385640ExT<Object, Object> value2;
                    C385640ExT<Object, Object> value3;
                    C385640ExT<Object, Object> c385640ExT;
                    DuxListFooterStatusEnum duxListFooterStatusEnum;
                    C385640ExT<Object, Object> value4;
                    C385640ExT<Object, Object> c385640ExT2;
                    DuxListFooterStatusEnum duxListFooterStatusEnum2;
                    AbstractC385490ExE abstractC385490ExE = (AbstractC385490ExE) obj2;
                    QueryType queryType = flexListViewModel.c.getValue().LIZLLL;
                    if (abstractC385490ExE instanceof C385480ExD) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("listenResult success end ");
                        sb.append(queryType.name());
                        sb.append(", data: ");
                        C385480ExD c385480ExD = (C385480ExD) abstractC385490ExE;
                        sb.append(c385480ExD.LIZJ.size());
                        sb.append(", hasMore:");
                        sb.append(c385480ExD.LIZLLL);
                        OperationPageALogger.LIZIZ(StringBuilderCache.release(sb));
                        int i2 = C385620ExR.LIZ[queryType.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2 || i2 == 3) {
                                MutableStateFlow<C385640ExT<Object, Object>> mutableStateFlow = flexListViewModel.c;
                                do {
                                    value4 = mutableStateFlow.getValue();
                                    c385640ExT2 = value4;
                                    if (c385480ExD.LIZLLL) {
                                        duxListFooterStatusEnum2 = DuxListFooterStatusEnum.HAS_MORE;
                                    } else {
                                        duxListFooterStatusEnum2 = DuxListFooterStatusEnum.COMPLETE;
                                    }
                                } while (!mutableStateFlow.compareAndSet(value4, C385640ExT.LIZ(c385640ExT2, null, null, duxListFooterStatusEnum2, null, 11)));
                                flexListViewModel.b.LJ.LJFF(c385480ExD.LIZJ);
                            }
                        } else {
                            MutableStateFlow<C385640ExT<Object, Object>> mutableStateFlow2 = flexListViewModel.c;
                            do {
                                value3 = mutableStateFlow2.getValue();
                                c385640ExT = value3;
                                if (c385480ExD.LIZLLL) {
                                    duxListFooterStatusEnum = DuxListFooterStatusEnum.HAS_MORE;
                                } else {
                                    duxListFooterStatusEnum = DuxListFooterStatusEnum.COMPLETE;
                                }
                            } while (!mutableStateFlow2.compareAndSet(value3, C385640ExT.LIZ(c385640ExT, null, null, duxListFooterStatusEnum, null, 11)));
                            flexListViewModel.b.LJ.LIZ(c385480ExD.LIZJ);
                        }
                    } else if (abstractC385490ExE instanceof C385470ExC) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("listenResult error end ");
                        sb2.append(queryType.name());
                        OperationPageALogger.LIZIZ(StringBuilderCache.release(sb2));
                        int i3 = C385620ExR.LIZ[queryType.ordinal()];
                        if (i3 != 1) {
                            if (i3 == 2 || i3 == 3) {
                                flexListViewModel.al1();
                            }
                        } else {
                            MutableStateFlow<C385640ExT<Object, Object>> mutableStateFlow3 = flexListViewModel.c;
                            do {
                                value = mutableStateFlow3.getValue();
                            } while (!mutableStateFlow3.compareAndSet(value, C385640ExT.LIZ(value, null, null, DuxListFooterStatusEnum.ERROR, null, 11)));
                        }
                    }
                    if (queryType != QueryType.IDLE) {
                        FlexListViewModel<Object, Object> flexListViewModel2 = flexListViewModel;
                        flexListViewModel2.getClass();
                        OperationPageALogger.LIZIZ("resetQueryType called");
                        MutableStateFlow<C385640ExT<Object, Object>> mutableStateFlow4 = flexListViewModel2.c;
                        do {
                            value2 = mutableStateFlow4.getValue();
                        } while (!mutableStateFlow4.compareAndSet(value2, C385640ExT.LIZ(value2, null, null, null, QueryType.IDLE, 7)));
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowDrop.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
