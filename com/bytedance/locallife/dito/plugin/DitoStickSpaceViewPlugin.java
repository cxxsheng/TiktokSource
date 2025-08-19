package com.bytedance.locallife.dito.plugin;

import Y.AObserverS267S0100000_37;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;

/* loaded from: classes32.dex */
public final class DitoStickSpaceViewPlugin extends AbsDitoPlugin {
    public final boolean d;
    public boolean e;
    public final DitoStickSpaceViewProvider f = new DitoStickSpaceViewProvider();

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJI().h.LIZIZ(this.f);
        LJI().g.LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 91));
        if (this.d) {
            LJI().g.LJLILLLLZI().observeForever(new AObserverS267S0100000_37(this, 92));
            LJI().g.LJII().observeForever(new AObserverS267S0100000_37(this, 93));
        }
    }

    public DitoStickSpaceViewPlugin(boolean z) {
        this.d = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.locallife.dito.core.BaseDitoView<?> r8) {
        /*
            r7 = this;
            r4 = 0
            java.lang.String r3 = "force_set_height_to_zero"
            java.lang.String r6 = "dito_stick_space_view"
            r5 = 0
            if (r8 == 0) goto L39
            com.bytedance.locallife.dito.model.BaseDitoModel r0 = r8.getModel()
            if (r0 == 0) goto L37
            X.0zhc r0 = r0.LIZIZ
            com.bytedance.locallife.dito.data.DitoNode r0 = r0.LIZ
            if (r0 == 0) goto L37
            java.lang.String r0 = r0.getSubType()
        L18:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L39
            android.view.ViewGroup$LayoutParams r0 = r8.getLayoutParams()
            if (r0 == 0) goto L26
            r0.height = r4
        L26:
            r8.requestLayout()
            com.bytedance.locallife.dito.model.BaseDitoModel r1 = r8.getModel()
            if (r1 == 0) goto L34
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.LJIIIZ(r0, r3)
        L34:
            r7.e = r4
            return
        L37:
            r0 = r5
            goto L18
        L39:
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r7.LJI()
            java.util.List r0 = X.C1912220zkf.LJ(r0)
            java.util.Iterator r2 = r0.iterator()
        L45:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.locallife.dito.model.BaseDitoModel r0 = (com.bytedance.locallife.dito.model.BaseDitoModel) r0
            X.0zhc r0 = r0.LIZIZ
            com.bytedance.locallife.dito.data.DitoNode r0 = r0.LIZ
            if (r0 == 0) goto L6d
            java.lang.String r0 = r0.getSubType()
        L5c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L45
            r5 = r1
        L63:
            com.bytedance.locallife.dito.model.BaseDitoModel r5 = (com.bytedance.locallife.dito.model.BaseDitoModel) r5
            if (r5 == 0) goto L34
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.LJIIIZ(r0, r3)
            goto L34
        L6d:
            r0 = r5
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.plugin.DitoStickSpaceViewPlugin.LJIIIIZZ(com.bytedance.locallife.dito.core.BaseDitoView):void");
    }
}
