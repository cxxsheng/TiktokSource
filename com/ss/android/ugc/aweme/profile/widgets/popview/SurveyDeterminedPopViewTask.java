package com.ss.android.ugc.aweme.profile.widgets.popview;

import X.AbstractC1022380cbR;
import X.C10WB;
import X.C1115700f1x;
import X.C112J;
import X.C11F5;
import X.C19511011Ez;
import X.C414900G8n;
import X.C549160LYx;
import X.C856600XcF;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideState;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideViewModel;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.profile.widgets.SurveyCallbackImpl;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class SurveyDeterminedPopViewTask extends AbstractC1022380cbR {
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(1400)) {
            return true;
        }
        return C10WB.LIZ();
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ == null) {
            return false;
        }
        ProfileState profileState = myProfileGuideWidgetLIZJ.LJFF();
        MyProfileGuideState profileGuideState = myProfileGuideWidgetLIZJ.LJ();
        Intrinsics.checkNotNullParameter(profileState, "profileState");
        Intrinsics.checkNotNullParameter(profileGuideState, "profileGuideState");
        if (!Intrinsics.areEqual(profileState.getFrom(), "from_main")) {
            return false;
        }
        C19511011Ez c19511011Ez = myProfileGuideWidgetLIZJ.c;
        Intrinsics.checkNotNull(c19511011Ez);
        C11F5 surveyData = profileGuideState.getSurveyData();
        c19511011Ez.getClass();
        if (surveyData == null || (strLIZIZ = surveyData.LIZIZ()) == null || !(!StringsKt__StringsKt.isBlank(strLIZIZ))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.ss.android.ugc.aweme.profile.widgets.popview.SurveyDeterminedPopViewTask$runAsyncTask$1] */
    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(1400)) {
            C549160LYx.LIZ(this, true);
            return;
        }
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null) {
            ?? r3 = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.profile.widgets.popview.SurveyDeterminedPopViewTask.runAsyncTask.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            };
            C414900G8n.LIZ().LIZ = new SurveyCallbackImpl(myProfileGuideWidgetLIZJ.LJI());
            C414900G8n.LIZ().LIZIZ(r3);
            MyProfileGuideViewModel myProfileGuideViewModelLJI = myProfileGuideWidgetLIZJ.LJI();
            if (myProfileGuideViewModelLJI != null) {
                myProfileGuideViewModelLJI.Yk1(new ALambdaS922S0100000_38(this, 797));
            }
        }
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null) {
            myProfileGuideWidgetLIZJ.LJIIIIZZ(wrapper);
        }
    }
}
