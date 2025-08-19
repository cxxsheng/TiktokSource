package com.ss.android.ugc.aweme.main.homepageImpl;

import X.C0UW4;
import X.C1328330kYu;
import X.C19WO;
import X.C2209551BTa;
import X.C788130Up6;
import X.C858730Xfg;
import X.InterfaceC1020910cZ4;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.api.constant.Quadruple;
import com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class HomePageUIFrameServiceCommonImpl implements HomePageUIFrameService {
    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ void addTabToMainPageFragment(InterfaceC1020910cZ4 interfaceC1020910cZ4, Intent intent, FragmentActivity fragmentActivity);

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ void afterTabChangedInMainPageFragment(String str);

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ void buildTetrisNodeInHomePage(FragmentActivity fragmentActivity);

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ C858730Xfg getBuilderForFragmentInHomePageActivity();

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ C0UW4<State> getComponentLogger();

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ Quadruple<String[], int[], String[], String[]> getContentForMainFragment();

    public abstract /* synthetic */ Triple<String[], int[], String[]> getContentForMainFragment(Context context);

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ boolean getEdgeLeftSlideGuideEnable();

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ int getEdgeLeftSlideWidth(String str);

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ int getFullGuideTriggerPlayProgress();

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ Class<? extends Activity> getHomePageInflateActivityClass();

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ Class<?> getItemForMainPageFragment(String str);

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ Fragment getItemForPagerInMainFragment(int i, String str);

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ Intent getMainActivityIntent(Context context);

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ Class<?> getMainRootFragmentClass();

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ String getSecondTabDesc(Context context);

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ boolean isFullGuideMigratePizza();

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public abstract /* synthetic */ boolean isSlideToProfileEnable(String str);

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public void runInTabHostRunnable(AbsFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.isViewValid()) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = fragment.getActivity();
            Intrinsics.checkNotNull(activity);
            c788130Up6.getClass();
            C19WO c19wo = (C19WO) C788130Up6.LJFF(C19WO.class, activity);
            if (c19wo != null) {
                c19wo.Vo();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public void setTitleTabVisibility(boolean z, String caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        EventBusWrapper.post(new C2209551BTa(z, caller, 0));
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public String getTagForCurrentTabInMainPageFragment(String str, String str2) {
        boolean z;
        if ((Intrinsics.areEqual("NOTIFICATION", str2) || Intrinsics.areEqual("USER", str2)) && !AccountProxyService.userService().isLogin()) {
            z = true;
        } else {
            z = false;
        }
        if ((!Intrinsics.areEqual("USER", str2) || !C1328330kYu.LIZIZ.LJ()) && z) {
            return "";
        }
        return str2;
    }
}
