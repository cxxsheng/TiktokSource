package com.bytedance.minigame.merge.appbase.view;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;

/* loaded from: classes30.dex */
public class ImmersedStatusBarHelper {
    public static boolean sIsEnable = true;
    public static boolean sIsInit;
    public static boolean sOreoStatusBarDrawBackground;
    public Activity mActivity;
    public View mFakeStatusBar;
    public boolean mFitsSystemWindows;
    public View mRootView;
    public boolean mSelfEnable;
    public int mStatusBarColor;
    public int mStatusBarPaddingTop;

    public static boolean isEnabled() {
        return isGlobalEnabled();
    }

    public static boolean isGlobalEnabled() {
        if (sIsEnable) {
            return true;
        }
        return false;
    }

    private boolean isGlobalAndSelfEnabled() {
        if (this.mSelfEnable && isGlobalEnabled()) {
            return true;
        }
        return false;
    }

    public void statusBarToImmersed() {
        View view = this.mRootView;
        if (view == null) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), this.mStatusBarPaddingTop + DevicesUtil.getStatusBarHeight(this.mActivity), this.mRootView.getPaddingRight(), this.mRootView.getPaddingBottom());
        this.mFakeStatusBar.setVisibility(0);
    }

    public void statusBarToUnImmersed() {
        View view = this.mRootView;
        if (view == null) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), this.mStatusBarPaddingTop, this.mRootView.getPaddingRight(), this.mRootView.getPaddingBottom());
        this.mFakeStatusBar.setVisibility(8);
    }

    public static class ImmersedStatusBarConfig {
        public int mStatusBarColor = -1;
        public boolean mFitsSystemWindows = true;
        public boolean mEnable = true;

        public ImmersedStatusBarConfig setEnable(boolean z) {
            this.mEnable = z;
            return this;
        }

        public ImmersedStatusBarConfig setFitsSystemWindows(boolean z) {
            this.mFitsSystemWindows = z;
            return this;
        }

        public ImmersedStatusBarConfig setStatusBarColor(int i) {
            this.mStatusBarColor = i;
            return this;
        }
    }

    public void setColor(int i) {
        this.mFakeStatusBar.setBackgroundColor(i);
    }

    public void setUseLightStatusBarInternal(boolean z) {
        setUseLightStatusBar(this.mActivity.getWindow(), z);
    }

    public void setup(boolean z) {
        Window window = this.mActivity.getWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        this.mFakeStatusBar = createStatusView(this.mActivity, this.mStatusBarColor);
        if (!z) {
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mActivity.getWindow())).addView(this.mFakeStatusBar);
            View childAt = ((ViewGroup) this.mActivity.findViewById(R.id.content)).getChildAt(0);
            this.mRootView = childAt;
            this.mStatusBarPaddingTop = childAt.getPaddingTop();
            statusBarToImmersed();
        }
    }

    public ImmersedStatusBarHelper(Activity activity, ImmersedStatusBarConfig immersedStatusBarConfig) {
        this.mActivity = activity;
        this.mStatusBarColor = immersedStatusBarConfig.mStatusBarColor;
        this.mFitsSystemWindows = immersedStatusBarConfig.mFitsSystemWindows;
        this.mSelfEnable = immersedStatusBarConfig.mEnable;
    }

    public static View createStatusView(Activity activity, int i) {
        int statusBarHeight = DevicesUtil.getStatusBarHeight(activity);
        View view = new View(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, statusBarHeight));
        view.setBackgroundColor(i);
        return view;
    }

    public static void setUseLightStatusBar(Window window, boolean z) {
        int i;
        if (sIsEnable) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (z) {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
            } else {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
            if (DevicesUtil.isMiui()) {
                DevicesUtil.setMiuiStatusBarDarkMode(z, window);
            }
        }
    }
}
