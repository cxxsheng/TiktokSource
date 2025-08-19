package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1090680eNb;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPPastMemoryRootModule extends LongPressPanelAbsModule {
    public final View g;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPPastMemoryRootModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return new InterfaceC841560Wt5() { // from class: X.0eKP
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<QUIModule> LJJIJLIJ() {
        ArrayList arrayList = new ArrayList();
        LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
        LPPPublishMemoryModule lPPPublishMemoryModule = new LPPPublishMemoryModule();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C1090680eNb c1090680eNbLJIJJLI = LJIJJLI();
        longPressPanelUtils.getClass();
        arrayList.add(LongPressPanelUtils.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c1090680eNbLJIJJLI, lPPPublishMemoryModule));
        LPPSaveVideoModule lPPSaveVideoModule = new LPPSaveVideoModule();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        arrayList.add(LongPressPanelUtils.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, LJIJJLI(), lPPSaveVideoModule));
        LPPConfigAuthorityModule lPPConfigAuthorityModule = new LPPConfigAuthorityModule();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p27);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        arrayList.add(LongPressPanelUtils.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, LJIJJLI(), lPPConfigAuthorityModule));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LPPPastMemoryRootModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
    }
}
