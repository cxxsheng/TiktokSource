package com.bytedance.locallife.host.poi.view.tempo.widget;

import X.C1868900ycn;
import X.C1869320ydT;
import X.C1869390yda;
import X.C1870540yfR;
import X.C1874430yli;
import X.C1878020yrV;
import X.C1878030yrW;
import android.content.Context;
import android.view.View;
import com.bytedance.locallife.poi.experiment.PoiTempo2JsonConfig;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.locallife.tempo2.view.text.TempoTextViewV2;
import kotlin.jvm.internal.ALambdaS47S0000100_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiNameNodeHolder extends NodeViewHolder {
    public final View LJIILJJIL;

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final View LJIILL() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LIZJ(C1869320ydT loadConfig, TempoView tempoView) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        super.LIZJ(loadConfig, tempoView);
        View view = this.LJIILJJIL;
        if (view instanceof C1878030yrW) {
            ((TempoTextViewV2) view).setFontScale(loadConfig.LJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiNameNodeHolder(Context context, C1874430yli widget) {
        View c1878020yrV;
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (PoiTempo2JsonConfig.LIZIZ().LJIIIZ() == 1) {
            c1878020yrV = new C1878030yrW(context);
        } else {
            c1878020yrV = new C1878020yrV(context);
        }
        this.LJIILJJIL = c1878020yrV;
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder
    public final C1870540yfR LJIJI(int i, int i2) {
        C1868900ycn c1868900ycn;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIILJJIL.measure(i, i2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C1869390yda.LIZ("PoiNameLog", new ALambdaS47S0000100_35(jCurrentTimeMillis2, 2));
        C1869320ydT c1869320ydT = this.LJFF;
        if (c1869320ydT != null && (c1868900ycn = c1869320ydT.LJFF) != null) {
            c1868900ycn.LJFF("poiNameLayoutDuration", String.valueOf(jCurrentTimeMillis2));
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
