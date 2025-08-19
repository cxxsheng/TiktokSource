package com.bytedance.locallife.tempo2.view.holder;

import X.C0Z18;
import X.C1870540yfR;
import X.C1871090ygK;
import X.InterfaceC1871080ygJ;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.widget.TempoLynxWidgetBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NodeLynxHolder extends NodeViewHolder {
    public final InterfaceC1871080ygJ LJIILJJIL;
    public final CustomTempoFrameLayout LJIILL;
    public View LJIILLIIL;
    public C0Z18 LJIIZILJ;
    public Runnable LJIJ;

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final View LJIILL() {
        return this.LJIILL;
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJIIIIZZ() {
        Runnable runnable = this.LJIJ;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder
    public final C1870540yfR LJIJI(int i, int i2) {
        this.LJIILL.measure(i, i2);
        return new C1870540yfR(this.LJIILL.getMeasuredWidth(), this.LJIILL.getMeasuredHeight());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NodeLynxHolder(Context context, TempoLynxWidgetBuilder widget, InterfaceC1871080ygJ lynxService) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(lynxService, "lynxService");
        this.LJIILJJIL = lynxService;
        this.LJIILL = new CustomTempoFrameLayout(context);
    }

    public final void LJIL(String str, Map<String, ? extends Object> data, Map<String, ? extends Object> globalProps) {
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        if (str != null && str.length() != 0) {
            try {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
                TempoTemplateCard tempoTemplateCard = this.LIZJ;
                if (tempoTemplateCard == null || (mapEmptyMap = tempoTemplateCard.LJI) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C0Z18 c0z18 = new C0Z18(uri, data, MapsKt__MapsKt.plus(mapEmptyMap, globalProps));
                c0z18.LJI = new ALambdaS974S0100000_37(this, 24);
                C1871090ygK c1871090ygKLIZ = this.LJIILJJIL.LIZ(this.LIZ, c0z18, this.LJIILLIIL, this.LJIIZILJ, this.LJIILL);
                this.LJIILLIIL = c1871090ygKLIZ.LIZ;
                this.LJIJ = c1871090ygKLIZ.LIZIZ;
                this.LJIIZILJ = c0z18;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.hol.NodeLynxHolder", "set3", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
