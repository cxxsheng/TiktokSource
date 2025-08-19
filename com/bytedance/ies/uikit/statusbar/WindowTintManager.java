package com.bytedance.ies.uikit.statusbar;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public class WindowTintManager {
    public static String sNavBarOverride;
    public final SystemBarConfig mConfig;
    public int mFlag;
    public boolean mNavBarAvailable;
    public boolean mNavBarTintEnabled;
    public View mNavBarTintView;
    public View mRootView;
    public boolean mStatusBarAvailable;
    public boolean mStatusBarTintEnabled;
    public View mStatusBarTintView;

    public static class SystemBarConfig {
        public final int mActionBarHeight;
        public final boolean mHasNavigationBar;
        public final boolean mInPortrait;
        public final int mNavigationBarHeight;
        public final int mNavigationBarWidth;
        public final float mSmallestWidthDp;
        public final int mStatusBarHeight;
        public final boolean mTranslucentNavBar;
        public final boolean mTranslucentStatusBar;

        public int getActionBarHeight() {
            return this.mActionBarHeight;
        }

        public int getNavigationBarHeight() {
            return this.mNavigationBarHeight;
        }

        public int getNavigationBarWidth() {
            return this.mNavigationBarWidth;
        }

        public int getStatusBarHeight() {
            return this.mStatusBarHeight;
        }

        public boolean hasNavigtionBar() {
            return this.mHasNavigationBar;
        }

        public int getPixelInsetBottom() {
            if (this.mTranslucentNavBar && isNavigationAtBottom()) {
                return this.mNavigationBarHeight;
            }
            return 0;
        }

        public int getPixelInsetRight() {
            if (this.mTranslucentNavBar && !isNavigationAtBottom()) {
                return this.mNavigationBarWidth;
            }
            return 0;
        }

        public boolean isNavigationAtBottom() {
            if (this.mSmallestWidthDp < 600.0f && !this.mInPortrait) {
                return false;
            }
            return true;
        }

        public int getPixelInsetTop(boolean z) {
            int i;
            int i2 = 0;
            if (this.mTranslucentStatusBar) {
                i = this.mStatusBarHeight;
            } else {
                i = 0;
            }
            if (z) {
                i2 = this.mActionBarHeight;
            }
            return i + i2;
        }

        private int getActionBarHeight(Context context) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
            return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }

        private int getNavigationBarHeight(Context context) {
            String str;
            Resources resources = context.getResources();
            if (hasNavBar(context)) {
                if (this.mInPortrait) {
                    str = "navigation_bar_height";
                } else {
                    str = "navigation_bar_height_landscape";
                }
                return getInternalDimensionSize(resources, str);
            }
            return 0;
        }

        private int getNavigationBarWidth(Context context) {
            Resources resources = context.getResources();
            if (hasNavBar(context)) {
                return getInternalDimensionSize(resources, "navigation_bar_width");
            }
            return 0;
        }

        private float getSmallestWidthDp(Activity activity) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            float f = displayMetrics.widthPixels;
            float f2 = displayMetrics.density;
            return Math.min(f / f2, displayMetrics.heightPixels / f2);
        }

        private boolean hasNavBar(Context context) throws Resources.NotFoundException {
            Resources resources = context.getResources();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "config_showNavigationBar", "bool", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                boolean z = resources.getBoolean(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                if (ProfileManager.VERSION.equals(WindowTintManager.sNavBarOverride)) {
                    return false;
                }
                if ("0".equals(WindowTintManager.sNavBarOverride)) {
                    return true;
                }
                return z;
            }
            return !ViewConfiguration.get(context).hasPermanentMenuKey();
        }

        private int getInternalDimensionSize(Resources resources, String str) {
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, str, "dimen", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                return resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            }
            return 0;
        }

        public SystemBarConfig(Activity activity, boolean z, boolean z2) {
            boolean z3;
            Resources resources = activity.getResources();
            if (resources.getConfiguration().orientation == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.mInPortrait = z3;
            this.mSmallestWidthDp = getSmallestWidthDp(activity);
            this.mStatusBarHeight = getInternalDimensionSize(resources, "status_bar_height");
            this.mActionBarHeight = getActionBarHeight(activity);
            int navigationBarHeight = getNavigationBarHeight(activity);
            this.mNavigationBarHeight = navigationBarHeight;
            this.mNavigationBarWidth = getNavigationBarWidth(activity);
            this.mHasNavigationBar = navigationBarHeight > 0;
            this.mTranslucentStatusBar = z;
            this.mTranslucentNavBar = z2;
        }
    }

    public SystemBarConfig getConfig() {
        return this.mConfig;
    }

    public int getFlag() {
        return this.mFlag;
    }

    public boolean isNavBarTintEnabled() {
        return this.mNavBarTintEnabled;
    }

    public boolean isStatusBarTintEnabled() {
        return this.mStatusBarTintEnabled;
    }

    public int getStatusBarHeight() {
        return this.mConfig.getStatusBarHeight();
    }

    static {
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getDeclaredMethod(FetchV3Method.METHOD_GET, String.class);
            declaredMethod.setAccessible(true);
            sNavBarOverride = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{"qemu.hw.mainkeys"});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.uik.sta14.WindowTintManager", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            sNavBarOverride = null;
        }
    }

    public void setTintAlpha(float f) {
        setStatusBarAlpha(f);
        setNavigationBarAlpha(f);
    }

    public void setTintColor(int i) {
        setStatusBarTintColor(i);
        setNavigationBarTintColor(i);
    }

    public void setTintDrawable(Drawable drawable) {
        setStatusBarTintDrawable(drawable);
        setNavigationBarTintDrawable(drawable);
    }

    public void setTintResource(int i) {
        setStatusBarTintResource(i);
        setNavigationBarTintResource(i);
    }

    public void setNavigationBarAlpha(float f) {
        if (this.mNavBarAvailable) {
            this.mNavBarTintView.setAlpha(f);
        }
    }

    public void setNavigationBarTintColor(int i) {
        if (this.mNavBarAvailable) {
            this.mNavBarTintView.setBackgroundColor(i);
        }
    }

    public void setNavigationBarTintDrawable(Drawable drawable) {
        if (this.mNavBarAvailable) {
            this.mNavBarTintView.setBackgroundDrawable(drawable);
        }
    }

    public void setNavigationBarTintResource(int i) {
        if (this.mNavBarAvailable) {
            this.mNavBarTintView.setBackgroundResource(i);
        }
    }

    public void setStatusBarAlpha(float f) {
        if (this.mStatusBarAvailable) {
            this.mStatusBarTintView.setAlpha(f);
        }
    }

    public void setStatusBarTintColor(int i) {
        if (this.mStatusBarAvailable) {
            this.mStatusBarTintView.setBackgroundColor(i);
        }
    }

    public void setStatusBarTintDrawable(Drawable drawable) {
        if (this.mStatusBarAvailable) {
            this.mStatusBarTintView.setBackgroundDrawable(drawable);
        }
    }

    public void setStatusBarTintResource(int i) {
        if (this.mStatusBarAvailable) {
            this.mStatusBarTintView.setBackgroundResource(i);
        }
    }

    public void setNavigationBarTintEnabled(boolean z) {
        int i;
        this.mNavBarTintEnabled = z;
        if (this.mNavBarAvailable) {
            View view = this.mNavBarTintView;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public void setStatusBarTintEnabled(boolean z) {
        int i;
        this.mStatusBarTintEnabled = z;
        if (this.mStatusBarAvailable) {
            View view = this.mStatusBarTintView;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public void changeStatusBarVisual(int i) {
        if (this.mStatusBarTintView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.mRootView.getLayoutParams();
        if (i == this.mStatusBarTintView.getVisibility()) {
            return;
        }
        this.mStatusBarTintView.setVisibility(i);
        if (i == 8) {
            ((FrameLayout.LayoutParams) layoutParams).topMargin -= this.mConfig.getStatusBarHeight();
        } else {
            ((FrameLayout.LayoutParams) layoutParams).topMargin += this.mConfig.getStatusBarHeight();
        }
    }

    public WindowTintManager(Activity activity, View view, int i) {
        Window window = activity.getWindow();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        this.mRootView = view;
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(new int[]{R.attr.windowTranslucentStatus, R.attr.windowTranslucentNavigation});
        try {
            this.mStatusBarAvailable = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.mNavBarAvailable = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
            int i2 = window.getAttributes().flags;
            if (((67108864 & i2) != 0 || (Integer.MIN_VALUE & i2) != 0) && (i & 1) == 0) {
                this.mStatusBarAvailable = true;
            }
            if ((i2 & 134217728) != 0) {
                this.mNavBarAvailable = true;
            }
            SystemBarConfig systemBarConfig = new SystemBarConfig(activity, this.mStatusBarAvailable, this.mNavBarAvailable);
            this.mConfig = systemBarConfig;
            if (!systemBarConfig.hasNavigtionBar()) {
                this.mNavBarAvailable = false;
            }
            if (this.mStatusBarAvailable) {
                setupStatusBarView(activity, viewGroup, view);
            }
            if (this.mNavBarAvailable) {
                setupNavBarView(activity, viewGroup, view);
            }
            this.mFlag = i;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private void setupNavBarView(Context context, ViewGroup viewGroup, View view) {
        FrameLayout.LayoutParams layoutParams;
        this.mNavBarTintView = new View(context);
        if (this.mConfig.isNavigationAtBottom()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.mConfig.getNavigationBarHeight());
            layoutParams.gravity = 80;
            if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) view.getLayoutParams()).bottomMargin = this.mConfig.getNavigationBarHeight();
            }
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.mConfig.getNavigationBarWidth(), -1);
            layoutParams.gravity = 5;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mNavBarTintView, layoutParams);
        this.mNavBarTintView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.mNavBarTintView.setVisibility(8);
        viewGroup.addView(this.mNavBarTintView);
    }

    private void setupStatusBarView(Context context, ViewGroup viewGroup, View view) {
        this.mStatusBarTintView = new View(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.mConfig.getStatusBarHeight());
        layoutParams.gravity = 48;
        if (this.mNavBarAvailable && !this.mConfig.isNavigationAtBottom()) {
            layoutParams.rightMargin = this.mConfig.getNavigationBarWidth();
        }
        if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = this.mConfig.getStatusBarHeight();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mStatusBarTintView, layoutParams);
        this.mStatusBarTintView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.mStatusBarTintView.setVisibility(8);
        viewGroup.addView(this.mStatusBarTintView);
    }
}
