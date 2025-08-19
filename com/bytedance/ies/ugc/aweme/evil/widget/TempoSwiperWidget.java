package com.bytedance.ies.ugc.aweme.evil.widget;

import X.AbstractC1868520ycB;
import X.InterfaceC1868460yc5;
import X.InterfaceC1868470yc6;
import X.InterfaceC1868530ycC;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeSwiperViewHolder;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoSwiperWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoSwiperWidget extends EvilViewWidget {
    public final boolean LJI;

    @Override // X.AbstractC1868520ycB
    public final boolean LIZIZ() {
        return this.LJI;
    }

    public TempoSwiperWidget() {
        super("swiper");
        this.LJI = true;
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget, X.AbstractC1868520ycB
    public final void LIZLLL() {
        super.LIZLLL();
        AbstractC1868520ycB.LJI(this, "circular", new InterfaceC1868460yc5() { // from class: X.0yjV
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Boolean bool, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoSwiperWidget tempoSwiperWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(bool, 225);
                tempoSwiperWidget.getClass();
                TempoSwiperWidget.LJIIJ(holder, aLambdaS921S0100000_37);
            }
        });
        AbstractC1868520ycB.LJI(this, "vertical", new InterfaceC1868460yc5() { // from class: X.0ykc
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Boolean bool, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoSwiperWidget tempoSwiperWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(bool, 226);
                tempoSwiperWidget.getClass();
                TempoSwiperWidget.LJIIJ(holder, aLambdaS921S0100000_37);
            }
        });
        AbstractC1868520ycB.LJI(this, "autoplay", new InterfaceC1868460yc5() { // from class: X.0ykd
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Boolean bool, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoSwiperWidget tempoSwiperWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(bool, 227);
                tempoSwiperWidget.getClass();
                TempoSwiperWidget.LJIIJ(holder, aLambdaS921S0100000_37);
            }
        });
        AbstractC1868520ycB.LJI(this, "interval", new InterfaceC1868470yc6() { // from class: X.0ykX
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoSwiperWidget tempoSwiperWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(d, 228);
                tempoSwiperWidget.getClass();
                TempoSwiperWidget.LJIIJ(holder, aLambdaS921S0100000_37);
            }
        });
        AbstractC1868520ycB.LJI(this, "touchable", new InterfaceC1868460yc5() { // from class: X.0ykb
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Boolean bool, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoSwiperWidget tempoSwiperWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(bool, 229);
                tempoSwiperWidget.getClass();
                TempoSwiperWidget.LJIIJ(holder, aLambdaS921S0100000_37);
            }
        });
        AbstractC1868520ycB.LJI(this, "duration", new InterfaceC1868470yc6() { // from class: X.0ykY
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoSwiperWidget tempoSwiperWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(d, 230);
                tempoSwiperWidget.getClass();
                TempoSwiperWidget.LJIIJ(holder, aLambdaS921S0100000_37);
            }
        });
        LJII("onScrollStart", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.TempoSwiperWidget$initWidget$7
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> aciton) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(aciton, "aciton");
                TempoSwiperWidget tempoSwiperWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(aciton, (Function0<Unit>) 231);
                tempoSwiperWidget.getClass();
                TempoSwiperWidget.LJIIJ(holder, aLambdaS921S0100000_37);
            }
        });
        LJII("onScrollEnd", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.TempoSwiperWidget$initWidget$8
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> aciton) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(aciton, "aciton");
                TempoSwiperWidget tempoSwiperWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(aciton, (Function0<Unit>) 232);
                tempoSwiperWidget.getClass();
                TempoSwiperWidget.LJIIJ(holder, aLambdaS921S0100000_37);
            }
        });
        LJII("onScroll", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.TempoSwiperWidget$initWidget$9
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> aciton) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(aciton, "aciton");
                TempoSwiperWidget tempoSwiperWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(aciton, (Function0<Unit>) 233);
                tempoSwiperWidget.getClass();
                TempoSwiperWidget.LJIIJ(holder, aLambdaS921S0100000_37);
            }
        });
    }

    @Override // X.AbstractC1868520ycB
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NodeSwiperViewHolder(context, this);
    }

    public static void LJIIJ(NodeHolder ifSwiperHolder, Function1 action) {
        Intrinsics.checkNotNullParameter(ifSwiperHolder, "$this$ifSwiperHolder");
        Intrinsics.checkNotNullParameter(action, "action");
        if (ifSwiperHolder instanceof NodeSwiperViewHolder) {
            action.invoke(ifSwiperHolder);
        }
    }
}
