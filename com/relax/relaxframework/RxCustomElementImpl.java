package com.relax.relaxframework;

import X.InterfaceC774630UKc;
import com.relax.runtime.gen.CommonCallback;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS151S1200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RxCustomElementImpl extends RxAttributedElementImpl implements InterfaceC774630UKc {
    /* JADX WARN: Illegal instructions before constructor call */
    public RxCustomElementImpl(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        RxElementTagName rxElementTagName = RxElementTagName.Custom;
        RelaxInstance.Companion.getClass();
        super(rxElementTagName, RelaxInstance.currentInstance.getRendererFunction().LJIIIIZZ(name));
    }

    public final void LJIL(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        long j = this.LIZ;
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJJLIIIJL(j, key, value);
    }

    public final void LJJ(String key, Function0<String> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        RelaxFrameworkKt.LJIJI(new ALambdaS151S1200000_22((Function0) value, (Function0<String>) this, (RxCustomElementImpl) key, (String) 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0ahe] */
    public static void LJJI(RxCustomElementImpl rxCustomElementImpl, String eventType, String eventName, final Function1 commonCallBack) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(commonCallBack, "commonCallBack");
        long j = rxCustomElementImpl.LIZ;
        ?? r5 = new CommonCallback() { // from class: X.0ahe
            @Override // com.relax.runtime.gen.CommonCallback
            public final void invoke(Object obj) {
                Function1 tmp0 = commonCallBack;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                tmp0.invoke(obj);
            }
        };
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LIZIZ(j, eventType, eventName, r5, null);
    }
}
