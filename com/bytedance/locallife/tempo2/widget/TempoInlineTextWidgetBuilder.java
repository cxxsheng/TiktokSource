package com.bytedance.locallife.tempo2.widget;

import X.AbstractC1870310yf4;
import X.C1870970yg8;
import X.C1871700yhJ;
import X.InterfaceC1869870yeM;
import X.InterfaceC1869990yeY;
import X.InterfaceC1870000yeZ;
import X.InterfaceC1870020yeb;
import X.InterfaceC1870330yf6;
import X.InterfaceC1870340yf7;
import android.content.Context;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.widget.TempoInlineTextWidgetBuilder;
import com.bytedance.locallife.tempo2.widget.TempoUnit;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoInlineTextWidgetBuilder extends AbstractC1870310yf4 {
    @Override // X.AbstractC1870310yf4
    public final boolean LIZJ() {
        return false;
    }

    public TempoInlineTextWidgetBuilder() {
        super("inline-text");
    }

    @Override // X.AbstractC1870310yf4
    public final void LIZLLL() {
        LJIIIZ("text-decoration", new InterfaceC1870020yeb() { // from class: X.0yhV
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidgetBuilder tempoInlineTextWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 29);
                tempoInlineTextWidgetBuilder.getClass();
                TempoInlineTextWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIZ("margin-left", new InterfaceC1870000yeZ() { // from class: X.0yhQ
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidgetBuilder tempoInlineTextWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(d, 303);
                tempoInlineTextWidgetBuilder.getClass();
                TempoInlineTextWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS921S0100000_37);
            }
        }, new InterfaceC1869870yeM() { // from class: X.0yiS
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
        LJIIIZ("margin-right", new InterfaceC1870000yeZ() { // from class: X.0yhR
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidgetBuilder tempoInlineTextWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(d, 304);
                tempoInlineTextWidgetBuilder.getClass();
                TempoInlineTextWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS921S0100000_37);
            }
        }, new InterfaceC1869870yeM() { // from class: X.0yiT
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
        AbstractC1870310yf4.LJIIJ(this, new String[]{"font-family", "font-weight"}, new InterfaceC1870340yf7() { // from class: X.0yhI
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Object obj, NodeHolder holder) {
                List value = (List) obj;
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidgetBuilder tempoInlineTextWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS510S0200000_37 aLambdaS510S0200000_37 = new ALambdaS510S0200000_37(value, (List<Pair<String, Boolean>>) holder, (NodeHolder) 51);
                tempoInlineTextWidgetBuilder.getClass();
                TempoInlineTextWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS510S0200000_37);
            }
        });
        LJIIIZ("background-color", new InterfaceC1870020yeb() { // from class: X.0yhW
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidgetBuilder tempoInlineTextWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 31);
                tempoInlineTextWidgetBuilder.getClass();
                TempoInlineTextWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIZ("color", new InterfaceC1870020yeb() { // from class: X.0yhX
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidgetBuilder tempoInlineTextWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 32);
                tempoInlineTextWidgetBuilder.getClass();
                TempoInlineTextWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIZ("font-size", new InterfaceC1870000yeZ() { // from class: X.0yhM
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidgetBuilder tempoInlineTextWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS510S0200000_37 aLambdaS510S0200000_37 = new ALambdaS510S0200000_37(d, holder, 52);
                tempoInlineTextWidgetBuilder.getClass();
                TempoInlineTextWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS510S0200000_37);
            }
        }, new InterfaceC1869870yeM() { // from class: X.0yiR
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
        LJIIIIZZ("onClick", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoInlineTextWidgetBuilder$initWidget$11
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                TempoInlineTextWidgetBuilder tempoInlineTextWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(action, (Function1<? super Exception, Unit>) 302);
                tempoInlineTextWidgetBuilder.getClass();
                TempoInlineTextWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS921S0100000_37);
            }
        });
        AbstractC1870310yf4.LJII(this, "enable-font-scaling", new InterfaceC1869990yeY() { // from class: X.0yhN
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidgetBuilder tempoInlineTextWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS510S0200000_37 aLambdaS510S0200000_37 = new ALambdaS510S0200000_37(bool, holder, 50);
                tempoInlineTextWidgetBuilder.getClass();
                TempoInlineTextWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS510S0200000_37);
            }
        });
        AbstractC1870310yf4.LJII(this, "text", new InterfaceC1870020yeb() { // from class: X.0yhU
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidgetBuilder tempoInlineTextWidgetBuilder = this.LIZ;
                Object objLJIILJJIL = holder.LJIILJJIL();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 30);
                tempoInlineTextWidgetBuilder.getClass();
                TempoInlineTextWidgetBuilder.LJIIJJI(objLJIILJJIL, aLambdaS88S1000000_37);
            }
        });
    }

    @Override // X.AbstractC1870310yf4
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1870970yg8(new C1871700yhJ(), context, this);
    }

    public static void LJIIJJI(Object obj, Function1 function1) {
        if (obj instanceof C1871700yhJ) {
            function1.invoke(obj);
        }
    }
}
