package com.ss.android.ugc.aweme.teen.homepage.uitls;

import X.C1303610jv2;
import X.InterfaceC1303640jv5;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.TeenPopoverHelper;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.bottomview.MainBottomTabView;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenHomeTabPopoverGuideComponent extends TeenBaseFragmentComponent implements InterfaceC1303640jv5 {
    public static final /* synthetic */ int f = 0;
    public TeenHomeTabC2PopoverHelper b;
    public final Lazy c = LLFZ(C1303610jv2.class);
    public final Lazy d = LLFZ(TeenFeedStatusVM.class);
    public final Lazy e = LLFZ(HomePageTabActivityVM.class);

    public static void LLIIZ() {
        TeenPopoverHelper teenPopoverHelper = TeenPopoverHelper.LJ;
        if (teenPopoverHelper != null && teenPopoverHelper.LIZIZ == 700) {
            TeenPopoverHelper.dismiss$default(teenPopoverHelper, false, 1, null);
        }
    }

    public final MainBottomTabView LLIL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getFragment().getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qdv);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        return (MainBottomTabView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        super.onDestroyView();
        C1303610jv2 c1303610jv2 = (C1303610jv2) this.c.getValue();
        if (c1303610jv2 != null) {
            ((CopyOnWriteArrayList) c1303610jv2.f).remove(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        MutableLiveData<Boolean> recommendTabSelectedEvent;
        HomePageTabActivityVM homePageTabActivityVM = (HomePageTabActivityVM) this.e.getValue();
        MutableLiveData<Pair<Boolean, String>> recommendC2SelectedEvent = null;
        if (homePageTabActivityVM != null) {
            recommendTabSelectedEvent = homePageTabActivityVM.getRecommendTabSelectedEvent();
        } else {
            recommendTabSelectedEvent = null;
        }
        LLIILZL(recommendTabSelectedEvent, new ALambdaS912S0100000_28(this, 496));
        HomePageTabActivityVM homePageTabActivityVM2 = (HomePageTabActivityVM) this.e.getValue();
        if (homePageTabActivityVM2 != null) {
            recommendC2SelectedEvent = homePageTabActivityVM2.getRecommendC2SelectedEvent();
        }
        LLIILZL(recommendC2SelectedEvent, new ALambdaS912S0100000_28(this, 497));
    }

    @Override // X.InterfaceC1303640jv5
    public final void K3(String str, String str2) {
        if (Intrinsics.areEqual(str2, "TEEN_TAB_HOME") && !Intrinsics.areEqual(str, "TEEN_TAB_HOME")) {
            LLIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        String currentTab;
        super.onViewCreated(view, bundle);
        C1303610jv2 c1303610jv2 = (C1303610jv2) this.c.getValue();
        if (c1303610jv2 != null) {
            c1303610jv2.Yk1(this);
        }
        MainBottomTabView mainBottomTabViewLLIL = LLIL();
        if (mainBottomTabViewLLIL != null) {
            currentTab = mainBottomTabViewLLIL.getCurrentTab();
        } else {
            currentTab = null;
        }
        if (Intrinsics.areEqual(currentTab, "TEEN_TAB_HOME")) {
            TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 844), AFLambdaS326S0000000_28.get$arr$(603));
        }
    }
}
