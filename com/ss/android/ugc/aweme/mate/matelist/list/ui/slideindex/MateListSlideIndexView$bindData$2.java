package com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex;

import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM;
import com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.MateListSlideIndexView$observeSortResult$2$1;
import java.util.List;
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
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.MateListSlideIndexView$bindData$2", f = "MateListSlideIndexView.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListSlideIndexView$bindData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MateListSimpleSortVM $mateListSimpleSortVM;
    public int label;
    public final /* synthetic */ MateListSlideIndexView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListSlideIndexView$bindData$2(MateListSlideIndexView mateListSlideIndexView, MateListSimpleSortVM mateListSimpleSortVM, Continuation<? super MateListSlideIndexView$bindData$2> continuation) {
        super(2, continuation);
        this.this$0 = mateListSlideIndexView;
        this.$mateListSimpleSortVM = mateListSimpleSortVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListSlideIndexView$bindData$2(this.this$0, this.$mateListSimpleSortVM, continuation);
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
            MateListSimpleSortVM mateListSimpleSortVM = this.$mateListSimpleSortVM;
            this.label = 1;
            mateListSlideIndexView.getClass();
            Object objCollect = mateListSimpleSortVM.c.collect(new FlowCollector() { // from class: X.0EYs
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new MateListSlideIndexView$observeSortResult$2$1(mateListSlideIndexView, (List) obj2, null), continuation);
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
