package com.relax.relaxframework;

import X.C947770af6;
import X.C948880agt;
import X.InterfaceC949680aiB;
import com.bytedance.rts.foundation.Promise;
import com.relax.runtime.gen.CommonCallback;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS296S0300000_22;
import kotlin.jvm.internal.ALambdaS90S1300000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class RxAttributedElementImpl extends RxElementImpl {
    public final RelaxInstance LIZJ;

    public final void LJIJI(ArrayList<InterfaceC949680aiB> modifiers) {
        Intrinsics.checkNotNullParameter(modifiers, "modifiers");
        RelaxFrameworkKt.LJJ(modifiers, this.LIZ);
    }

    public final void LJIIJJI(final Function1<? super ExposureEvent, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        C948880agt.LIZ(this.LIZ, RelaxFrameworkKt.LJIIIZ, EventKey.Appear.getValue(), new CommonCallback() { // from class: X.0ag3
            @Override // com.relax.runtime.gen.CommonCallback
            public final void invoke(Object obj) {
                Function1 function1 = handler;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.relax.relaxframework.ExposureEvent{ com.relax.relaxframework.RelaxFrameworkKt.CommonEvent_Appear }");
                function1.invoke(obj);
            }
        }, "{\"type\":\"class\",\"class\":\"com.relax.relaxframework.ExposureEvent\",\"fields\":{\"detail\":{\"type\":\"class\",\"class\":\"com.relax.relaxframework.ExposureEventDetail\",\"fields\":{\"sign\":{\"type\":\"primitive\",\"class\":\"int32\",\"name\":\"sign\",\"index\":0},\"exposureID\":{\"type\":\"primitive\",\"class\":\"string\",\"name\":\"exposureID\",\"index\":1},\"exposureScene\":{\"type\":\"primitive\",\"class\":\"string\",\"name\":\"exposureScene\",\"index\":2}},\"index\":0},\"type\":{\"type\":\"primitive\",\"class\":\"string\",\"name\":\"type\",\"index\":1},\"timestamp\":{\"type\":\"primitive\",\"class\":\"int64\",\"name\":\"timestamp\",\"index\":2},\"target\":{\"type\":\"primitive\",\"class\":\"rptr\",\"name\":\"target\",\"index\":3},\"currentTarget\":{\"type\":\"primitive\",\"class\":\"rptr\",\"name\":\"currentTarget\",\"index\":4}}}");
    }

    public final void LJIIL(final Function1<? super LayoutEvent, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        C948880agt.LIZ(this.LIZ, RelaxFrameworkKt.LJIIIZ, EventKey.LayoutChange.getValue(), new CommonCallback() { // from class: X.0ag4
            @Override // com.relax.runtime.gen.CommonCallback
            public final void invoke(Object obj) {
                Function1 function1 = handler;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.relax.relaxframework.LayoutEvent{ com.relax.relaxframework.RelaxFrameworkKt.CommonEvent_LayoutChange }");
                function1.invoke(obj);
            }
        }, "{\"type\":\"class\",\"class\":\"com.relax.relaxframework.LayoutEvent\",\"fields\":{\"detail\":{\"type\":\"class\",\"class\":\"com.relax.relaxframework.LayoutEventDetail\",\"fields\":{\"top\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"top\",\"index\":0},\"bottom\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"bottom\",\"index\":1},\"left\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"left\",\"index\":2},\"right\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"right\",\"index\":3},\"width\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"width\",\"index\":4},\"height\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"height\",\"index\":5}},\"index\":0},\"type\":{\"type\":\"primitive\",\"class\":\"string\",\"name\":\"type\",\"index\":1},\"timestamp\":{\"type\":\"primitive\",\"class\":\"int64\",\"name\":\"timestamp\",\"index\":2},\"target\":{\"type\":\"primitive\",\"class\":\"rptr\",\"name\":\"target\",\"index\":3},\"currentTarget\":{\"type\":\"primitive\",\"class\":\"rptr\",\"name\":\"currentTarget\",\"index\":4}}}");
    }

    public final void LJIILIIL(Function1<? super TapEvent, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        C948880agt.LIZ(this.LIZ, RelaxFrameworkKt.LJIIIZ, EventKey.Tap.getValue(), new C947770af6(handler), "{\"type\":\"class\",\"class\":\"com.relax.relaxframework.TapEvent\",\"fields\":{\"changedTouches\":{\"type\":\"array\",\"dim\":1,\"class\":\"com.relax.relaxframework.TouchEventDetailTouches\",\"fields\":{\"identifier\":{\"type\":\"primitive\",\"class\":\"int32\",\"name\":\"identifier\",\"index\":0},\"x\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"x\",\"index\":1},\"y\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"y\",\"index\":2},\"clientX\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"clientX\",\"index\":3},\"clientY\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"clientY\",\"index\":4},\"pageX\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"pageX\",\"index\":5},\"pageY\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"pageY\",\"index\":6}},\"index\":0},\"touches\":{\"type\":\"array\",\"dim\":1,\"class\":\"com.relax.relaxframework.TouchEventDetailTouches\",\"fields\":{\"identifier\":{\"type\":\"primitive\",\"class\":\"int32\",\"name\":\"identifier\",\"index\":0},\"x\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"x\",\"index\":1},\"y\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"y\",\"index\":2},\"clientX\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"clientX\",\"index\":3},\"clientY\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"clientY\",\"index\":4},\"pageX\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"pageX\",\"index\":5},\"pageY\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"pageY\",\"index\":6}},\"index\":1},\"detail\":{\"type\":\"class\",\"class\":\"com.relax.relaxframework.TouchEventDetail\",\"fields\":{\"x\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"x\",\"index\":0},\"y\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"y\",\"index\":1}},\"index\":2},\"type\":{\"type\":\"primitive\",\"class\":\"string\",\"name\":\"type\",\"index\":3},\"timestamp\":{\"type\":\"primitive\",\"class\":\"int64\",\"name\":\"timestamp\",\"index\":4},\"target\":{\"type\":\"primitive\",\"class\":\"rptr\",\"name\":\"target\",\"index\":5},\"currentTarget\":{\"type\":\"primitive\",\"class\":\"rptr\",\"name\":\"currentTarget\",\"index\":6}}}");
    }

    public final void LJIILJJIL(ElementAttribute key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJIJJ(key, i, AttributeNumberValuePattern.INT);
    }

    public final void LJIILL(ElementAttribute key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LJIJJLI(key, value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RxAttributedElementImpl(RxElementTagName tag, long j) {
        RelaxInstance relaxInstance;
        super(tag, j);
        Intrinsics.checkNotNullParameter(tag, "tag");
        OwnerImpl ownerImpl = OwnerImpl.LJFF;
        if (ownerImpl != null) {
            relaxInstance = ownerImpl.LIZIZ;
        } else {
            relaxInstance = null;
        }
        this.LIZJ = relaxInstance;
    }

    public final void LJIILLIIL(ElementAttribute key, boolean z) {
        double d;
        Intrinsics.checkNotNullParameter(key, "key");
        if (z) {
            d = 1.0d;
        } else {
            d = 0.0d;
        }
        LJIJJ(key, d, AttributeNumberValuePattern.BOOLEAN);
    }

    public final void LJIIZILJ(ElementAttribute key, Function0<Integer> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        RelaxFrameworkKt.LJIJI(new ALambdaS296S0300000_22((Function0) value, (Function0<Double>) this, (RxAttributedElementImpl) key, (ElementAttribute) 73));
    }

    public final void LJIJ(ElementAttribute key, Function0<String> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        RelaxFrameworkKt.LJIJI(new ALambdaS296S0300000_22((Function0) value, (Function0<Double>) this, (RxAttributedElementImpl) key, (ElementAttribute) 74));
    }

    public final void LJIJJLI(ElementAttribute key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        long j = this.LIZ;
        int value2 = key.getValue();
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJJLIIIJJIZ(value2, j, value);
    }

    public final Promise LIZLLL(Object obj, Object obj2, String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return (Promise) RelaxFrameworkKt.LJJIIZ(this.LIZJ, new ALambdaS90S1300000_22(this, obj, methodName, obj2, 1));
    }

    public final void LJIJJ(ElementAttribute key, double d, AttributeNumberValuePattern pattern) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        long j = this.LIZ;
        int value = key.getValue();
        int value2 = pattern.getValue();
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJJLIIIJILLIZJL(value, value2, j, d);
    }
}
