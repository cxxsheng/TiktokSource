package com.relax.relaxframework;

import X.InterfaceC500160Jch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RxLottieImpl extends RxAttributedElementImpl implements InterfaceC500160Jch {
    /* JADX WARN: Illegal instructions before constructor call */
    public RxLottieImpl() {
        RxElementTagName rxElementTagName = RxElementTagName.Lottie;
        RelaxInstance.Companion.getClass();
        super(rxElementTagName, RelaxInstance.currentInstance.getRendererFunction().LJJII());
    }

    @Override // X.InterfaceC499850JcC
    public final void LIZJ(final Function1<? super Integer, Unit> commonCallback) {
        Intrinsics.checkNotNullParameter(commonCallback, "commonCallback");
        LIZLLL(null, "{\"type\":\"tuple\",\"class\":\"[int32]\",\"fields\":{\"0\":{\"type\":\"primitive\",\"class\":\"int32\"}}}", "play").then(new Function1<Object[], Object[]>() { // from class: com.relax.relaxframework.RxLottieImpl$play$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object[] invoke(Object[] objArr) {
                Object[] value = objArr;
                Intrinsics.checkNotNullParameter(value, "value");
                Function1<Integer, Unit> function1 = commonCallback;
                Object obj = value[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                function1.invoke(obj);
                return value;
            }
        }, null);
    }
}
