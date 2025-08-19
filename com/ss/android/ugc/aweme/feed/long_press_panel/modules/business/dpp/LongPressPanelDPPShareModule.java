package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.dpp;

import X.C1090680eNb;
import X.C13E4;
import X.C21629519e6;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelDPPShareModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelDPPShareModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a0, code lost:
    
        if (r4 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a2, code lost:
    
        r6.add(r4);
     */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.kiwi.ui.QUIModule> LJJIJLIJ() {
        /*
            r9 = this;
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            r7 = 1
            java.util.Set r0 = com.ss.android.ugc.MonsterSingleTon.com_ss_android_ugc_aweme_feed_long_press_panel_modules_extension_LPPModuleExtension(r7)
            java.lang.String r4 = "getServices(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            java.util.Iterator r3 = r0.iterator()
        L16:
            boolean r0 = r3.hasNext()
            r8 = 0
            r5 = 0
            if (r0 == 0) goto Lad
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension r0 = (com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension) r0
            int r1 = r0.type()
            r0 = 10
            if (r1 != r0) goto L16
        L2d:
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension r2 = (com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension) r2
            if (r2 == 0) goto L3e
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r9.LJIL()
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule r0 = r2.LIZ(r0)
            if (r0 == 0) goto L3e
            r6.add(r0)
        L3e:
            com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.util.Set r0 = com.ss.android.ugc.MonsterSingleTon.com_ss_android_ugc_aweme_feed_long_press_panel_modules_extension_LPPModuleExtension(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            java.util.Iterator r3 = r0.iterator()
        L4c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lab
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension r0 = (com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension) r0
            int r1 = r0.type()
            r0 = 75
            if (r1 != r0) goto L4c
        L61:
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension r2 = (com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension) r2
            if (r2 == 0) goto La5
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r9.LJIL()
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule r4 = r2.LIZ(r0)
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r9.LJIL()
            boolean r0 = r2.LIZIZ(r0)
            if (r0 != r7) goto La5
            X.1D2p r0 = X.C2253641D2p.LIZIZ
            boolean r0 = r0.LJJIIJZLJL()
            if (r0 != 0) goto La5
            java.util.Iterator r3 = r6.iterator()
        L83:
            boolean r0 = r3.hasNext()
            r2 = -1
            if (r0 == 0) goto La0
            java.lang.Object r0 = r3.next()
            java.lang.Class r1 = r0.getClass()
            if (r4 == 0) goto La9
            java.lang.Class r0 = r4.getClass()
        L98:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La6
            if (r5 != r2) goto La5
        La0:
            if (r4 == 0) goto La5
            r6.add(r4)
        La5:
            return r6
        La6:
            int r5 = r5 + 1
            goto L83
        La9:
            r0 = r8
            goto L98
        Lab:
            r2 = r8
            goto L61
        Lad:
            r2 = r8
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.dpp.LongPressPanelDPPShareModule.LJJIJLIJ():java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        List<QUIModule> subModules = getSubModules();
        if (subModules != null && !subModules.isEmpty() && !C21629519e6.LJJLIIIJLLLLLLLZ(params.getAweme()) && !C13E4.LIZJ(params.getAweme(), params.b)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelDPPShareModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_SHARE;
    }
}
