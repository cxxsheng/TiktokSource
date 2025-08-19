package com.ss.android.ugc.aweme.emoji.emoticonpanel.indicator;

import X.C1740420vHZ;
import X.C1741230vIs;
import X.InterfaceC1741420vJB;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.indicator.EmoticonIndicator$setup$4", f = "EmoticonIndicator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class EmoticonIndicator$setup$4 extends SuspendLambda implements Function2<C1740420vHZ, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EmoticonIndicator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmoticonIndicator$setup$4(EmoticonIndicator emoticonIndicator, Continuation<? super EmoticonIndicator$setup$4> continuation) {
        super(2, continuation);
        this.this$0 = emoticonIndicator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmoticonIndicator$setup$4 emoticonIndicator$setup$4 = new EmoticonIndicator$setup$4(this.this$0, continuation);
        emoticonIndicator$setup$4.L$0 = obj;
        return emoticonIndicator$setup$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1740420vHZ c1740420vHZ, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1740420vHZ, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1740420vHZ c1740420vHZ = (C1740420vHZ) this.L$0;
            C1741230vIs c1741230vIsLIZLLL = this.this$0.LIZLLL();
            InterfaceC1741420vJB indicator = c1740420vHZ.LIZ;
            c1741230vIsLIZLLL.getClass();
            Intrinsics.checkNotNullParameter(indicator, "indicator");
            int iIndexOf = ((ArrayList) c1741230vIsLIZLLL.g).indexOf(indicator);
            if (iIndexOf > -1) {
                this.this$0.LIZLLL().notifyItemChanged(iIndexOf);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
