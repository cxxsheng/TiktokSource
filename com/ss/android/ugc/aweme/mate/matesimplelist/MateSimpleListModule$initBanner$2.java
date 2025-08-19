package com.ss.android.ugc.aweme.mate.matesimplelist;

import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.ss.android.ugc.aweme.mate.list.MateListState;
import com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$special$$inlined$mapNotNull$2;
import com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListOtherVM;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matesimplelist.MateSimpleListModule$initBanner$2", f = "MateSimpleListModule.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateSimpleListModule$initBanner$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateSimpleListModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSimpleListModule$initBanner$2(MateSimpleListModule mateSimpleListModule, Continuation<? super MateSimpleListModule$initBanner$2> continuation) {
        super(2, continuation);
        this.this$0 = mateSimpleListModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateSimpleListModule$initBanner$2(this.this$0, continuation);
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
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0FFB
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    if (obj2 == MateListState.Content) {
                        MateSimpleListOtherVM mateSimpleListOtherVM = (MateSimpleListOtherVM) mateSimpleListModule.i.getValue();
                        if (mateSimpleListOtherVM != null && ((Boolean) mateSimpleListOtherVM.d.getValue()).booleanValue() && mateSimpleListOtherVM.b.getValue() == null) {
                            EzListAdapter.LLLLLLJ((C859030XgA) mateSimpleListModule.j.getValue(), true);
                        }
                    } else {
                        EzListAdapter.LLLLLLJ((C859030XgA) mateSimpleListModule.j.getValue(), false);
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
