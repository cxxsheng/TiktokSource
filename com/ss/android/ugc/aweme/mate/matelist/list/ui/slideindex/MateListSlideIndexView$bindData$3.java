package com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.mate.list.MateListState;
import com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM;
import com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$special$$inlined$mapNotNull$2;
import com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.MateListSlideIndexView$observePageState$2$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.MateListSlideIndexView$bindData$3", f = "MateListSlideIndexView.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListSlideIndexView$bindData$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MateListDataVM $dataViewModel;
    public int label;
    public final /* synthetic */ MateListSlideIndexView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListSlideIndexView$bindData$3(MateListSlideIndexView mateListSlideIndexView, MateListDataVM mateListDataVM, Continuation<? super MateListSlideIndexView$bindData$3> continuation) {
        super(2, continuation);
        this.this$0 = mateListSlideIndexView;
        this.$dataViewModel = mateListDataVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListSlideIndexView$bindData$3(this.this$0, this.$dataViewModel, continuation);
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
            final MateListSlideIndexView mateListSlideIndexView = this.this$0;
            MateListDataVM mateListDataVM = this.$dataViewModel;
            this.label = 1;
            mateListSlideIndexView.getClass();
            Object objCollect = FlowKt.distinctUntilChanged(new MateListDataVM$special$$inlined$mapNotNull$2(mateListDataVM.h)).collect(new FlowCollector() { // from class: X.0EZ3
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new MateListSlideIndexView$observePageState$2$1((MateListState) obj2, mateListSlideIndexView, null), continuation);
                    if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return Unit.INSTANCE;
                    }
                    return objWithContext;
                }
            }, this);
            if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCollect = Unit.INSTANCE;
            }
            if (objCollect == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
