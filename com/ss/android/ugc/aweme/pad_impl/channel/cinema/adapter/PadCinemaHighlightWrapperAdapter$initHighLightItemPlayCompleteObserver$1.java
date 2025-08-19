package com.ss.android.ugc.aweme.pad_impl.channel.cinema.adapter;

import X.C109X;
import X.C10CA;
import X.C192414109h;
import android.util.TypedValue;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt__MathJVMKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.adapter.PadCinemaHighlightWrapperAdapter$initHighLightItemPlayCompleteObserver$1", f = "PadCinemaHighlightWrapperAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class PadCinemaHighlightWrapperAdapter$initHighLightItemPlayCompleteObserver$1 extends SuspendLambda implements Function2<Pair<? extends Integer, ? extends Boolean>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C10CA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadCinemaHighlightWrapperAdapter$initHighLightItemPlayCompleteObserver$1(C10CA c10ca, Continuation<? super PadCinemaHighlightWrapperAdapter$initHighLightItemPlayCompleteObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = c10ca;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PadCinemaHighlightWrapperAdapter$initHighLightItemPlayCompleteObserver$1 padCinemaHighlightWrapperAdapter$initHighLightItemPlayCompleteObserver$1 = new PadCinemaHighlightWrapperAdapter$initHighLightItemPlayCompleteObserver$1(this.this$0, continuation);
        padCinemaHighlightWrapperAdapter$initHighLightItemPlayCompleteObserver$1.L$0 = obj;
        return padCinemaHighlightWrapperAdapter$initHighLightItemPlayCompleteObserver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Pair<? extends Integer, ? extends Boolean> pair, Continuation<? super Unit> continuation) {
        return invoke2((Pair<Integer, Boolean>) pair, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Pair<Integer, Boolean> pair, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Pair pair = (Pair) this.L$0;
            if (((Boolean) pair.getSecond()).booleanValue()) {
                OScrollStateHelper oScrollStateHelper = this.this$0.T;
                if (oScrollStateHelper != null) {
                    oScrollStateHelper.LJ(CardContextState.TriggerReason.LIFECYCLE);
                }
                C10CA c10ca = this.this$0;
                c10ca.getClass();
                try {
                    RecyclerView.LayoutManager layoutManager = c10ca.x.getLayoutManager();
                    if ((layoutManager instanceof GridLayoutManager) && ((GridLayoutManager) layoutManager) != null) {
                        int iIntValue = ((Number) pair.getFirst()).intValue() - c10ca.E;
                        int iLIZ = C192414109h.LIZ();
                        if (iIntValue % iLIZ == iLIZ - 1) {
                            c10ca.x.smoothScrollBy(0, C192414109h.LJ + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.ada.pad31", "scr1tnexcarit", "java/lang/Exception", ProfileManager.VERSION);
                    C109X.LIZIZ("PadCinemaHighlightWrapperAdapter", "cannot scroll to Next");
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
