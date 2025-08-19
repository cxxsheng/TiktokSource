package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business;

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
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class LongPressPanelShareModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelShareModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e3, code lost:
    
        if (r5 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e5, code lost:
    
        r4.add(r5);
     */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule> LJJIJLIJ() {
        /*
            r10 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            r6 = 0
            java.util.Set r0 = com.ss.android.ugc.MonsterSingleTon.com_ss_android_ugc_aweme_feed_long_press_panel_modules_extension_LPPModuleExtension(r6)
            java.lang.String r7 = "getServices(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
            java.util.Iterator r5 = r0.iterator()
        L16:
            boolean r0 = r5.hasNext()
            r9 = 0
            r2 = 1
            if (r0 == 0) goto L100
            java.lang.Object r3 = r5.next()
            r0 = r3
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension r0 = (com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension) r0
            int r1 = r0.type()
            r0 = 75
            if (r1 != r0) goto L16
        L2d:
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension r3 = (com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension) r3
            if (r3 == 0) goto Lfd
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r10.LJIL()
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule r5 = r3.LIZ(r0)
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r10.LJIL()
            boolean r0 = r3.LIZIZ(r0)
            if (r0 != r2) goto L50
            X.1D2p r0 = X.C2253641D2p.LIZIZ
            boolean r0 = r0.LJJIIJZLJL()
            if (r0 == 0) goto L50
            if (r5 == 0) goto L50
            r4.add(r5)
        L50:
            com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.util.Set r0 = com.ss.android.ugc.MonsterSingleTon.com_ss_android_ugc_aweme_feed_long_press_panel_modules_extension_LPPModuleExtension(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
            java.util.Iterator r8 = r0.iterator()
        L5e:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lfa
            java.lang.Object r7 = r8.next()
            r0 = r7
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension r0 = (com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension) r0
            int r1 = r0.type()
            r0 = 10
            if (r1 != r0) goto L5e
        L73:
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension r7 = (com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension) r7
            if (r7 == 0) goto L84
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r10.LJIL()
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule r0 = r7.LIZ(r0)
            if (r0 == 0) goto L84
            r4.add(r0)
        L84:
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.services.video.IAVPublishService r0 = r0.publishService()
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.services.video.ISyncToBeautyMeService r1 = r0.creationSyncService()
            if (r1 == 0) goto Lae
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r10.LJIL()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            boolean r0 = r1.canSyncToBeautyMe(r0)
            if (r0 != r2) goto Lae
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPSShareBeautyMeModule r0 = new com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPSShareBeautyMeModule
            r0.<init>()
            r4.add(r0)
        Lae:
            if (r3 == 0) goto Le8
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r10.LJIL()
            boolean r0 = r3.LIZIZ(r0)
            if (r0 != r2) goto Le8
            X.1D2p r0 = X.C2253641D2p.LIZIZ
            boolean r0 = r0.LJJIIJZLJL()
            if (r0 != 0) goto Le8
            java.util.Iterator r3 = r4.iterator()
        Lc6:
            boolean r0 = r3.hasNext()
            r2 = -1
            if (r0 == 0) goto Le3
            java.lang.Object r0 = r3.next()
            java.lang.Class r1 = r0.getClass()
            if (r5 == 0) goto Lf8
            java.lang.Class r0 = r5.getClass()
        Ldb:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lf5
            if (r6 != r2) goto Le8
        Le3:
            if (r5 == 0) goto Le8
            r4.add(r5)
        Le8:
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r10.LJIL()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            java.util.List r0 = X.C1090930eO0.LIZIZ(r0, r4)
            return r0
        Lf5:
            int r6 = r6 + 1
            goto Lc6
        Lf8:
            r0 = r9
            goto Ldb
        Lfa:
            r7 = r9
            goto L73
        Lfd:
            r5 = r9
            goto L50
        L100:
            r3 = r9
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.LongPressPanelShareModule.LJJIJLIJ():java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        List<QUIModule> subModules = getSubModules();
        if (subModules != null && !subModules.isEmpty() && !C21629519e6.LJJLIIIJLLLLLLLZ(params.getAweme()) && !C13E4.LIZJ(params.getAweme(), params.b) && ((aweme = params.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isSimilarAdShowing())) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelShareModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_SHARE;
    }
}
