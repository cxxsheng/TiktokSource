package com.gyf.barlibrary;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttm.player.MediaPlayer;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class ImmersionBar {
    public static final int IMMERSION_NAVIGATION_BAR_VIEW = 2131382001;
    public static final int IMMERSION_STATUS_BAR_VIEW = 2131382002;
    public static Map<String, ImmersionBar> mImmersionBarMap = new HashMap();
    public Activity mActivity;
    public BarConfig mBarConfig;
    public BarParams mBarParams;
    public ViewGroup mContentView;
    public ViewGroup mDecorView;
    public Dialog mDialog;
    public FitsKeyboard mFitsKeyboard;
    public int mFitsStatusBarType;
    public Fragment mFragment;
    public boolean mHasNavigationBarColor;
    public String mImmersionBarName;
    public boolean mIsFitsLayoutOverlap;
    public boolean mIsFitsNotch;
    public boolean mIsFragment;
    public int mNavigationBarHeight;
    public int mNavigationBarWidth;
    public ContentObserver mNavigationObserver;
    public int mPaddingBottom;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingTop;
    public Map<String, BarParams> mTagMap;
    public Window mWindow;

    public static void android_content_ContentResolver_fork_by_transmit_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (contentObserver != null) {
            CallbackContextCarrier.captureAndSet(contentObserver);
        }
        com_gyf_barlibrary_ImmersionBar_936477288_android_content_ContentResolver_registerContentObserver(contentResolver, uri, z, contentObserver);
    }

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.gyf.barlibrary.ImmersionBar.setupStatusBarView()");
    }

    public static void com_gyf_barlibrary_ImmersionBar_84653449_android_content_ContentResolver_unregisterContentObserver(ContentResolver contentResolver, ContentObserver contentObserver) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(contentObserver);
            return;
        }
        Object[] objArr = {contentObserver};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(contentObserver);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(84653449);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(contentObserver);
    }

    public static void com_gyf_barlibrary_ImmersionBar_936477288_android_content_ContentResolver_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (HeliosOptimize.shouldSkip(100600, contentResolver)) {
            contentResolver.registerContentObserver(uri, z, contentObserver);
            return;
        }
        Object[] objArr = {uri, Boolean.valueOf(z), contentObserver};
        if (HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
            contentResolver.registerContentObserver(uri, z, contentObserver);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(936477288);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.registerContentObserver(uri, z, contentObserver);
    }

    public BarParams getBarParams() {
        return this.mBarParams;
    }

    public int getPaddingBottom() {
        return this.mPaddingBottom;
    }

    public int getPaddingLeft() {
        return this.mPaddingLeft;
    }

    public int getPaddingRight() {
        return this.mPaddingRight;
    }

    public int getPaddingTop() {
        return this.mPaddingTop;
    }

    public ImmersionBar transparentStatusBar() {
        this.mBarParams.statusBarColor = 0;
        return this;
    }

    public static boolean isSupportNavigationIconDark() {
        if (!OSUtils.isMIUI6Later() && Build.VERSION.SDK_INT < 26) {
            return false;
        }
        return true;
    }

    public static boolean isSupportStatusBarDarkFont() {
        if (!OSUtils.isMIUI6Later()) {
            OSUtils.isFlymeOS4Later();
            return true;
        }
        return true;
    }

    public void init() {
        updateBarParams();
        setBar();
        fitsLayoutOverlap();
        fitsKeyboard();
        transformView();
    }

    public ImmersionBar reset() {
        this.mBarParams = new BarParams();
        this.mFitsStatusBarType = 0;
        return this;
    }

    public ImmersionBar transparentBar() {
        BarParams barParams = this.mBarParams;
        barParams.statusBarColor = 0;
        barParams.navigationBarColor = 0;
        barParams.useDefaultNavigationBarColor = false;
        barParams.fullScreen = true;
        return this;
    }

    public ImmersionBar transparentNavigationBar() {
        BarParams barParams = this.mBarParams;
        barParams.navigationBarColor = 0;
        barParams.useDefaultNavigationBarColor = false;
        barParams.fullScreen = true;
        return this;
    }

    private void checkNavigationBarFlag() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 26) {
            BarParams barParams = this.mBarParams;
            if (barParams.useDefaultNavigationBarColor) {
                if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mWindow)) & 16) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                barParams.navigationBarDarkIcon = z;
            }
        }
    }

    private void checkNavigationBarInitialized() {
        if (this.mBarParams.useDefaultNavigationBarColor) {
            this.mBarParams.navigationBarColor = this.mWindow.getNavigationBarColor();
        }
    }

    private void fitsNotchScreen() {
        if (Build.VERSION.SDK_INT >= 28 && !this.mIsFitsNotch) {
            WindowManager.LayoutParams attributes = this.mWindow.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            this.mWindow.setAttributes(attributes);
            this.mIsFitsNotch = true;
        }
    }

    private void fitsWindows() {
        if (!OSUtils.isEMUI3_x()) {
            fitsWindowsAboveLOLLIPOP();
            return;
        }
        fitsWindowsBelowLOLLIPOP();
        if (this.mIsFragment || !OSUtils.isEMUI3_x()) {
            return;
        }
        fitsWindowsEMUI();
    }

    private void initParams() {
        this.mBarParams = new BarParams();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mWindow);
        this.mDecorView = viewGroup;
        this.mContentView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.content);
    }

    public void cancelListener() {
        Activity activity = this.mActivity;
        if (activity != null) {
            if (this.mNavigationObserver != null) {
                com_gyf_barlibrary_ImmersionBar_84653449_android_content_ContentResolver_unregisterContentObserver(activity.getContentResolver(), this.mNavigationObserver);
                this.mNavigationObserver = null;
            }
            FitsKeyboard fitsKeyboard = this.mFitsKeyboard;
            if (fitsKeyboard != null) {
                fitsKeyboard.cancel();
                this.mFitsKeyboard = null;
            }
        }
    }

    public ImmersionBar removeSupportAllView() {
        if (this.mBarParams.viewMap.size() != 0) {
            this.mBarParams.viewMap.clear();
        }
        return this;
    }

    /* renamed from: com.gyf.barlibrary.ImmersionBar$3, reason: invalid class name */
    /* loaded from: classes22.dex */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] $SwitchMap$com$gyf$barlibrary$BarHide;

        static {
            int[] iArr = new int[BarHide.values().length];
            $SwitchMap$com$gyf$barlibrary$BarHide = iArr;
            try {
                iArr[BarHide.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$gyf$barlibrary$BarHide[BarHide.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$gyf$barlibrary$BarHide[BarHide.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$gyf$barlibrary$BarHide[BarHide.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void adjustDarkModeParams() {
        boolean z;
        BarParams barParams = this.mBarParams;
        boolean z2 = true;
        if (barParams.autoStatusBarDarkModeEnable) {
            int i = barParams.statusBarColor;
            if (i != 0 && i > -4539718) {
                z = true;
            } else {
                z = false;
            }
            statusBarDarkFont(z, barParams.autoStatusBarDarkModeAlpha);
        }
        BarParams barParams2 = this.mBarParams;
        if (barParams2.autoNavigationBarDarkModeEnable) {
            int i2 = barParams2.navigationBarColor;
            if (i2 == 0 || i2 <= -4539718) {
                z2 = false;
            }
            navigationBarDarkIcon(z2, barParams2.autoNavigationBarDarkModeAlpha);
        }
    }

    private void fitsLayoutOverlap() {
        if (!this.mIsFitsLayoutOverlap) {
            int i = this.mFitsStatusBarType;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        setStatusBarView(this.mActivity, this.mBarParams.statusBarView);
                        this.mIsFitsLayoutOverlap = true;
                        return;
                    }
                    return;
                }
                setTitleBarMarginTop(this.mActivity, this.mBarParams.titleBarView);
                this.mIsFitsLayoutOverlap = true;
                return;
            }
            setTitleBar(this.mActivity, this.mBarParams.titleBarView);
            this.mIsFitsLayoutOverlap = true;
        }
    }

    private void updateBarParams() {
        ImmersionBar immersionBar;
        adjustDarkModeParams();
        if (OSUtils.isEMUI3_x()) {
            BarParams barParams = this.mBarParams;
            if (barParams.navigationBarWithKitkatEnable) {
                barParams.navigationBarWithKitkatEnable = barParams.navigationBarWithEMUI3Enable;
            }
        }
        this.mBarConfig = new BarConfig(this.mActivity);
        if (this.mIsFragment && (immersionBar = mImmersionBarMap.get(this.mActivity.toString())) != null) {
            immersionBar.mBarParams = this.mBarParams;
        }
    }

    public void destroy() {
        cancelListener();
        Iterator<Map.Entry<String, ImmersionBar>> it = mImmersionBarMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, ImmersionBar> next = it.next();
            if (next.getKey().contains(this.mImmersionBarName) || next.getKey().equals(this.mImmersionBarName)) {
                it.remove();
            }
        }
    }

    private void fitsKeyboard() {
        if (!this.mIsFragment) {
            if (this.mBarParams.keyboardEnable) {
                if (this.mFitsKeyboard == null) {
                    this.mFitsKeyboard = new FitsKeyboard(this, this.mActivity, this.mWindow);
                }
                this.mFitsKeyboard.enable(this.mBarParams.keyboardMode);
                return;
            } else {
                FitsKeyboard fitsKeyboard = this.mFitsKeyboard;
                if (fitsKeyboard == null) {
                    return;
                }
                fitsKeyboard.disable();
                return;
            }
        }
        ImmersionBar immersionBar = mImmersionBarMap.get(this.mActivity.toString());
        if (immersionBar == null) {
            return;
        }
        if (immersionBar.mBarParams.keyboardEnable) {
            if (immersionBar.mFitsKeyboard == null) {
                immersionBar.mFitsKeyboard = new FitsKeyboard(immersionBar, immersionBar.mActivity, immersionBar.mWindow);
            }
            immersionBar.mFitsKeyboard.enable(immersionBar.mBarParams.keyboardMode);
        } else {
            FitsKeyboard fitsKeyboard2 = immersionBar.mFitsKeyboard;
            if (fitsKeyboard2 == null) {
                return;
            }
            fitsKeyboard2.disable();
        }
    }

    private void fitsWindowsAboveLOLLIPOP() {
        int statusBarHeight;
        if (checkFitsSystemWindows(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mDecorView, R.id.content))) {
            if (this.mBarParams.isSupportActionBar) {
                setPadding(0, this.mBarConfig.getActionBarHeight(), 0, 0);
                return;
            }
            return;
        }
        if (this.mBarParams.fits && this.mFitsStatusBarType == 4) {
            statusBarHeight = this.mBarConfig.getStatusBarHeight();
        } else {
            statusBarHeight = 0;
        }
        if (this.mBarParams.isSupportActionBar) {
            statusBarHeight = this.mBarConfig.getStatusBarHeight() + this.mBarConfig.getActionBarHeight();
        }
        setPadding(0, statusBarHeight, 0, 0);
    }

    private void fitsWindowsEMUI() {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mDecorView, IMMERSION_NAVIGATION_BAR_VIEW);
        BarParams barParams = this.mBarParams;
        if (barParams.navigationBarEnable && barParams.navigationBarWithKitkatEnable) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && this.mNavigationObserver == null) {
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "ImmersionBar_fitsWindowsEMUI");
                this.mNavigationObserver = new ContentObserver(transmitHandler) { // from class: com.gyf.barlibrary.ImmersionBar.1
                    public AsyncContext _async_context;

                    @Override // android.database.ContentObserver
                    public void onChange(boolean z) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            com_gyf_barlibrary_ImmersionBar$1_fork_by_transmit_onChange(z);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public void com_gyf_barlibrary_ImmersionBar$1_fork_by_transmit_onChange(boolean z) {
                        ImmersionBar immersionBar = ImmersionBar.this;
                        immersionBar.mBarConfig = new BarConfig(immersionBar.mActivity);
                        int paddingBottom = ImmersionBar.this.mContentView.getPaddingBottom();
                        int paddingRight = ImmersionBar.this.mContentView.getPaddingRight();
                        Activity activity = ImmersionBar.this.mActivity;
                        if (activity != null && activity.getContentResolver() != null) {
                            if (Settings.System.getInt(ImmersionBar.this.mActivity.getContentResolver(), "navigationbar_is_min", 0) == 1) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                                if (!ImmersionBar.checkFitsSystemWindows(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ImmersionBar.this.mDecorView, R.id.content))) {
                                    ImmersionBar immersionBar2 = ImmersionBar.this;
                                    if (immersionBar2.mNavigationBarHeight == 0) {
                                        immersionBar2.mNavigationBarHeight = immersionBar2.mBarConfig.getNavigationBarHeight();
                                    }
                                    ImmersionBar immersionBar3 = ImmersionBar.this;
                                    if (immersionBar3.mNavigationBarWidth == 0) {
                                        immersionBar3.mNavigationBarWidth = immersionBar3.mBarConfig.getNavigationBarWidth();
                                    }
                                    if (!ImmersionBar.this.mBarParams.hideNavigationBar) {
                                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                                        if (ImmersionBar.this.mBarConfig.isNavigationAtBottom()) {
                                            layoutParams.gravity = 80;
                                            ImmersionBar immersionBar4 = ImmersionBar.this;
                                            paddingBottom = immersionBar4.mNavigationBarHeight;
                                            layoutParams.height = paddingBottom;
                                            if (immersionBar4.mBarParams.fullScreen) {
                                                paddingBottom = 0;
                                            }
                                            paddingRight = 0;
                                        } else {
                                            layoutParams.gravity = 8388613;
                                            ImmersionBar immersionBar5 = ImmersionBar.this;
                                            paddingRight = immersionBar5.mNavigationBarWidth;
                                            layoutParams.width = paddingRight;
                                            if (immersionBar5.mBarParams.fullScreen) {
                                                paddingRight = 0;
                                            }
                                            paddingBottom = 0;
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                                    }
                                }
                            }
                            paddingBottom = 0;
                            paddingRight = 0;
                        }
                        ImmersionBar immersionBar6 = ImmersionBar.this;
                        immersionBar6.setPadding(0, immersionBar6.mContentView.getPaddingTop(), paddingRight, paddingBottom);
                    }
                };
                Activity activity = this.mActivity;
                if (activity != null && activity.getContentResolver() != null && this.mNavigationObserver != null) {
                    android_content_ContentResolver_fork_by_transmit_registerContentObserver(this.mActivity.getContentResolver(), Settings.System.getUriFor("navigationbar_is_min"), true, this.mNavigationObserver);
                    return;
                }
                return;
            }
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
    }

    private void initBarBelowLOLLIPOP() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(this.mWindow, 67108864);
        setupStatusBarView();
        if (this.mBarConfig.hasNavigationBar() || OSUtils.isEMUI3_x()) {
            BarParams barParams = this.mBarParams;
            if (barParams.navigationBarEnable && barParams.navigationBarWithKitkatEnable) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(this.mWindow, 134217728);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(this.mWindow, 134217728);
            }
            if (this.mNavigationBarHeight == 0) {
                this.mNavigationBarHeight = this.mBarConfig.getNavigationBarHeight();
            }
            if (this.mNavigationBarWidth == 0) {
                this.mNavigationBarWidth = this.mBarConfig.getNavigationBarWidth();
            }
            setupNavBarView();
        }
    }

    private void setBar() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        checkNavigationBarInitialized();
        int navigationIconDark = 256;
        if (!OSUtils.isEMUI3_x()) {
            fitsNotchScreen();
            int statusBarDarkFont = setStatusBarDarkFont(initBarAboveLOLLIPOP(256));
            checkNavigationBarFlag();
            navigationIconDark = setNavigationIconDark(statusBarDarkFont);
        } else {
            initBarBelowLOLLIPOP();
        }
        int iHideBar = hideBar(navigationIconDark);
        fitsWindows();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(this.mDecorView, iHideBar);
        if (OSUtils.isMIUI6Later()) {
            setMIUIBarDark(this.mWindow, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.mBarParams.statusBarDarkFont);
            BarParams barParams = this.mBarParams;
            if (barParams.navigationBarEnable) {
                setMIUIBarDark(this.mWindow, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", barParams.navigationBarDarkIcon);
            }
        }
        if (OSUtils.isFlymeOS4Later()) {
            BarParams barParams2 = this.mBarParams;
            int i = barParams2.flymeOSStatusBarFontColor;
            if (i != 0) {
                FlymeOSStatusBarFontUtils.setStatusBarDarkIcon(this.mActivity, i);
            } else {
                FlymeOSStatusBarFontUtils.setStatusBarDarkIcon(this.mActivity, barParams2.statusBarDarkFont);
            }
        }
    }

    private void setupNavBarView() {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup viewGroup = this.mDecorView;
        int i = IMMERSION_NAVIGATION_BAR_VIEW;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = new View(this.mActivity);
            android_view_View_fork_by_sceneContext_setId(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i);
            this.mDecorView.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (this.mBarConfig.isNavigationAtBottom()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.mBarConfig.getNavigationBarHeight());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.mBarConfig.getNavigationBarWidth(), -1);
            layoutParams.gravity = 8388613;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        BarParams barParams = this.mBarParams;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(ColorUtils.blendARGB(barParams.navigationBarColor, barParams.navigationBarColorTransform, barParams.navigationBarAlpha));
        BarParams barParams2 = this.mBarParams;
        if (barParams2.navigationBarEnable && barParams2.navigationBarWithKitkatEnable && !barParams2.hideNavigationBar) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    private void setupStatusBarView() {
        ViewGroup viewGroup = this.mDecorView;
        int i = IMMERSION_STATUS_BAR_VIEW;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = new View(this.mActivity);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.mBarConfig.getStatusBarHeight());
            layoutParams.gravity = 48;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            android_view_View_fork_by_sceneContext_setId(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i);
            this.mDecorView.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        BarParams barParams = this.mBarParams;
        if (barParams.statusBarColorEnabled) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(ColorUtils.blendARGB(barParams.statusBarColor, barParams.statusBarColorTransform, barParams.statusBarAlpha));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(ColorUtils.blendARGB(barParams.statusBarColor, 0, barParams.statusBarAlpha));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void fitsWindowsBelowLOLLIPOP() {
        /*
            r5 = this;
            android.view.ViewGroup r1 = r5.mDecorView
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            boolean r0 = checkFitsSystemWindows(r0)
            r4 = 0
            if (r0 == 0) goto L20
            com.gyf.barlibrary.BarParams r0 = r5.mBarParams
            boolean r0 = r0.isSupportActionBar
            if (r0 == 0) goto L1f
            com.gyf.barlibrary.BarConfig r0 = r5.mBarConfig
            int r0 = r0.getActionBarHeight()
            r5.setPadding(r4, r0, r4, r4)
        L1f:
            return
        L20:
            com.gyf.barlibrary.BarParams r0 = r5.mBarParams
            boolean r0 = r0.fits
            if (r0 == 0) goto L9b
            int r1 = r5.mFitsStatusBarType
            r0 = 4
            if (r1 != r0) goto L9b
            com.gyf.barlibrary.BarConfig r0 = r5.mBarConfig
            int r3 = r0.getStatusBarHeight()
        L31:
            com.gyf.barlibrary.BarParams r0 = r5.mBarParams
            boolean r0 = r0.isSupportActionBar
            if (r0 == 0) goto L44
            com.gyf.barlibrary.BarConfig r0 = r5.mBarConfig
            int r3 = r0.getStatusBarHeight()
            com.gyf.barlibrary.BarConfig r0 = r5.mBarConfig
            int r0 = r0.getActionBarHeight()
            int r3 = r3 + r0
        L44:
            com.gyf.barlibrary.BarConfig r0 = r5.mBarConfig
            boolean r0 = r0.hasNavigationBar()
            if (r0 == 0) goto L98
            com.gyf.barlibrary.BarParams r1 = r5.mBarParams
            boolean r0 = r1.navigationBarEnable
            if (r0 == 0) goto L98
            boolean r0 = r1.navigationBarWithKitkatEnable
            if (r0 == 0) goto L98
            boolean r0 = r1.fullScreen
            if (r0 != 0) goto L95
            com.gyf.barlibrary.BarConfig r0 = r5.mBarConfig
            boolean r0 = r0.isNavigationAtBottom()
            if (r0 == 0) goto L8d
            com.gyf.barlibrary.BarConfig r0 = r5.mBarConfig
            int r2 = r0.getNavigationBarHeight()
            r1 = 0
        L69:
            com.gyf.barlibrary.BarParams r0 = r5.mBarParams
            boolean r0 = r0.hideNavigationBar
            if (r0 == 0) goto L7e
            com.gyf.barlibrary.BarConfig r0 = r5.mBarConfig
            boolean r0 = r0.isNavigationAtBottom()
            if (r0 == 0) goto L7c
            r2 = 0
        L78:
            r5.setPadding(r4, r3, r1, r2)
            return
        L7c:
            r1 = 0
            goto L78
        L7e:
            com.gyf.barlibrary.BarConfig r0 = r5.mBarConfig
            boolean r0 = r0.isNavigationAtBottom()
            if (r0 != 0) goto L78
            com.gyf.barlibrary.BarConfig r0 = r5.mBarConfig
            int r1 = r0.getNavigationBarWidth()
            goto L78
        L8d:
            com.gyf.barlibrary.BarConfig r0 = r5.mBarConfig
            int r1 = r0.getNavigationBarWidth()
            r2 = 0
            goto L69
        L95:
            r1 = 0
            r2 = 0
            goto L69
        L98:
            r1 = 0
            r2 = 0
            goto L78
        L9b:
            r3 = 0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gyf.barlibrary.ImmersionBar.fitsWindowsBelowLOLLIPOP():void");
    }

    private void transformView() {
        if (this.mBarParams.viewMap.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.mBarParams.viewMap.entrySet()) {
                View key = entry.getKey();
                Map<Integer, Integer> value = entry.getValue();
                Integer numValueOf = Integer.valueOf(this.mBarParams.statusBarColor);
                Integer numValueOf2 = Integer.valueOf(this.mBarParams.statusBarColorTransform);
                for (Map.Entry<Integer, Integer> entry2 : value.entrySet()) {
                    numValueOf = entry2.getKey();
                    numValueOf2 = entry2.getValue();
                }
                if (key != null) {
                    if (Math.abs(this.mBarParams.viewAlpha - 0.0f) == 0.0f) {
                        key.setBackgroundColor(ColorUtils.blendARGB(numValueOf.intValue(), numValueOf2.intValue(), this.mBarParams.statusBarAlpha));
                    } else {
                        key.setBackgroundColor(ColorUtils.blendARGB(numValueOf.intValue(), numValueOf2.intValue(), this.mBarParams.viewAlpha));
                    }
                }
            }
        }
    }

    public ImmersionBar(DialogFragment dialogFragment) {
        this(dialogFragment, dialogFragment.getDialog());
    }

    public static boolean hasNotchScreen(View view) {
        return NotchUtils.hasNotchScreen(view);
    }

    public static void hideStatusBar(Window window) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
    }

    public ImmersionBar autoDarkModeEnable(boolean z) {
        autoDarkModeEnable(z, 0.2f);
        return this;
    }

    public ImmersionBar autoNavigationBarDarkModeEnable(boolean z) {
        autoNavigationBarDarkModeEnable(z, 0.2f);
        return this;
    }

    public ImmersionBar autoStatusBarDarkModeEnable(boolean z) {
        autoStatusBarDarkModeEnable(z, 0.2f);
        return this;
    }

    public ImmersionBar barAlpha(float f) {
        BarParams barParams = this.mBarParams;
        barParams.statusBarAlpha = f;
        barParams.navigationBarAlpha = f;
        return this;
    }

    public ImmersionBar barColorTransformInt(int i) {
        BarParams barParams = this.mBarParams;
        barParams.statusBarColorTransform = i;
        barParams.navigationBarColorTransform = i;
        return this;
    }

    public ImmersionBar fixMarginAtBottom(boolean z) {
        this.mBarParams.fixMarginAtBottom = z;
        return this;
    }

    public ImmersionBar flymeOSStatusBarFontColorInt(int i) {
        this.mBarParams.flymeOSStatusBarFontColor = i;
        return this;
    }

    public ImmersionBar fullScreen(boolean z) {
        this.mBarParams.fullScreen = z;
        return this;
    }

    public ImmersionBar keyboardMode(int i) {
        this.mBarParams.keyboardMode = i;
        return this;
    }

    public ImmersionBar navigationBarAlpha(float f) {
        this.mBarParams.navigationBarAlpha = f;
        return this;
    }

    public ImmersionBar navigationBarColorInt(int i) {
        BarParams barParams = this.mBarParams;
        barParams.navigationBarColor = i;
        barParams.useDefaultNavigationBarColor = false;
        return this;
    }

    public ImmersionBar navigationBarColorTransformInt(int i) {
        this.mBarParams.navigationBarColorTransform = i;
        return this;
    }

    public ImmersionBar navigationBarDarkIcon(boolean z) {
        navigationBarDarkIcon(z, 0.2f);
        return this;
    }

    public ImmersionBar navigationBarEnable(boolean z) {
        this.mBarParams.navigationBarEnable = z;
        return this;
    }

    public ImmersionBar navigationBarWithEMUI3Enable(boolean z) {
        this.mBarParams.navigationBarWithEMUI3Enable = z;
        return this;
    }

    public ImmersionBar navigationBarWithKitkatEnable(boolean z) {
        this.mBarParams.navigationBarWithKitkatEnable = z;
        return this;
    }

    public ImmersionBar statusBarAlpha(float f) {
        this.mBarParams.statusBarAlpha = f;
        return this;
    }

    public ImmersionBar statusBarColorInt(int i) {
        this.mBarParams.statusBarColor = i;
        return this;
    }

    public ImmersionBar statusBarColorTransformEnable(boolean z) {
        this.mBarParams.statusBarColorEnabled = z;
        return this;
    }

    public ImmersionBar statusBarColorTransformInt(int i) {
        this.mBarParams.statusBarColorTransform = i;
        return this;
    }

    public ImmersionBar statusBarDarkFont(boolean z) {
        statusBarDarkFont(z, 0.2f);
        return this;
    }

    public ImmersionBar supportActionBar(boolean z) {
        this.mBarParams.isSupportActionBar = z;
        return this;
    }

    public ImmersionBar titleBar(int i) {
        titleBar(i, true);
        return this;
    }

    public ImmersionBar viewAlpha(float f) {
        this.mBarParams.viewAlpha = f;
        return this;
    }

    public ImmersionBar(Fragment fragment) {
        this(fragment.getActivity(), fragment);
    }

    public static int getActionBarHeight(Activity activity) {
        return new BarConfig(activity).getActionBarHeight();
    }

    public static int getNavigationBarHeight(Activity activity) {
        return new BarConfig(activity).getNavigationBarHeight();
    }

    public static int getNavigationBarWidth(Activity activity) {
        return new BarConfig(activity).getNavigationBarWidth();
    }

    public static int getStatusBarHeight(Activity activity) {
        return new BarConfig(activity).getStatusBarHeight();
    }

    public static boolean hasNavigationBar(Activity activity) {
        return new BarConfig(activity).hasNavigationBar();
    }

    public static boolean hasNotchScreen(Activity activity) {
        return new BarConfig(activity).hasNotchScreen();
    }

    public static boolean isEmpty(String str) {
        if (str != null && str.trim().length() != 0) {
            return false;
        }
        return true;
    }

    public static boolean isNavigationAtBottom(Activity activity) {
        return new BarConfig(activity).isNavigationAtBottom();
    }

    private int setNavigationIconDark(int i) {
        if (Build.VERSION.SDK_INT >= 26 && this.mBarParams.navigationBarDarkIcon) {
            return i | 16;
        }
        return i;
    }

    private int setStatusBarDarkFont(int i) {
        if (this.mBarParams.statusBarDarkFont) {
            return i | 8192;
        }
        return i;
    }

    public ImmersionBar barColor(String str) {
        barColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        return this;
    }

    public ImmersionBar barColorInt(int i) {
        BarParams barParams = this.mBarParams;
        barParams.statusBarColor = i;
        barParams.navigationBarColor = i;
        barParams.useDefaultNavigationBarColor = false;
        return this;
    }

    public ImmersionBar barColorTransform(String str) {
        barColorTransformInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        return this;
    }

    public ImmersionBar flymeOSStatusBarFontColor(int i) {
        this.mBarParams.flymeOSStatusBarFontColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i);
        return this;
    }

    public ImmersionBar keyboardEnable(boolean z) {
        keyboardEnable(z, this.mBarParams.keyboardMode);
        return this;
    }

    public ImmersionBar navigationBarColor(String str) {
        navigationBarColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        return this;
    }

    public ImmersionBar navigationBarColorTransform(String str) {
        navigationBarColorTransformInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        return this;
    }

    public ImmersionBar setOnKeyboardListener(OnKeyboardListener onKeyboardListener) {
        BarParams barParams = this.mBarParams;
        if (barParams.onKeyboardListener == null) {
            barParams.onKeyboardListener = onKeyboardListener;
        }
        return this;
    }

    public ImmersionBar statusBarColor(String str) {
        statusBarColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        return this;
    }

    public ImmersionBar statusBarColorTransform(String str) {
        statusBarColorTransformInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        return this;
    }

    public static ImmersionBar with(Activity activity) {
        ImmersionBar immersionBar = mImmersionBarMap.get(activity.toString());
        if (immersionBar == null) {
            ImmersionBar immersionBar2 = new ImmersionBar(activity);
            mImmersionBarMap.put(activity.toString(), immersionBar2);
            return immersionBar2;
        }
        return immersionBar;
    }

    public ImmersionBar addTag(String str) {
        if (!isEmpty(str)) {
            this.mTagMap.put(str, this.mBarParams.m690clone());
            return this;
        }
        throw new IllegalArgumentException("tag cannot be null");
    }

    public ImmersionBar barColorTransform(int i) {
        barColorTransformInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i));
        return this;
    }

    public ImmersionBar flymeOSStatusBarFontColor(String str) {
        this.mBarParams.flymeOSStatusBarFontColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        return this;
    }

    public ImmersionBar getTag(String str) {
        if (!isEmpty(str)) {
            BarParams barParams = this.mTagMap.get(str);
            if (barParams != null) {
                this.mBarParams = barParams.m690clone();
            }
            return this;
        }
        throw new IllegalArgumentException("tag cannot be null");
    }

    public ImmersionBar hideBar(BarHide barHide) {
        this.mBarParams.barHide = barHide;
        if (OSUtils.isEMUI3_x()) {
            BarParams barParams = this.mBarParams;
            barParams.useDefaultNavigationBarColor = false;
            BarHide barHide2 = barParams.barHide;
            if (barHide2 != BarHide.FLAG_HIDE_NAVIGATION_BAR && barHide2 != BarHide.FLAG_HIDE_BAR) {
                barParams.hideNavigationBar = false;
            } else {
                barParams.hideNavigationBar = true;
                return this;
            }
        }
        return this;
    }

    public ImmersionBar navigationBarColorTransform(int i) {
        navigationBarColorTransformInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i));
        return this;
    }

    public ImmersionBar statusBarColorTransform(int i) {
        statusBarColorTransformInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i));
        return this;
    }

    public ImmersionBar statusBarView(View view) {
        if (view == null) {
            return this;
        }
        this.mBarParams.statusBarView = view;
        if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 3;
        }
        return this;
    }

    public ImmersionBar titleBarMarginTop(View view) {
        if (view == null) {
            return this;
        }
        if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 2;
        }
        this.mBarParams.titleBarView = view;
        return this;
    }

    public static boolean checkFitsSystemWindows(View view) {
        if (view.getFitsSystemWindows()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DrawerLayout) && checkFitsSystemWindows(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int destroyAll(String str) {
        int i = 0;
        try {
            Iterator<Map.Entry<String, ImmersionBar>> it = mImmersionBarMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, ImmersionBar> next = it.next();
                if (next.getKey().startsWith(str)) {
                    i++;
                    next.getValue().cancelListener();
                    it.remove();
                }
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return i;
    }

    private int hideBar(int i) {
        int i2 = AnonymousClass3.$SwitchMap$com$gyf$barlibrary$BarHide[this.mBarParams.barHide.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    i |= MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE;
                }
            } else {
                i |= 1028;
            }
        } else {
            i |= 518;
        }
        return i | 4096;
    }

    public static void setFitsSystemWindows(Activity activity) {
        if (activity == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && !(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DrawerLayout)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setFitsSystemWindows(true);
                ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setClipToPadding(true);
            }
        }
    }

    public ImmersionBar fitsSystemWindows(boolean z) {
        this.mBarParams.fits = z;
        if (z) {
            if (this.mFitsStatusBarType == 0) {
                this.mFitsStatusBarType = 4;
            }
            return this;
        }
        this.mFitsStatusBarType = 0;
        return this;
    }

    public ImmersionBar removeSupportView(View view) {
        if (view != null) {
            Map<Integer, Integer> map = this.mBarParams.viewMap.get(view);
            if (map != null && map.size() != 0) {
                this.mBarParams.viewMap.remove(view);
            }
            return this;
        }
        throw new IllegalArgumentException("view cannot be null");
    }

    public ImmersionBar statusBarView(int i) {
        statusBarView(this.mActivity.findViewById(i));
        return this;
    }

    public ImmersionBar titleBarMarginTop(int i) {
        Fragment fragment = this.mFragment;
        if (fragment != null && fragment.getView() != null) {
            titleBarMarginTop(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mFragment.getView(), i));
            return this;
        }
        titleBarMarginTop(this.mActivity.findViewById(i));
        return this;
    }

    public ImmersionBar(Activity activity) {
        this.mTagMap = new HashMap();
        this.mIsFitsLayoutOverlap = false;
        this.mFitsStatusBarType = 0;
        this.mHasNavigationBarColor = false;
        this.mIsFitsNotch = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mActivity = activity;
        this.mWindow = activity.getWindow();
        this.mImmersionBarName = this.mActivity.toString();
        this.mBarParams = new BarParams();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mWindow);
        this.mDecorView = viewGroup;
        this.mContentView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.content);
    }

    private int initBarAboveLOLLIPOP(int i) {
        if (!this.mHasNavigationBarColor) {
            this.mBarParams.defaultNavigationBarColor = this.mWindow.getNavigationBarColor();
            this.mHasNavigationBarColor = true;
        }
        int i2 = i | 1024;
        BarParams barParams = this.mBarParams;
        if (barParams.fullScreen && barParams.navigationBarEnable) {
            i2 |= 512;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(this.mWindow, 67108864);
        if (this.mBarConfig.hasNavigationBar()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(this.mWindow, 134217728);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(this.mWindow, Integer.MIN_VALUE);
        BarParams barParams2 = this.mBarParams;
        if (barParams2.statusBarColorEnabled) {
            this.mWindow.setStatusBarColor(ColorUtils.blendARGB(barParams2.statusBarColor, barParams2.statusBarColorTransform, barParams2.statusBarAlpha));
        } else {
            this.mWindow.setStatusBarColor(ColorUtils.blendARGB(barParams2.statusBarColor, 0, barParams2.statusBarAlpha));
        }
        BarParams barParams3 = this.mBarParams;
        if (barParams3.navigationBarEnable) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(this.mWindow, ColorUtils.blendARGB(barParams3.navigationBarColor, barParams3.navigationBarColorTransform, barParams3.navigationBarAlpha));
            return i2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(this.mWindow, barParams3.defaultNavigationBarColor);
        return i2;
    }

    public ImmersionBar addViewSupportTransformColor(View view) {
        addViewSupportTransformColorInt(view, this.mBarParams.statusBarColorTransform);
        return this;
    }

    public ImmersionBar titleBar(View view) {
        if (view == null) {
            return this;
        }
        titleBar(view, true);
        return this;
    }

    public ImmersionBar barColor(int i) {
        barColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i));
        return this;
    }

    public ImmersionBar navigationBarColor(int i) {
        navigationBarColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i));
        return this;
    }

    public ImmersionBar statusBarColor(int i) {
        statusBarColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i));
        return this;
    }

    public static ImmersionBar with(Fragment fragment) {
        if (fragment.getActivity() != null) {
            Map<String, ImmersionBar> map = mImmersionBarMap;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fragment.getActivity().toString());
            sb.append(fragment.toString());
            ImmersionBar immersionBar = map.get(StringBuilderCache.release(sb));
            if (immersionBar == null) {
                ImmersionBar immersionBar2 = new ImmersionBar(fragment);
                Map<String, ImmersionBar> map2 = mImmersionBarMap;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(fragment.getActivity().toString());
                sb2.append(fragment.toString());
                map2.put(StringBuilderCache.release(sb2), immersionBar2);
                return immersionBar2;
            }
            return immersionBar;
        }
        throw new IllegalArgumentException("Activity cannot be null!!!");
    }

    public static ImmersionBar with(DialogFragment dialogFragment) {
        if (dialogFragment.getActivity() != null) {
            Map<String, ImmersionBar> map = mImmersionBarMap;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dialogFragment.getActivity().toString());
            sb.append(dialogFragment.toString());
            ImmersionBar immersionBar = map.get(StringBuilderCache.release(sb));
            if (immersionBar == null) {
                ImmersionBar immersionBar2 = new ImmersionBar(dialogFragment);
                Map<String, ImmersionBar> map2 = mImmersionBarMap;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(dialogFragment.getActivity().toString());
                sb2.append(dialogFragment.toString());
                map2.put(StringBuilderCache.release(sb2), immersionBar2);
                return immersionBar2;
            }
            return immersionBar;
        }
        throw new IllegalArgumentException("Activity cannot be null!!!");
    }

    public ImmersionBar fitsSystemWindowsInt(boolean z, int i) {
        fitsSystemWindowsInt(z, i, ViewCompat.MEASURED_STATE_MASK, 0.0f);
        return this;
    }

    public ImmersionBar keyboardEnable(boolean z, int i) {
        BarParams barParams = this.mBarParams;
        barParams.keyboardEnable = z;
        barParams.keyboardMode = i;
        return this;
    }

    public ImmersionBar autoDarkModeEnable(boolean z, float f) {
        BarParams barParams = this.mBarParams;
        barParams.autoStatusBarDarkModeEnable = z;
        barParams.autoStatusBarDarkModeAlpha = f;
        barParams.autoNavigationBarDarkModeEnable = z;
        barParams.autoNavigationBarDarkModeAlpha = f;
        return this;
    }

    public ImmersionBar autoNavigationBarDarkModeEnable(boolean z, float f) {
        BarParams barParams = this.mBarParams;
        barParams.autoNavigationBarDarkModeEnable = z;
        barParams.autoNavigationBarDarkModeAlpha = f;
        return this;
    }

    public ImmersionBar autoStatusBarDarkModeEnable(boolean z, float f) {
        BarParams barParams = this.mBarParams;
        barParams.autoStatusBarDarkModeEnable = z;
        barParams.autoStatusBarDarkModeAlpha = f;
        return this;
    }

    public ImmersionBar fitsSystemWindows(boolean z, int i) {
        fitsSystemWindowsInt(z, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i));
        return this;
    }

    public ImmersionBar navigationBarColorInt(int i, float f) {
        BarParams barParams = this.mBarParams;
        barParams.navigationBarColor = i;
        barParams.useDefaultNavigationBarColor = false;
        barParams.navigationBarAlpha = f;
        return this;
    }

    public ImmersionBar statusBarView(int i, View view) {
        statusBarView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i));
        return this;
    }

    public ImmersionBar titleBarMarginTop(int i, View view) {
        titleBarMarginTop(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i));
        return this;
    }

    public ImmersionBar(Activity activity, Dialog dialog) {
        this(activity, dialog, "");
    }

    public static void setStatusBarView(Activity activity, View view) {
        if (activity == null || view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = getStatusBarHeight(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static void setTitleBarMarginTop(Activity activity, View view) {
        if (activity == null || view == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + getStatusBarHeight(activity), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
    }

    public ImmersionBar barColor(String str, float f) {
        barColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), f);
        return this;
    }

    public ImmersionBar barColorInt(int i, float f) {
        BarParams barParams = this.mBarParams;
        barParams.statusBarColor = i;
        barParams.navigationBarColor = i;
        barParams.useDefaultNavigationBarColor = false;
        barParams.statusBarAlpha = f;
        barParams.navigationBarAlpha = f;
        return this;
    }

    public ImmersionBar navigationBarColor(String str, float f) {
        navigationBarColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), f);
        return this;
    }

    public ImmersionBar navigationBarDarkIcon(boolean z, float f) {
        this.mBarParams.navigationBarDarkIcon = z;
        if (z && !isSupportNavigationIconDark()) {
            this.mBarParams.navigationBarAlpha = f;
            return this;
        }
        this.mBarParams.navigationBarAlpha = 0.0f;
        return this;
    }

    public ImmersionBar statusBarColor(String str, float f) {
        statusBarColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), f);
        return this;
    }

    public ImmersionBar statusBarColorInt(int i, float f) {
        BarParams barParams = this.mBarParams;
        barParams.statusBarColor = i;
        barParams.statusBarAlpha = f;
        return this;
    }

    public ImmersionBar statusBarDarkFont(boolean z, float f) {
        this.mBarParams.statusBarDarkFont = z;
        if (z && !isSupportStatusBarDarkFont()) {
            this.mBarParams.statusBarAlpha = f;
            return this;
        }
        BarParams barParams = this.mBarParams;
        barParams.flymeOSStatusBarFontColor = 0;
        barParams.statusBarAlpha = 0.0f;
        return this;
    }

    public ImmersionBar titleBar(View view, boolean z) {
        if (view == null) {
            return this;
        }
        if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 1;
        }
        BarParams barParams = this.mBarParams;
        barParams.titleBarView = view;
        barParams.statusBarColorEnabled = z;
        return this;
    }

    public static void setTitleBar(final Activity activity, final View view) {
        if (activity == null || view == null) {
            return;
        }
        final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i = layoutParams.height;
        if (i != -2 && i != -1) {
            layoutParams.height = i + getStatusBarHeight(activity);
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + getStatusBarHeight(activity), view.getPaddingRight(), view.getPaddingBottom());
        } else {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.gyf.barlibrary.ImmersionBar.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    layoutParams.height = view.getHeight() + ImmersionBar.getStatusBarHeight(activity);
                    View view2 = view;
                    view2.setPadding(view2.getPaddingLeft(), view.getPaddingTop() + ImmersionBar.getStatusBarHeight(activity), view.getPaddingRight(), view.getPaddingBottom());
                }
            });
        }
    }

    public ImmersionBar addViewSupportTransformColor(View view, String str) {
        addViewSupportTransformColorInt(view, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        return this;
    }

    public ImmersionBar titleBar(int i, boolean z) {
        Fragment fragment = this.mFragment;
        if (fragment != null && fragment.getView() != null) {
            titleBar(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mFragment.getView(), i), z);
            return this;
        }
        titleBar(this.mActivity.findViewById(i), z);
        return this;
    }

    public static ImmersionBar with(Activity activity, Fragment fragment) {
        Map<String, ImmersionBar> map = mImmersionBarMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity.toString());
        sb.append(fragment.toString());
        ImmersionBar immersionBar = map.get(StringBuilderCache.release(sb));
        if (immersionBar == null) {
            ImmersionBar immersionBar2 = new ImmersionBar(activity, fragment);
            Map<String, ImmersionBar> map2 = mImmersionBarMap;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(activity.toString());
            sb2.append(fragment.toString());
            map2.put(StringBuilderCache.release(sb2), immersionBar2);
            return immersionBar2;
        }
        return immersionBar;
    }

    public ImmersionBar addViewSupportTransformColorInt(View view, int i) {
        if (view != null) {
            HashMap map = new HashMap();
            map.put(Integer.valueOf(this.mBarParams.statusBarColor), Integer.valueOf(i));
            this.mBarParams.viewMap.put(view, map);
            return this;
        }
        throw new IllegalArgumentException("view cannot be null");
    }

    public ImmersionBar titleBar(int i, View view) {
        titleBar(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i), true);
        return this;
    }

    public ImmersionBar(DialogFragment dialogFragment, Dialog dialog) {
        this.mTagMap = new HashMap();
        this.mIsFitsLayoutOverlap = false;
        this.mFitsStatusBarType = 0;
        this.mHasNavigationBarColor = false;
        this.mIsFitsNotch = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        FragmentActivity activity = dialogFragment.getActivity();
        this.mActivity = activity;
        this.mFragment = dialogFragment;
        this.mDialog = dialog;
        if (activity != null) {
            if (dialog != null) {
                if (mImmersionBarMap.get(activity.toString()) != null) {
                    this.mWindow = this.mDialog.getWindow();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.mActivity.toString());
                    sb.append(dialogFragment.toString());
                    this.mImmersionBarName = StringBuilderCache.release(sb);
                    initParams();
                    return;
                }
                throw new IllegalArgumentException("you should initialize ImmersionBar in Activity first if used in Fragment");
            }
            throw new IllegalArgumentException("dialog in DialogFragment cannot be null");
        }
        throw new IllegalArgumentException("Activity cannot be null!!!");
    }

    public static ImmersionBar with(Activity activity, Dialog dialog) {
        Map<String, ImmersionBar> map = mImmersionBarMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity.toString());
        sb.append(dialog.toString());
        ImmersionBar immersionBar = map.get(StringBuilderCache.release(sb));
        if (immersionBar == null) {
            ImmersionBar immersionBar2 = new ImmersionBar(activity, dialog);
            Map<String, ImmersionBar> map2 = mImmersionBarMap;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(activity.toString());
            sb2.append(dialog.toString());
            map2.put(StringBuilderCache.release(sb2), immersionBar2);
            return immersionBar2;
        }
        return immersionBar;
    }

    public ImmersionBar addViewSupportTransformColor(View view, int i) {
        addViewSupportTransformColorInt(view, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i));
        return this;
    }

    public ImmersionBar barColor(int i, float f) {
        barColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i), i);
        return this;
    }

    public ImmersionBar navigationBarColor(int i, float f) {
        navigationBarColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i), f);
        return this;
    }

    public ImmersionBar statusBarColor(int i, float f) {
        statusBarColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i), f);
        return this;
    }

    public ImmersionBar(Activity activity, Fragment fragment) {
        this.mTagMap = new HashMap();
        this.mIsFitsLayoutOverlap = false;
        this.mFitsStatusBarType = 0;
        this.mHasNavigationBarColor = false;
        this.mIsFitsNotch = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mActivity = activity;
        this.mFragment = fragment;
        if (activity != null) {
            if (mImmersionBarMap.get(activity.toString()) != null) {
                this.mIsFragment = true;
                this.mWindow = this.mActivity.getWindow();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(activity.toString());
                sb.append(fragment.toString());
                this.mImmersionBarName = StringBuilderCache.release(sb);
                initParams();
                return;
            }
            throw new IllegalArgumentException("you should initialize ImmersionBar in Activity first if used in Fragment");
        }
        throw new IllegalArgumentException("Activity cannot be null!!!");
    }

    public static ImmersionBar with(DialogFragment dialogFragment, Dialog dialog) {
        if (dialogFragment.getActivity() != null) {
            Map<String, ImmersionBar> map = mImmersionBarMap;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dialogFragment.getActivity().toString());
            sb.append(dialogFragment.toString());
            ImmersionBar immersionBar = map.get(StringBuilderCache.release(sb));
            if (immersionBar == null) {
                ImmersionBar immersionBar2 = new ImmersionBar(dialogFragment, dialog);
                Map<String, ImmersionBar> map2 = mImmersionBarMap;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(dialogFragment.getActivity().toString());
                sb2.append(dialogFragment.toString());
                map2.put(StringBuilderCache.release(sb2), immersionBar2);
                return immersionBar2;
            }
            return immersionBar;
        }
        throw new IllegalArgumentException("Activity cannot be null!!!");
    }

    public ImmersionBar addViewSupportTransformColor(View view, String str, String str2) {
        addViewSupportTransformColorInt(view, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
        return this;
    }

    public ImmersionBar statusBarColorInt(int i, int i2, float f) {
        BarParams barParams = this.mBarParams;
        barParams.statusBarColor = i;
        barParams.statusBarColorTransform = i2;
        barParams.statusBarAlpha = f;
        return this;
    }

    public ImmersionBar titleBar(int i, View view, boolean z) {
        titleBar(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i), z);
        return this;
    }

    public ImmersionBar addViewSupportTransformColor(View view, int i, int i2) {
        addViewSupportTransformColorInt(view, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i2));
        return this;
    }

    public ImmersionBar navigationBarColorInt(int i, int i2, float f) {
        BarParams barParams = this.mBarParams;
        barParams.navigationBarColor = i;
        barParams.useDefaultNavigationBarColor = false;
        barParams.navigationBarColorTransform = i2;
        barParams.navigationBarAlpha = f;
        return this;
    }

    public ImmersionBar addViewSupportTransformColorInt(View view, int i, int i2) {
        if (view != null) {
            HashMap map = new HashMap();
            map.put(Integer.valueOf(i), Integer.valueOf(i2));
            this.mBarParams.viewMap.put(view, map);
            return this;
        }
        throw new IllegalArgumentException("view cannot be null");
    }

    public ImmersionBar barColor(int i, int i2, float f) {
        barColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i2), f);
        return this;
    }

    public ImmersionBar barColorInt(int i, int i2, float f) {
        BarParams barParams = this.mBarParams;
        barParams.statusBarColor = i;
        barParams.navigationBarColor = i;
        barParams.useDefaultNavigationBarColor = false;
        barParams.statusBarColorTransform = i2;
        barParams.navigationBarColorTransform = i2;
        barParams.statusBarAlpha = f;
        barParams.navigationBarAlpha = f;
        return this;
    }

    public ImmersionBar navigationBarColor(int i, int i2, float f) {
        navigationBarColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i2), f);
        return this;
    }

    public ImmersionBar statusBarColor(int i, int i2, float f) {
        statusBarColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i2), f);
        return this;
    }

    private void setMIUIBarDark(Window window, String str, boolean z) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        if (window != null) {
            Class<?> cls = window.getClass();
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.MiuiWindowManager$LayoutParams");
                int i = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField(str).getInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                Class<?> cls2 = Integer.TYPE;
                Method method = cls.getMethod("setExtraFlags", cls2, cls2);
                if (z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, window, new Object[]{Integer.valueOf(i), Integer.valueOf(i)});
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, window, new Object[]{0, Integer.valueOf(i)});
                }
            } catch (Exception unused) {
            }
        }
    }

    public ImmersionBar barColor(String str, String str2, float f) {
        barColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2), f);
        return this;
    }

    public ImmersionBar navigationBarColor(String str, String str2, float f) {
        navigationBarColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2), f);
        return this;
    }

    public ImmersionBar statusBarColor(String str, String str2, float f) {
        statusBarColorInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2), f);
        return this;
    }

    public ImmersionBar(Activity activity, Dialog dialog, String str) {
        this.mTagMap = new HashMap();
        this.mIsFitsLayoutOverlap = false;
        this.mFitsStatusBarType = 0;
        this.mHasNavigationBarColor = false;
        this.mIsFitsNotch = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mActivity = activity;
        this.mDialog = dialog;
        if (activity != null) {
            if (dialog != null) {
                if (mImmersionBarMap.get(activity.toString()) != null) {
                    this.mWindow = this.mDialog.getWindow();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(activity.toString());
                    sb.append(dialog.toString());
                    sb.append(str);
                    this.mImmersionBarName = StringBuilderCache.release(sb);
                    initParams();
                    return;
                }
                throw new IllegalArgumentException("you should initialize ImmersionBar in Activity first if used in Fragment");
            }
            throw new IllegalArgumentException("dialog cannot be null");
        }
        throw new IllegalArgumentException("Activity cannot be null!!!");
    }

    public static ImmersionBar with(Activity activity, Dialog dialog, String str) {
        Map<String, ImmersionBar> map = mImmersionBarMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity.toString());
        sb.append(dialog.toString());
        sb.append(str);
        ImmersionBar immersionBar = map.get(StringBuilderCache.release(sb));
        if (immersionBar == null) {
            ImmersionBar immersionBar2 = new ImmersionBar(activity, dialog, str);
            Map<String, ImmersionBar> map2 = mImmersionBarMap;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(activity.toString());
            sb2.append(dialog.toString());
            sb2.append(str);
            map2.put(StringBuilderCache.release(sb2), immersionBar2);
            return immersionBar2;
        }
        return immersionBar;
    }

    public void setPadding(int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = this.mContentView;
        if (viewGroup != null) {
            viewGroup.setPadding(i, i2, i3, i4);
        }
        this.mPaddingLeft = i;
        this.mPaddingTop = i2;
        this.mPaddingRight = i3;
        this.mPaddingBottom = i4;
    }

    public ImmersionBar fitsSystemWindows(boolean z, int i, int i2, float f) {
        fitsSystemWindowsInt(z, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, i2), f);
        return this;
    }

    public ImmersionBar fitsSystemWindowsInt(boolean z, int i, int i2, float f) {
        BarParams barParams = this.mBarParams;
        barParams.fits = z;
        barParams.contentColor = i;
        barParams.contentColorTransform = i2;
        barParams.contentAlpha = f;
        if (z) {
            if (this.mFitsStatusBarType == 0) {
                this.mFitsStatusBarType = 4;
            }
        } else {
            this.mFitsStatusBarType = 0;
        }
        this.mContentView.setBackgroundColor(ColorUtils.blendARGB(i, i2, f));
        return this;
    }
}
