package com.bytedance.minigame.merge.appbase.base.ui.titlebar;

/* loaded from: classes45.dex */
public interface IAppTitleBar {
    void setCloseBtnStatus(boolean z);

    void setHomeBtnStatus(boolean z);

    void setNavigationBarAlpha(float f);

    void setNavigationBarBackgroundColor(String str);

    void setNavigationBarLoading(boolean z);

    void setNavigationBarTextStyle(String str);

    void setNavigationBarTitleText(String str);

    void setNavigationBarTopPadding(int i);

    void setNavigationStyle(String str);

    void setTitleBarRadius(float f, float f2, float f3, float f4);

    void setTitleVisible(boolean z);

    void setTransparentTitle(String str);

    void updateCapsuleButtonVisible(boolean z);

    void updateStatusBarVisible(boolean z);
}
