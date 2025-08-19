package com.ss.android.ugc.aweme.api.tab.ability;

import X.C2209671BTm;
import X.InterfaceC2208671BPq;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;

/* loaded from: classes42.dex */
public interface ITopTabAbility extends IAbility, IHomeTabAbilityCommon {
    void announceAccessibility(String str, String str2);

    boolean canShowShadowBackground();

    void checkBadgeColorFilter(int i, View view);

    String currentSelectTab(boolean z);

    String currentShowTab(boolean z);

    void enableViewPagerPaging(boolean z);

    void focusAccessibility(String str);

    int[] getContainerRootViewPosition();

    Map<String, Pair<String, List<String>>> getCurrentShowTabNameMapId();

    String getEnterFrom(String str, boolean z);

    String getEnterFromByType(String str);

    String getEnterMethodByType(String str);

    Fragment getFragment(Context context, String str, String str2);

    View getRightIcon(String str);

    int getStyle(String str);

    <T extends IAbility> T getTabAbility(Class<T> cls);

    View getTabContentView(String str);

    int getTabEnterMethod();

    String getTabId(int i, boolean z);

    HomePageTopTabIndicatorType getTabIndicatorType(int i);

    Map<String, Float> getTabVisiblePercentage();

    C2209671BTm getViewModel();

    void hideRightIcon(String str, boolean z);

    boolean isBottomDarkMode(int i);

    boolean isCurrentBottomDarkMode(boolean z);

    boolean isCurrentDarkMode(boolean z);

    boolean isDarkMode(int i);

    boolean isShowOnLast(String str);

    boolean isTabScrolling();

    boolean isTabVisibleByPercentage(String str);

    void onEnter(String str, Bundle bundle, String str2);

    @Deprecated(message = "新增tab请使用新埋点enter_homepage_tab，需区分enterType请使用onEnter")
    void onEnterMob(String str, Map<String, String> map, String str2);

    @Deprecated(message = "新增tab请使用新埋点enter_homepage_tab，需区分exitType请使用onLeave")
    void onExitMob(String str, Map<String, String> map, String str2);

    void onHide();

    boolean onInterceptMob(String str);

    void onLeave(String str, Bundle bundle, String str2);

    void onRefreshMob(String str, Map<String, String> map, String str2);

    void onShow();

    void playViewAnimation(String str, int i, Animation animation);

    void preInflate(String str, int i);

    void refreshTabContainer();

    void refreshTheme(Boolean bool);

    void resetTab(String str);

    void scrollToShowTabWhenItHide(String str);

    @Deprecated(message = "use IHomePageRouteAbility.landTo() instead")
    void setCurrentItem(int i, boolean z);

    void setOnTopTabChangedListener(InterfaceC2208671BPq interfaceC2208671BPq);

    boolean setRightIconSize(String str, int i, int i2, int i3);

    void setTabEnterMethod(int i, int i2);

    void setViewPager(FlippableViewPager flippableViewPager);

    void showRightIcon(String str, boolean z);

    boolean tabViewCompletedShow(String str);

    void updateContentDescription();

    void updateIndicator(Integer num);

    void updateIndicatorPosition(boolean z);

    void updateRightIcon(String str, float f);

    void updateRightIcon(String str, int i, int i2, int i3);

    void updateStyle(String str, int i);

    void updateTabSpace();
}
