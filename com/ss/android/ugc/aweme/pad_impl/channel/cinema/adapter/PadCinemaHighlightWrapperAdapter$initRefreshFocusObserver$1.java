package com.ss.android.ugc.aweme.pad_impl.channel.cinema.adapter;

import X.C10CA;
import X.C2204321B8x;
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
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.adapter.PadCinemaHighlightWrapperAdapter$initRefreshFocusObserver$1", f = "PadCinemaHighlightWrapperAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class PadCinemaHighlightWrapperAdapter$initRefreshFocusObserver$1 extends SuspendLambda implements Function2<Pair<? extends String, ? extends Integer>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C10CA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadCinemaHighlightWrapperAdapter$initRefreshFocusObserver$1(C10CA c10ca, Continuation<? super PadCinemaHighlightWrapperAdapter$initRefreshFocusObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = c10ca;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PadCinemaHighlightWrapperAdapter$initRefreshFocusObserver$1 padCinemaHighlightWrapperAdapter$initRefreshFocusObserver$1 = new PadCinemaHighlightWrapperAdapter$initRefreshFocusObserver$1(this.this$0, continuation);
        padCinemaHighlightWrapperAdapter$initRefreshFocusObserver$1.L$0 = obj;
        return padCinemaHighlightWrapperAdapter$initRefreshFocusObserver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Pair<? extends String, ? extends Integer> pair, Continuation<? super Unit> continuation) {
        return invoke2((Pair<String, Integer>) pair, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Pair<String, Integer> pair, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Pair pair = (Pair) this.L$0;
            C2204321B8x c2204321B8x = this.this$0.U;
            String str = (String) pair.getFirst();
            c2204321B8x.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c2204321B8x.LIZIZ = str;
            this.this$0.U.LIZJ = ((Number) pair.getSecond()).intValue();
            OScrollStateHelper oScrollStateHelper = this.this$0.T;
            if (oScrollStateHelper != null) {
                oScrollStateHelper.LJ(CardContextState.TriggerReason.LIFECYCLE);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
