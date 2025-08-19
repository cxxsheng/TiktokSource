package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import X.C1740780vI9;
import X.C1741070vIc;
import X.C1742010vK8;
import X.InterfaceC1742080vKF;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelProxy$1", f = "EmoticonPanelProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class EmoticonPanelProxy$1 extends SuspendLambda implements Function2<C1741070vIc, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1740780vI9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmoticonPanelProxy$1(C1740780vI9 c1740780vI9, Continuation<? super EmoticonPanelProxy$1> continuation) {
        super(2, continuation);
        this.this$0 = c1740780vI9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmoticonPanelProxy$1 emoticonPanelProxy$1 = new EmoticonPanelProxy$1(this.this$0, continuation);
        emoticonPanelProxy$1.L$0 = obj;
        return emoticonPanelProxy$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1741070vIc c1741070vIc, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1741070vIc, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1741070vIc c1741070vIc = (C1741070vIc) this.L$0;
            if (c1741070vIc == null) {
                return Unit.INSTANCE;
            }
            if (!c1741070vIc.LIZJ.LIZ) {
                return Unit.INSTANCE;
            }
            Iterator<InterfaceC1742080vKF> it = this.this$0.LJ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(Intrinsics.areEqual(c1741070vIc.LIZJ, C1742010vK8.LIZIZ), c1741070vIc.LIZ);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
