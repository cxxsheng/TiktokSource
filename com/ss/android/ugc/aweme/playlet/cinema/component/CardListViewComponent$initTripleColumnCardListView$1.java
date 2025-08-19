package com.ss.android.ugc.aweme.playlet.cinema.component;

import X.C1B1C;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.component.CardListViewComponent$initTripleColumnCardListView$1", f = "CardListViewComponent.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CardListViewComponent$initTripleColumnCardListView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C1B1C this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardListViewComponent$initTripleColumnCardListView$1(C1B1C c1b1c, Continuation<? super CardListViewComponent$initTripleColumnCardListView$1> continuation) {
        super(2, continuation);
        this.this$0 = c1b1c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardListViewComponent$initTripleColumnCardListView$1(this.this$0, continuation);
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
            MutableStateFlow mutableStateFlowLIZ = this.this$0.b.LIZ();
            final C1B1C c1b1c = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.1B1D
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    BreakPointUpdate breakPointUpdate = (BreakPointUpdate) obj2;
                    C1B1C c1b1c2 = c1b1c;
                    C2Feed c2Feed = c1b1c2.c;
                    if (c2Feed != null) {
                        C1B1C.LJIIIIZZ(c2Feed, breakPointUpdate);
                    }
                    C2Feed c2Feed2 = c1b1c2.c;
                    if (c2Feed2 != null) {
                        c1b1c2.LJIIIZ(c2Feed2, breakPointUpdate);
                    }
                    AppBarLayout appBarLayout = c1b1c2.d;
                    ViewGroup.LayoutParams layoutParams = null;
                    if (appBarLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appBarLayout, R.id.tni)) != null) {
                        layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.leftMargin = breakPointUpdate.getHorizontalBreakPoint().LIZIZ.LIZJ;
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlowLIZ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
