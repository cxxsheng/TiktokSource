package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.dpp;

import X.C1090490eNI;
import X.C1090680eNb;
import X.C13E4;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelReportExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPRecommendNotRelativeModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPReportModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSaveVideoModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelDPPFCModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelDPPFCModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<QUIModule> LJJIJLIJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LPPControlSpeedModule());
        arrayList.add(new LPPSaveVideoModule());
        if (!Intrinsics.areEqual(LJIL().d, "homepage_follow")) {
            arrayList.add(0, new LPPRecommendNotRelativeModule());
        }
        if (LongPressPanelReportExp.LIZ() && !C13E4.LIZJ(LJIL().getAweme(), LJIL().b)) {
            arrayList.add(new LPPReportModule());
            C1090490eNI.LIZ(arrayList);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelDPPFCModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_DPP_FC;
    }
}
