package com.bytedance.locallife.tempo2.widget;

import X.AbstractC1870190yes;
import X.AbstractC1870310yf4;
import X.C1870970yg8;
import X.C1871710yhK;
import X.InterfaceC1869870yeM;
import X.InterfaceC1869990yeY;
import X.InterfaceC1870000yeZ;
import X.InterfaceC1870020yeb;
import X.InterfaceC1870330yf6;
import X.InterfaceC1870350yf8;
import android.content.Context;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.widget.TempoInlineImageWidgetBuilder;
import com.bytedance.locallife.tempo2.widget.TempoUnit;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoInlineImageWidgetBuilder extends AbstractC1870310yf4 {
    @Override // X.AbstractC1870310yf4
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.AbstractC1870310yf4
    public final void LIZLLL() {
        LJIIIZ("margin-left", new InterfaceC1870000yeZ() { // from class: X.0yhS
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineImageWidgetBuilder tempoInlineImageWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(d, 296);
                tempoInlineImageWidgetBuilder.getClass();
                TempoInlineImageWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS921S0100000_37);
            }
        }, new InterfaceC1869870yeM() { // from class: X.0yiP
            @Override // X.InterfaceC1869870yeM
            public final Object LIZIZ(C1869320ydT c1869320ydT, String str, Object obj) {
                double d;
                Intrinsics.checkNotNullParameter(c1869320ydT, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
                TempoUnit tempoUnitLIZIZ = C1872440yiV.LIZIZ(obj, AFLambdaS395S0000000_37.get$arr$(47));
                if (tempoUnitLIZIZ != null) {
                    d = tempoUnitLIZIZ.LIZ;
                } else {
                    d = 0.0d;
                }
                return Double.valueOf(d);
            }
        });
        LJIIIZ("margin-right", new InterfaceC1870000yeZ() { // from class: X.0yhT
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineImageWidgetBuilder tempoInlineImageWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(d, 300);
                tempoInlineImageWidgetBuilder.getClass();
                TempoInlineImageWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS921S0100000_37);
            }
        }, new InterfaceC1869870yeM() { // from class: X.0yiQ
            @Override // X.InterfaceC1869870yeM
            public final Object LIZIZ(C1869320ydT c1869320ydT, String str, Object obj) {
                double d;
                Intrinsics.checkNotNullParameter(c1869320ydT, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
                TempoUnit tempoUnitLIZIZ = C1872440yiV.LIZIZ(obj, AFLambdaS395S0000000_37.get$arr$(47));
                if (tempoUnitLIZIZ != null) {
                    d = tempoUnitLIZIZ.LIZ;
                } else {
                    d = 0.0d;
                }
                return Double.valueOf(d);
            }
        });
        LJIIIZ("width", new InterfaceC1870020yeb() { // from class: X.0yhx
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineImageWidgetBuilder tempoInlineImageWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 26);
                tempoInlineImageWidgetBuilder.getClass();
                TempoInlineImageWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIZ("height", new InterfaceC1870020yeb() { // from class: X.0yhy
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineImageWidgetBuilder tempoInlineImageWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 27);
                tempoInlineImageWidgetBuilder.getClass();
                TempoInlineImageWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIZ("auto-size", new InterfaceC1869990yeY() { // from class: X.0yi2
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder nodeHolder) {
                Intrinsics.checkNotNullParameter(nodeHolder, "<anonymous parameter 1>");
            }
        }, null);
        LJIIIZ("vertical-align", new InterfaceC1870020yeb() { // from class: X.0yhz
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineImageWidgetBuilder tempoInlineImageWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 28);
                tempoInlineImageWidgetBuilder.getClass();
                TempoInlineImageWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS88S1000000_37);
            }
        }, null);
        AbstractC1870310yf4.LJIIJ(this, new String[]{"border-radius", "border-top-left-radius", "border-top-right-radius", "border-bottom-right-radius", "border-bottom-left-radius"}, new InterfaceC1870350yf8() { // from class: X.0yi0
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Object obj, NodeHolder holder) {
                List value = (List) obj;
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineImageWidgetBuilder tempoInlineImageWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(value, 301);
                tempoInlineImageWidgetBuilder.getClass();
                TempoInlineImageWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS921S0100000_37);
            }
        });
        LJIIIZ("border", new InterfaceC1870020yeb() { // from class: X.0yi1
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
            }
        }, null);
        AbstractC1870310yf4.LJII(this, "src", new InterfaceC1870020yeb() { // from class: X.0yhw
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineImageWidgetBuilder tempoInlineImageWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 25);
                tempoInlineImageWidgetBuilder.getClass();
                TempoInlineImageWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS88S1000000_37);
            }
        });
        LJIIIIZZ("onClick", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoInlineImageWidgetBuilder$initWidget$12
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                TempoInlineImageWidgetBuilder tempoInlineImageWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(action, (Function1<? super Exception, Unit>) 297);
                tempoInlineImageWidgetBuilder.getClass();
                TempoInlineImageWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS921S0100000_37);
            }
        });
        LJIIIIZZ("onLoadFailed", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoInlineImageWidgetBuilder$initWidget$13
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoInlineImageWidgetBuilder tempoInlineImageWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(function, (Function1<? super Exception, Unit>) 298);
                tempoInlineImageWidgetBuilder.getClass();
                TempoInlineImageWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS921S0100000_37);
            }
        });
        LJIIIIZZ("onLoadSuccess", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoInlineImageWidgetBuilder$initWidget$14
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoInlineImageWidgetBuilder tempoInlineImageWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(function, (Function1<? super Exception, Unit>) 299);
                tempoInlineImageWidgetBuilder.getClass();
                TempoInlineImageWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS921S0100000_37);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoInlineImageWidgetBuilder(AbstractC1870190yes engine) {
        super("inline-image");
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.AbstractC1870310yf4
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1870970yg8(new C1871710yhK(context), context, this);
    }

    public static void LJIIJJI(Object obj, Function1 function1) {
        if (obj instanceof C1871710yhK) {
            function1.invoke(obj);
        }
    }
}
