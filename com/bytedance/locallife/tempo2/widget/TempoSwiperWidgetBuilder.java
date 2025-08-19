package com.bytedance.locallife.tempo2.widget;

import X.AbstractC1870310yf4;
import X.C1872510yic;
import X.InterfaceC1869990yeY;
import X.InterfaceC1870000yeZ;
import X.InterfaceC1870330yf6;
import android.content.Context;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeSwiperViewHolder;
import com.bytedance.locallife.tempo2.widget.TempoSwiperWidgetBuilder;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoSwiperWidgetBuilder extends C1872510yic {
    public final boolean LJI;

    @Override // X.AbstractC1870310yf4
    public final boolean LIZIZ() {
        return this.LJI;
    }

    public TempoSwiperWidgetBuilder() {
        super("swiper");
        this.LJI = true;
    }

    @Override // X.C1872510yic, X.AbstractC1870310yf4
    public final void LIZLLL() {
        super.LIZLLL();
        AbstractC1870310yf4.LJII(this, "circular", new InterfaceC1869990yeY() { // from class: X.0yjW
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoSwiperWidgetBuilder tempoSwiperWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(bool, 305);
                tempoSwiperWidgetBuilder.getClass();
                TempoSwiperWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
        AbstractC1870310yf4.LJII(this, "vertical", new InterfaceC1869990yeY() { // from class: X.0ykj
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoSwiperWidgetBuilder tempoSwiperWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(bool, 306);
                tempoSwiperWidgetBuilder.getClass();
                TempoSwiperWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
        AbstractC1870310yf4.LJII(this, "autoplay", new InterfaceC1869990yeY() { // from class: X.0ykl
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoSwiperWidgetBuilder tempoSwiperWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(bool, 307);
                tempoSwiperWidgetBuilder.getClass();
                TempoSwiperWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
        AbstractC1870310yf4.LJII(this, "interval", new InterfaceC1870000yeZ() { // from class: X.0ykh
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoSwiperWidgetBuilder tempoSwiperWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(d, 308);
                tempoSwiperWidgetBuilder.getClass();
                TempoSwiperWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
        AbstractC1870310yf4.LJII(this, "touchable", new InterfaceC1869990yeY() { // from class: X.0ykk
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoSwiperWidgetBuilder tempoSwiperWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(bool, 309);
                tempoSwiperWidgetBuilder.getClass();
                TempoSwiperWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
        AbstractC1870310yf4.LJII(this, "duration", new InterfaceC1870000yeZ() { // from class: X.0yki
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoSwiperWidgetBuilder tempoSwiperWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(d, 310);
                tempoSwiperWidgetBuilder.getClass();
                TempoSwiperWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
        LJIIIIZZ("onScrollStart", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoSwiperWidgetBuilder$initWidget$7
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> aciton) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(aciton, "aciton");
                TempoSwiperWidgetBuilder tempoSwiperWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(aciton, (Function1<? super Exception, Unit>) 311);
                tempoSwiperWidgetBuilder.getClass();
                TempoSwiperWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
        LJIIIIZZ("onScrollEnd", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoSwiperWidgetBuilder$initWidget$8
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> aciton) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(aciton, "aciton");
                TempoSwiperWidgetBuilder tempoSwiperWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(aciton, (Function1<? super Exception, Unit>) 312);
                tempoSwiperWidgetBuilder.getClass();
                TempoSwiperWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
        LJIIIIZZ("onScroll", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoSwiperWidgetBuilder$initWidget$9
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> aciton) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(aciton, "aciton");
                TempoSwiperWidgetBuilder tempoSwiperWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(aciton, (Function1<? super Exception, Unit>) 313);
                tempoSwiperWidgetBuilder.getClass();
                TempoSwiperWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
    }

    @Override // X.AbstractC1870310yf4
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NodeSwiperViewHolder(context, this);
    }

    public static void LJIILIIL(NodeHolder nodeHolder, Function1 action) {
        Intrinsics.checkNotNullParameter(nodeHolder, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (nodeHolder instanceof NodeSwiperViewHolder) {
            action.invoke(nodeHolder);
        }
    }
}
