package com.ss.android.ugc.aweme.homepage.api.ui;

import X.C0UW4;
import X.C858730Xfg;
import X.InterfaceC1020910cZ4;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.homepage.api.constant.Quadruple;
import com.ss.android.ugc.aweme.tetris.State;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* loaded from: classes40.dex */
public interface HomePageUIFrameService {
    void addTabToMainPageFragment(InterfaceC1020910cZ4 interfaceC1020910cZ4, Intent intent, FragmentActivity fragmentActivity);

    void afterTabChangedInMainPageFragment(String str);

    void buildTetrisNodeInHomePage(FragmentActivity fragmentActivity);

    C858730Xfg getBuilderForFragmentInHomePageActivity();

    C0UW4<State> getComponentLogger();

    Quadruple<String[], int[], String[], String[]> getContentForMainFragment();

    boolean getEdgeLeftSlideGuideEnable();

    int getEdgeLeftSlideWidth(String str);

    int getFullGuideTriggerPlayProgress();

    Class<? extends Activity> getHomePageInflateActivityClass();

    Class<?> getItemForMainPageFragment(String str);

    Fragment getItemForPagerInMainFragment(int i, String str);

    Intent getMainActivityIntent(Context context);

    Class<?> getMainRootFragmentClass();

    String getSecondTabDesc(Context context);

    String getTagForCurrentTabInMainPageFragment(String str, String str2);

    boolean isFullGuideMigratePizza();

    boolean isSlideToProfileEnable(String str);

    void runInTabHostRunnable(AbsFragment absFragment);

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "IMFBarContainerAbility.updateContainerVisibility", imports = {}))
    void setTitleTabVisibility(boolean z, String str);
}
