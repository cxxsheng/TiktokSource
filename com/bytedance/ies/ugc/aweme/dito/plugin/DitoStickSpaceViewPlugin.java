package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C1910190zhO;
import X.C858603Gz;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoViewProviderManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoStickSpaceViewPlugin extends AbsDitoPlugin {
    public final boolean d;
    public boolean e;
    public final DitoStickSpaceViewProvider f = new DitoStickSpaceViewProvider();

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        C1910190zhO c1910190zhO = LJ().h;
        DitoStickSpaceViewProvider viewProvider = this.f;
        c1910190zhO.getClass();
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        DitoViewProviderManager ditoViewProviderManager = c1910190zhO.LIZIZ;
        ditoViewProviderManager.getClass();
        ((ArrayList) ditoViewProviderManager.LIZ).add(viewProvider);
        ((List) ditoViewProviderManager.LIZJ.getValue()).clear();
        List list = (List) ditoViewProviderManager.LIZJ.getValue();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(ditoViewProviderManager.LIZ);
        arrayList.addAll((List) ditoViewProviderManager.LIZIZ.getValue());
        list.addAll(arrayList);
        LJ().g.LJJIJIIJI().observeForever(new C858603Gz(new ALambdaS921S0100000_37(this, 198)));
        if (this.d) {
            LJ().g.LJLIL().observeForever(new C858603Gz(new ALambdaS921S0100000_37(this, 199)));
            LJ().g.LJII().observeForever(new C858603Gz(new ALambdaS921S0100000_37(this, CameraPositionSearchWaitTime.DEFAULT)));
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
    public final void LJI(com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?> r8) {
        /*
            r7 = this;
            r4 = 0
            java.lang.String r3 = "force_set_height_to_zero"
            java.lang.String r6 = "dito_stick_space_view"
            r5 = 0
            if (r8 == 0) goto L39
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r8.getModel()
            if (r0 == 0) goto L37
            X.0zhb r0 = r0.LIZIZ
            com.bytedance.ies.ugc.aweme.dito.data.DitoNode r0 = r0.LIZ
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
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r1 = r8.getModel()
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
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r7.LJ()
            java.util.List r0 = com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt.LJFF(r0)
            java.util.Iterator r2 = r0.iterator()
        L45:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = (com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel) r0
            X.0zhb r0 = r0.LIZIZ
            com.bytedance.ies.ugc.aweme.dito.data.DitoNode r0 = r0.LIZ
            if (r0 == 0) goto L6d
            java.lang.String r0 = r0.getSubType()
        L5c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L45
            r5 = r1
        L63:
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r5 = (com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel) r5
            if (r5 == 0) goto L34
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.LJIIIZ(r0, r3)
            goto L34
        L6d:
            r0 = r5
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.plugin.DitoStickSpaceViewPlugin.LJI(com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView):void");
    }
}
