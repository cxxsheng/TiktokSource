package com.bytedance.ies.uikit.base;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.uikit.toast.CustomToast;
import com.bytedance.ies.uikit.toast.CustomToastHandler;
import com.bytedance.ies.uikit.toast.ICustomViewToast;
import com.bytedance.ies.uikit.toast.IDurationToast;
import com.bytedance.ies.uikit.toast.IToastType;
import com.bytedance.ies.uikit.toast.IViewInflatedListener;
import com.bytedance.ies.uikit.toast.ToastAnimation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.List;

/* loaded from: classes22.dex */
public class SSActivity extends AbsActivity implements IDurationToast, ICustomToast, IToastType, ICustomViewToast {
    public static WindowFocusChangeListener mWindowFocusLisenter;
    public int mActivityAnimType;
    public boolean mHideCustomToastStatusBar;

    public interface WindowFocusChangeListener {
        void onWindowFocusChanged(Activity activity, boolean z);
    }

    public boolean com_bytedance_ies_uikit_base_SSActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_bytedance_ies_uikit_base_SSActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_bytedance_ies_uikit_base_SSActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    public void hideCustomToastStatusBar() {
        this.mHideCustomToastStatusBar = true;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_bytedance_ies_uikit_base_SSActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_bytedance_ies_uikit_base_SSActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onWindowFocusChanged(this, z);
    }

    @Override // android.app.Activity
    public void overridePendingTransition(int i, int i2) {
    }

    public void showCustomToastStatusBar() {
        this.mHideCustomToastStatusBar = false;
    }

    @Override // com.bytedance.ies.uikit.toast.IToastType
    public int showToastType() {
        return 1;
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public void dismissCustomToast() {
        CustomToastHandler.getInstance().dismiss();
    }

    public void com_bytedance_ies_uikit_base_SSActivity__onResume$___twin___() {
        super.onResume();
        CustomToastHandler.getInstance().onResume(this);
    }

    public void com_bytedance_ies_uikit_base_SSActivity__onStop$___twin___() {
        super.onStop();
        CustomToastHandler.getInstance().onStop(this);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        ActivityTransUtils.finishActivityAnim(this, this.mActivityAnimType);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        CustomToastHandler.getInstance().onPause(this);
        super.onPause();
    }

    @Override // com.bytedance.ies.uikit.toast.IToastType
    public int titleToastMargin() {
        return getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ab5);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.uik.ba.SSActivity", "obacpre6", "java/lang/IllegalStateException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            finish();
        }
    }

    private CustomToast ensureCustomToast() {
        if (showToastType() == 0) {
            CustomToast customToast = new CustomToast(this);
            customToast.setGravity(48);
            customToast.setScalable(false);
            customToast.setLightMode(false);
            customToast.setSwipeToDismiss(true);
            return customToast;
        }
        if (showToastType() == 2) {
            CustomToast customToast2 = new CustomToast(this);
            customToast2.setGravity(48);
            customToast2.setScalable(false);
            customToast2.setLightMode(true);
            customToast2.setSwipeToDismiss(true);
            return customToast2;
        }
        CustomToast customToast3 = new CustomToast(this, R.layout.__res_0x7f0d0ad5);
        customToast3.setGravity(17);
        customToast3.setScalable(false);
        customToast3.setSwipeToDismiss(false);
        customToast3.setShowAndHideAnimatorSet(ToastAnimation.showAlpha(customToast3.getContentView()), ToastAnimation.hideAlpha(customToast3.getContentView()));
        return customToast3;
    }

    public static void setWindowFocusLisenter(WindowFocusChangeListener windowFocusChangeListener) {
        mWindowFocusLisenter = windowFocusChangeListener;
    }

    public void setToastQueueLength(int i) {
        CustomToastHandler.getInstance().setQueueLength(i);
    }

    public void com_bytedance_ies_uikit_base_SSActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        this.mHideCustomToastStatusBar = false;
        ActivityTransUtils.startActivityAnim(this, this.mActivityAnimType);
    }

    public void com_bytedance_ies_uikit_base_SSActivity__onWindowFocusChanged$___twin___(boolean z) {
        super.onWindowFocusChanged(z);
        WindowFocusChangeListener windowFocusChangeListener = mWindowFocusLisenter;
        if (windowFocusChangeListener != null) {
            windowFocusChangeListener.onWindowFocusChanged(this, z);
        }
    }

    public static void com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(SSActivity sSActivity) {
        com_bytedance_ies_uikit_base_SSActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(sSActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(sSActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.uik.ba.SSActivity", "com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(SSActivity sSActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(sSActivity);
        sSActivity.com_bytedance_ies_uikit_base_SSActivity__onResume$___twin___();
    }

    public static void com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(SSActivity sSActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(sSActivity);
        sSActivity.com_bytedance_ies_uikit_base_SSActivity__onStart$___twin___();
    }

    public static void com_bytedance_ies_uikit_base_SSActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(SSActivity sSActivity) {
        sSActivity.com_bytedance_ies_uikit_base_SSActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(sSActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.uik.ba.SSActivity", "com_bytedance_ies_uikit_base_SSActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public void showCustomToast(String str) {
        if (!isViewValid()) {
            return;
        }
        ensureCustomToast().showToast(str);
    }

    public void superOverridePendingTransition(int i, int i2) {
        super.overridePendingTransition(i, i2);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public void showCustomLongToast(int i, String str) {
        if (!isViewValid()) {
            return;
        }
        ensureCustomToast().showToast(str, i);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public void showCustomToast(int i, String str) {
        if (!isViewValid()) {
            return;
        }
        ensureCustomToast().showToast(str, i);
    }

    public static void com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onWindowFocusChanged(SSActivity sSActivity, boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onWindowFocusChanged(sSActivity, z);
    }

    public static void com_bytedance_ies_uikit_base_SSActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(SSActivity sSActivity, Bundle bundle) {
        String name = sSActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(sSActivity.getSupportFragmentManager());
        }
        sSActivity.com_bytedance_ies_uikit_base_SSActivity__onCreate$___twin___(bundle);
    }

    public static void com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onWindowFocusChanged(SSActivity sSActivity, boolean z) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            sSActivity.com_bytedance_ies_uikit_base_SSActivity__onWindowFocusChanged$___twin___(z);
            return;
        }
        if (sSActivity instanceof Activity) {
            if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
                VideoBrightHelper.getInstance().recoverSystemAdjust(sSActivity, z);
            }
            MLCommonService.instance().onWindowFocusChanged(sSActivity, z);
            SplashAdServices.getSplashServiceV2().onWindowFocusChanged(sSActivity, z);
        }
        sSActivity.com_bytedance_ies_uikit_base_SSActivity__onWindowFocusChanged$___twin___(z);
    }

    @Override // com.bytedance.ies.uikit.toast.ICustomViewToast
    public void showCustomViewToast(int i, IViewInflatedListener iViewInflatedListener) throws Throwable {
        if (!isViewValid()) {
            return;
        }
        CustomToast customToast = new CustomToast(this);
        customToast.setGravity(48);
        customToast.setLightMode(true);
        customToast.setSwipeToDismiss(true);
        customToast.setDuration(5000L);
        customToast.setScalable(true);
        customToast.showToast(i, iViewInflatedListener);
    }

    @Override // com.bytedance.ies.uikit.toast.IDurationToast
    public void showCustomToast(String str, long j) {
        if (!isViewValid()) {
            return;
        }
        CustomToast customToastEnsureCustomToast = ensureCustomToast();
        customToastEnsureCustomToast.setDuration(j);
        customToastEnsureCustomToast.showToast(str);
    }

    public void com_bytedance_ies_uikit_base_SSActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        CustomToastHandler.getInstance().onResume(this);
        super.onActivityResult(i, i2, intent);
    }

    public static boolean com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(SSActivity sSActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), sSActivity.getClass().getName(), null);
        }
        return sSActivity.com_bytedance_ies_uikit_base_SSActivity__onKeyDown$___twin___(i, keyEvent);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public void showCustomToast(String str, int i, int i2) {
        if (!isViewValid()) {
            return;
        }
        CustomToast customToastEnsureCustomToast = ensureCustomToast();
        customToastEnsureCustomToast.setGravity(i2);
        customToastEnsureCustomToast.setDuration(i);
        customToastEnsureCustomToast.showToast(str);
    }

    @Override // com.bytedance.ies.uikit.toast.ICustomViewToast
    public void showCustomViewToast(int i, IViewInflatedListener iViewInflatedListener, int i2) throws Throwable {
        if (!isViewValid()) {
            return;
        }
        if (i2 <= 0) {
            i2 = 5000;
        }
        CustomToast customToast = new CustomToast(this);
        customToast.setGravity(48);
        customToast.setLightMode(true);
        customToast.setSwipeToDismiss(true);
        customToast.setDuration(i2);
        customToast.setScalable(true);
        customToast.showToast(i, iViewInflatedListener);
    }

    public static void com_bytedance_ies_uikit_base_SSActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(SSActivity sSActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(sSActivity.getClass().getSimpleName());
        }
        sSActivity.com_bytedance_ies_uikit_base_SSActivity__onActivityResult$___twin___(i, i2, intent);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public void showCustomToast(int i, String str, int i2, int i3) {
        if (!isViewValid()) {
            return;
        }
        CustomToast customToastEnsureCustomToast = ensureCustomToast();
        customToastEnsureCustomToast.setDuration(i2);
        customToastEnsureCustomToast.setGravity(i3);
        customToastEnsureCustomToast.showToast(str, i);
    }
}
