package com.bytedance.bdp.appbase.view;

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
    public final Activity LIZ;
    public final int LIZIZ;
    public View LIZJ;
    public int LIZLLL;
    public View LJ;

    public static boolean isGlobalEnabled() {
        return true;
    }

    public static boolean isEnabled() {
        return isGlobalEnabled();
    }

    public void statusBarToImmersed() {
        View view = this.LJ;
        if (view == null) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), this.LIZLLL + DevicesUtil.getStatusBarHeight(this.LIZ), this.LJ.getPaddingRight(), this.LJ.getPaddingBottom());
        this.LIZJ.setVisibility(0);
    }

    public void statusBarToUnImmersed() {
        View view = this.LJ;
        if (view == null) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), this.LIZLLL, this.LJ.getPaddingRight(), this.LJ.getPaddingBottom());
        this.LIZJ.setVisibility(8);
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
        this.LIZJ.setBackgroundColor(i);
    }

    public void setUseLightStatusBarInternal(boolean z) {
        setUseLightStatusBar(this.LIZ.getWindow(), z);
    }

    public void setup(boolean z) {
        Window window = this.LIZ.getWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        Activity activity = this.LIZ;
        int i = this.LIZIZ;
        int statusBarHeight = DevicesUtil.getStatusBarHeight(activity);
        View view = new View(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, statusBarHeight));
        view.setBackgroundColor(i);
        this.LIZJ = view;
        if (!z) {
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow())).addView(this.LIZJ);
            View childAt = ((ViewGroup) this.LIZ.findViewById(R.id.content)).getChildAt(0);
            this.LJ = childAt;
            this.LIZLLL = childAt.getPaddingTop();
            statusBarToImmersed();
        }
    }

    public ImmersedStatusBarHelper(Activity activity, ImmersedStatusBarConfig immersedStatusBarConfig) {
        this.LIZ = activity;
        this.LIZIZ = immersedStatusBarConfig.mStatusBarColor;
    }

    public static void setUseLightStatusBar(Window window, boolean z) {
        int i;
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
