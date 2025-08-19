package com.bytedance.ies.ugc.aweme.dito.core;

import X.C1910030zh8;
import X.C506310Jmc;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoStyleManager {
    public final DitoViewModel LIZ;
    public final Set<String> LIZIZ;
    public final List<String> LIZJ;
    public final Set<String> LIZLLL;
    public final Map<String, C1910030zh8> LJ;

    public DitoStyleManager(DitoViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = new LinkedHashSet();
        this.LIZJ = new ArrayList();
        this.LIZLLL = new LinkedHashSet();
        this.LJ = new LinkedHashMap();
        viewModel.g.LJJIJ().observeForever(new C506310Jmc(new ALambdaS921S0100000_37(this, 132)));
        viewModel.g.LJJJJLL().observeForever(new C506310Jmc(new ALambdaS921S0100000_37(this, 133)));
        viewModel.g.LJLI().observeForever(new C506310Jmc(new ALambdaS921S0100000_37(this, 134)));
        viewModel.g.LJLJLLL().observeForever(new C506310Jmc(new ALambdaS921S0100000_37(this, 135)));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1910320zhb r6, java.util.List<java.lang.String> r7) {
        /*
            r5 = this;
            if (r6 == 0) goto L1e
            java.util.Set<java.lang.String> r1 = r5.LIZLLL
            java.lang.String r0 = r6.LIZIZ
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L1e
            java.util.Set<java.lang.String> r1 = r5.LIZLLL
            java.lang.String r0 = r6.LIZIZ
            r1.add(r0)
            boolean r0 = r6.LJIJI()
            if (r0 == 0) goto L1f
            X.0zhb r0 = r6.LIZJ
            r5.LIZ(r0, r7)
        L1e:
            return
        L1f:
            com.bytedance.ies.ugc.aweme.dito.data.DitoNode r0 = r6.LIZ
            r4 = 0
            if (r0 == 0) goto Lbb
            java.lang.String r1 = r0.getType()
        L28:
            java.lang.String r0 = "group"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1e
            com.bytedance.ies.ugc.aweme.dito.data.DitoNode r0 = r6.LIZ
            if (r0 == 0) goto L6a
            com.bytedance.ies.ugc.aweme.dito.data.DitoStyle r1 = r0.getStyle()
            if (r1 == 0) goto L6a
            java.lang.String r0 = r1.getNodeBackgroundColor()
            if (r0 == 0) goto L46
            int r0 = r0.length()
            if (r0 != 0) goto L70
        L46:
            java.lang.String r0 = r1.getLinearGradient()
            if (r0 == 0) goto L52
            int r0 = r0.length()
            if (r0 != 0) goto L70
        L52:
            java.lang.String r0 = r1.getImageUrl()
            if (r0 == 0) goto L5e
            int r0 = r0.length()
            if (r0 != 0) goto L70
        L5e:
            java.lang.String r0 = r1.getBorder()
            if (r0 == 0) goto L6a
            int r0 = r0.length()
            if (r0 != 0) goto L70
        L6a:
            X.0zhb r0 = r6.LIZJ
            r5.LIZ(r0, r7)
            return
        L70:
            java.util.List<java.lang.String> r1 = r5.LIZJ
            java.lang.String r0 = r6.LIZIZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L6a
            java.lang.String r1 = r6.LIZIZ
            r0 = r7
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            java.lang.String r3 = r6.LIZIZ
            java.util.Map<java.lang.String, X.0zh8> r0 = r5.LJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r2 = r0.get(r3)
            X.0zh8 r2 = (X.C1910030zh8) r2
            if (r2 == 0) goto Laa
            com.bytedance.ies.ugc.aweme.dito.data.DitoNode r0 = r6.LIZ
            if (r0 == 0) goto L6a
            com.bytedance.ies.ugc.aweme.dito.data.DitoStyle r1 = r0.getStyle()
            if (r1 == 0) goto L6a
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r5.LIZ
            X.0zh8 r1 = com.bytedance.ies.ugc.aweme.dito.utils.DitoStyleParser.LJII(r1, r0, r2)
        La2:
            if (r1 == 0) goto L6a
            java.util.Map<java.lang.String, X.0zh8> r0 = r5.LJ
            r0.put(r3, r1)
            goto L6a
        Laa:
            com.bytedance.ies.ugc.aweme.dito.data.DitoNode r0 = r6.LIZ
            if (r0 == 0) goto L6a
            com.bytedance.ies.ugc.aweme.dito.data.DitoStyle r1 = r0.getStyle()
            if (r1 == 0) goto L6a
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r5.LIZ
            X.0zh8 r1 = com.bytedance.ies.ugc.aweme.dito.utils.DitoStyleParser.LJII(r1, r0, r4)
            goto La2
        Lbb:
            r1 = r4
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.core.DitoStyleManager.LIZ(X.0zhb, java.util.List):void");
    }
}
