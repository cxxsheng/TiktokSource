package com.bytedance.locallife.tempo2.widget;

import X.AbstractC1870310yf4;
import X.C1869320ydT;
import X.C1870970yg8;
import X.C1872510yic;
import X.InterfaceC1870810yfs;
import android.content.Context;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoConsoleWidgetBuilder extends C1872510yic {
    public final boolean LJI;

    @Override // X.AbstractC1870310yf4
    public final boolean LJFF() {
        return this.LJI;
    }

    public TempoConsoleWidgetBuilder() {
        super("console");
        this.LJI = true;
    }

    @Override // X.C1872510yic, X.AbstractC1870310yf4
    public final void LIZLLL() {
        super.LIZLLL();
        AbstractC1870310yf4.LJII(this, "log", new InterfaceC1870810yfs() { // from class: com.bytedance.locallife.tempo2.widget.TempoConsoleWidgetBuilder$initWidget$1
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Object obj, NodeHolder holder) {
                LogMonitor logMonitor;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1869320ydT c1869320ydT = holder.LJFF;
                if (c1869320ydT != null && (logMonitor = c1869320ydT.LJIIIIZZ) != null) {
                    logMonitor.logDebug("console", new ALambdaS835S0100000_4(obj, 99));
                }
            }
        });
    }

    @Override // X.AbstractC1870310yf4
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1870970yg8(0, context, this);
    }
}
