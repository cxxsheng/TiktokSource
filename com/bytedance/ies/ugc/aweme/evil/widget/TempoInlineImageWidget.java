package com.bytedance.ies.ugc.aweme.evil.widget;

import X.AbstractC1868520ycB;
import X.C1868740ycX;
import X.C1871930yhg;
import X.C1872030yhq;
import X.C1872180yi5;
import X.InterfaceC1868480yc7;
import X.InterfaceC1868490yc8;
import X.InterfaceC1868530ycC;
import android.content.Context;
import android.content.res.Resources;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoInlineImageWidget;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes32.dex */
public final class TempoInlineImageWidget extends AbstractC1868520ycB {
    @Override // X.AbstractC1868520ycB
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.AbstractC1868520ycB
    public final void LIZLLL() {
        LJIIIIZZ("width", new InterfaceC1868480yc7() { // from class: X.0yhr
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineImageWidget tempoInlineImageWidget = this.LIZ;
                Object objLJIJJLI = holder.LJIJJLI();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 16);
                tempoInlineImageWidget.getClass();
                if (objLJIJJLI instanceof C1872030yhq) {
                    aLambdaS88S1000000_37.invoke(objLJIJJLI);
                }
            }
        }, null);
        LJIIIIZZ("height", new InterfaceC1868480yc7() { // from class: X.0yhs
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineImageWidget tempoInlineImageWidget = this.LIZ;
                Object objLJIJJLI = holder.LJIJJLI();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 17);
                tempoInlineImageWidget.getClass();
                if (objLJIJJLI instanceof C1872030yhq) {
                    aLambdaS88S1000000_37.invoke(objLJIJJLI);
                }
            }
        }, null);
        LJIIIZ(new String[]{"border-radius", "border-top-left-radius", "border-top-right-radius", "border-bottom-right-radius", "border-bottom-left-radius"}, new InterfaceC1868490yc8() { // from class: X.0yhu
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Object obj, NodeHolder holder) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
                List value = (List) obj;
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineImageWidget tempoInlineImageWidget = this.LIZ;
                Object objLJIJJLI = holder.LJIJJLI();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(value, 221);
                tempoInlineImageWidget.getClass();
                if (objLJIJJLI instanceof C1872030yhq) {
                    aLambdaS921S0100000_37.invoke(objLJIJJLI);
                }
            }
        }, C1872180yi5.LIZ);
        AbstractC1868520ycB.LJI(this, "src", new InterfaceC1868480yc7() { // from class: X.0yht
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoInlineImageWidget tempoInlineImageWidget = this.LIZ;
                Object objLJIJJLI = holder.LJIJJLI();
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 18);
                tempoInlineImageWidget.getClass();
                if (objLJIJJLI instanceof C1872030yhq) {
                    aLambdaS88S1000000_37.invoke(objLJIJJLI);
                }
            }
        });
        LJII("onClick", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.TempoInlineImageWidget$initWidget$5
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> action) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                TempoInlineImageWidget tempoInlineImageWidget = this.LIZ;
                Object objLJIJJLI = holder.LJIJJLI();
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(action, (Function0<Unit>) 222);
                tempoInlineImageWidget.getClass();
                if (objLJIJJLI instanceof C1872030yhq) {
                    aLambdaS921S0100000_37.invoke(objLJIJJLI);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoInlineImageWidget(C1868740ycX engine) {
        super("inline-image");
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.AbstractC1868520ycB
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1871930yhg(new C1872030yhq(context), context, this);
    }
}
