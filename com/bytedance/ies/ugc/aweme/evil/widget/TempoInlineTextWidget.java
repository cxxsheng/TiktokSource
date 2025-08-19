package com.bytedance.ies.ugc.aweme.evil.widget;

import X.AbstractC1868520ycB;
import X.C1871860yhZ;
import X.C1871930yhg;
import X.InterfaceC1868440yc3;
import X.InterfaceC1868470yc6;
import X.InterfaceC1868480yc7;
import X.InterfaceC1868530ycC;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoInlineTextWidget;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoInlineTextWidget extends AbstractC1868520ycB {
    @Override // X.AbstractC1868520ycB
    public final boolean LIZJ() {
        return false;
    }

    public TempoInlineTextWidget() {
        super("inline-text");
    }

    @Override // X.AbstractC1868520ycB
    public final void LIZLLL() {
        LJIIIIZZ("text-decoration", new InterfaceC1868480yc7() { // from class: X.0yhb
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidget tempoInlineTextWidget = this.LIZ;
                Object objLJIJJLI = holder.LJIJJLI();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 19);
                tempoInlineTextWidget.getClass();
                TempoInlineTextWidget.LJIIJ(objLJIJJLI, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIIZZ("font-weight", new InterfaceC1868480yc7() { // from class: X.0yhc
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidget tempoInlineTextWidget = this.LIZ;
                Object objLJIJJLI = holder.LJIJJLI();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 20);
                tempoInlineTextWidget.getClass();
                TempoInlineTextWidget.LJIIJ(objLJIJJLI, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIIZZ("background-color", new InterfaceC1868480yc7() { // from class: X.0yhd
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidget tempoInlineTextWidget = this.LIZ;
                Object objLJIJJLI = holder.LJIJJLI();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 21);
                tempoInlineTextWidget.getClass();
                TempoInlineTextWidget.LJIIJ(objLJIJJLI, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIIZZ("color", new InterfaceC1868480yc7() { // from class: X.0yhe
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidget tempoInlineTextWidget = this.LIZ;
                Object objLJIJJLI = holder.LJIJJLI();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 22);
                tempoInlineTextWidget.getClass();
                TempoInlineTextWidget.LJIIJ(objLJIJJLI, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIIZZ("font-size", new InterfaceC1868470yc6() { // from class: X.0yha
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidget tempoInlineTextWidget = this.LIZ;
                Object objLJIJJLI = holder.LJIJJLI();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(d, 223);
                tempoInlineTextWidget.getClass();
                TempoInlineTextWidget.LJIIJ(objLJIJJLI, aLambdaS921S0100000_37);
            }
        }, new InterfaceC1868440yc3() { // from class: X.0yi6
            @Override // X.InterfaceC1868440yc3
            public final Object call(String str, Object obj) {
                double d;
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                TempoUnit tempoUnitLIZIZ = C1872210yi8.LIZIZ(obj, AFLambdaS395S0000000_37.get$arr$(27));
                if (tempoUnitLIZIZ != null) {
                    d = tempoUnitLIZIZ.LIZ;
                } else {
                    d = 0.0d;
                }
                return Double.valueOf(d);
            }
        });
        LJII("onClick", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.TempoInlineTextWidget$initWidget$7
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                TempoInlineTextWidget tempoInlineTextWidget = this.LIZ;
                Object objLJIJJLI = holder.LJIJJLI();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(action, (Function0<Unit>) 224);
                tempoInlineTextWidget.getClass();
                TempoInlineTextWidget.LJIIJ(objLJIJJLI, aLambdaS921S0100000_37);
            }
        });
        AbstractC1868520ycB.LJI(this, "text", new InterfaceC1868480yc7() { // from class: X.0yhf
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineTextWidget tempoInlineTextWidget = this.LIZ;
                Object objLJIJJLI = holder.LJIJJLI();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 23);
                tempoInlineTextWidget.getClass();
                TempoInlineTextWidget.LJIIJ(objLJIJJLI, aLambdaS88S1000000_37);
            }
        });
    }

    @Override // X.AbstractC1868520ycB
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1871930yhg(new C1871860yhZ(), context, this);
    }

    public static void LJIIJ(Object obj, Function1 function1) {
        if (obj instanceof C1871860yhZ) {
            function1.invoke(obj);
        }
    }
}
