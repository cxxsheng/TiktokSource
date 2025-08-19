package com.ss.android.ugc.aweme.mate.matesimplelist;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.mate.list.MateListState;
import com.ss.android.ugc.aweme.mate.matesimplelist.MateSimpleListModule;
import com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$special$$inlined$mapNotNull$2;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matesimplelist.MateSimpleListModule$initObserver$1", f = "MateSimpleListModule.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateSimpleListModule$initObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateSimpleListModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSimpleListModule$initObserver$1(MateSimpleListModule mateSimpleListModule, Continuation<? super MateSimpleListModule$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = mateSimpleListModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateSimpleListModule$initObserver$1(this.this$0, continuation);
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
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new MateSimpleListDataVM$special$$inlined$mapNotNull$2(this.this$0.LIZ().g));
            final MateSimpleListModule mateSimpleListModule = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0EtC
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    MateSimpleListModule mateSimpleListModule2 = mateSimpleListModule;
                    mateSimpleListModule2.getClass();
                    int i2 = C383000EtD.LIZ[((MateListState) obj2).ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 == 4) {
                                    DmtStatusView dmtStatusView = mateSimpleListModule2.f;
                                    if (dmtStatusView != null) {
                                        dmtStatusView.showEmpty();
                                    }
                                    RecyclerView recyclerView = mateSimpleListModule2.d;
                                    if (recyclerView != null) {
                                        recyclerView.setVisibility(8);
                                    }
                                }
                            } else {
                                DmtStatusView dmtStatusView2 = mateSimpleListModule2.f;
                                if (dmtStatusView2 != null) {
                                    dmtStatusView2.setVisibility(8);
                                }
                                RecyclerView recyclerView2 = mateSimpleListModule2.d;
                                if (recyclerView2 != null) {
                                    recyclerView2.setVisibility(0);
                                }
                            }
                        } else {
                            DmtStatusView dmtStatusView3 = mateSimpleListModule2.f;
                            if (dmtStatusView3 != null) {
                                dmtStatusView3.showError();
                            }
                            RecyclerView recyclerView3 = mateSimpleListModule2.d;
                            if (recyclerView3 != null) {
                                recyclerView3.setVisibility(8);
                            }
                        }
                    } else {
                        DmtStatusView dmtStatusView4 = mateSimpleListModule2.f;
                        if (dmtStatusView4 != null) {
                            dmtStatusView4.showLoading();
                        }
                        RecyclerView recyclerView4 = mateSimpleListModule2.d;
                        if (recyclerView4 != null) {
                            recyclerView4.setVisibility(8);
                        }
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
