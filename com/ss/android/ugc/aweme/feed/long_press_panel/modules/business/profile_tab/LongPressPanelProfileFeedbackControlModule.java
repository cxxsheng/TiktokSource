package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.profile_tab;

import X.C098S;
import X.C1090580eNR;
import X.C1090680eNb;
import X.C1694880u67;
import X.C1694890u68;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.experiment.ProfileTabLongPressPanelExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBatchDownloadVideoModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBatchOperationModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPCreateMixOldLongPressPanelModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPRewardModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSaveVideoModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPShootDuetModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelProfileFeedbackControlModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelProfileFeedbackControlModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<QUIModule> LJJIJLIJ() {
        Boolean boolValueOf;
        ArrayList arrayList = new ArrayList();
        if (ProfileTabLongPressPanelExp.LIZ()) {
            arrayList.add(new LPPSaveVideoModule());
            arrayList.add(new LPPCreateMixOldLongPressPanelModule());
            arrayList.add(new LPPRewardModule());
        }
        Aweme aweme = LJIL().getAweme();
        if ((aweme == null || !aweme.isPaidSeries()) && !C1694890u68.LIZIZ(LJIL().getAweme()) && !C1694880u67.LIZJ(LJIL().getAweme())) {
            arrayList.add(new LPPShootDuetModule());
        }
        Bundle extras = LJIL().getExtras();
        Boolean boolValueOf2 = null;
        if (extras != null) {
            boolValueOf = Boolean.valueOf(extras.getBoolean("enable_batch_download"));
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            arrayList.add(new LPPBatchDownloadVideoModule());
        }
        Bundle extras2 = LJIL().getExtras();
        if (extras2 != null) {
            boolValueOf2 = Boolean.valueOf(extras2.getBoolean("enable_batch_manage"));
        }
        if (C098S.LIZIZ(boolValueOf2)) {
            arrayList.add(new LPPBatchOperationModule());
        }
        if (!ProfileTabLongPressPanelExp.LIZ()) {
            String token = LPPPanelSpace.PRIORITY_FEEDBACK_CONTROL.getToken();
            LJIL().getAweme();
            C1090580eNR.LIZJ(arrayList, this, token);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        List<QUIModule> subModules = getSubModules();
        if (subModules != null && !subModules.isEmpty()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelProfileFeedbackControlModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_FEEDBACK_CONTROL;
    }
}
