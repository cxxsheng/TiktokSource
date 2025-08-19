package com.bytedance.locallife.host.poi.view.tempo.widget;

import X.C1868900ycn;
import X.C1869320ydT;
import X.C1869390yda;
import X.C1870540yfR;
import X.C1878330ys0;
import android.content.Context;
import android.view.View;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import kotlin.jvm.internal.ALambdaS47S0000100_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiHeadTagsNodeHolder extends NodeViewHolder {
    public final C1878330ys0 LJIILJJIL;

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
    public PoiHeadTagsNodeHolder(Context context, PoiHeadTagsWidgetBuilder widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIILJJIL = new C1878330ys0(context);
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder
    public final C1870540yfR LJIJI(int i, int i2) {
        C1868900ycn c1868900ycn;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIILJJIL.measure(i, i2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C1869390yda.LIZ("PoiHTNHolder", new ALambdaS47S0000100_35(jCurrentTimeMillis2, 1));
        C1869320ydT c1869320ydT = this.LJFF;
        if (c1869320ydT != null && (c1868900ycn = c1869320ydT.LJFF) != null) {
            c1868900ycn.LJFF("poiHeadTagsLayoutDuration", String.valueOf(jCurrentTimeMillis2));
        }
        return new C1870540yfR(this.LJIILJJIL.getMeasuredWidth(), this.LJIILJJIL.getMeasuredHeight());
    }
}
