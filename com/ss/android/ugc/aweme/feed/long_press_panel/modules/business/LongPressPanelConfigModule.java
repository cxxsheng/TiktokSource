package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business;

import X.C1090580eNR;
import X.C1090680eNb;
import X.C1090930eO0;
import X.C13E4;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBubbleSwitchModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPCancelFollowModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPConfigAuthorityModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPIgnoreCollectedModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPNotSeeHimModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPNotSeeHimPostModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSpecialFollowModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class LongPressPanelConfigModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public List<LongPressPanelAbsModule> LJJIJLIJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LPPNotSeeHimModule());
        arrayList.add(new LPPNotSeeHimPostModule());
        arrayList.add(new LPPSpecialFollowModule());
        arrayList.add(new LPPCancelFollowModel());
        arrayList.add(new LPPConfigAuthorityModule());
        arrayList.add(new LPPIgnoreCollectedModule());
        arrayList.add(new LPPBubbleSwitchModule());
        List listLIZIZ = C1090930eO0.LIZIZ(LJIL().getAweme(), arrayList);
        String token = LPPPanelSpace.PRIORITY_CONFIGURATION.getToken();
        LJIL().getAweme();
        return C1090580eNR.LIZJ(listLIZIZ, this, token);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        List<QUIModule> subModules = getSubModules();
        if (subModules != null && !subModules.isEmpty() && (((aweme = params.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isSimilarAdShowing()) && !C13E4.LIZJ(params.getAweme(), params.b))) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelConfigModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_CONFIGURATION;
    }
}
