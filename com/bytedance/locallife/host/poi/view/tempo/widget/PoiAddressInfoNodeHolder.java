package com.bytedance.locallife.host.poi.view.tempo.widget;

import X.C1868900ycn;
import X.C1869320ydT;
import X.C1869390yda;
import X.C1870540yfR;
import X.C1877770yr6;
import android.content.Context;
import android.view.View;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import kotlin.jvm.internal.ALambdaS47S0000100_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiAddressInfoNodeHolder extends NodeViewHolder {
    public final C1877770yr6 LJIILJJIL;

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final View LJIILL() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LIZJ(C1869320ydT loadConfig, TempoView tempoView) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        super.LIZJ(loadConfig, tempoView);
        this.LJIILJJIL.setFontScale$locallife_impl_release(loadConfig.LJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAddressInfoNodeHolder(Context context, PoiAddressInfoWidgetBuilder widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIILJJIL = new C1877770yr6(context);
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder
    public final C1870540yfR LJIJI(int i, int i2) {
        C1868900ycn c1868900ycn;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIILJJIL.measure(i, i2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C1869390yda.LIZ("PoiAddressLog", new ALambdaS47S0000100_35(jCurrentTimeMillis2, 0));
        C1869320ydT c1869320ydT = this.LJFF;
        if (c1869320ydT != null && (c1868900ycn = c1869320ydT.LJFF) != null) {
            c1868900ycn.LJFF("poiAddressLayoutDuration", String.valueOf(jCurrentTimeMillis2));
        }
        return new C1870540yfR(this.LJIILJJIL.getMeasuredWidth(), this.LJIILJJIL.getMeasuredHeight());
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJIIJJI(C1869320ydT loadConfig, StretchNode node, TempoTemplateCard tempoTemplateCard) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(tempoTemplateCard, "tempoTemplateCard");
        super.LJIIJJI(loadConfig, node, tempoTemplateCard);
    }
}
