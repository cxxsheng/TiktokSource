package com.ss.android.ugc.aweme.base.activity;

import X.C0WHO;
import X.C0WNJ;
import X.C1131000fQd;
import X.C1210520hUt;
import X.C1303030ju6;
import X.C1303060ju9;
import X.InterfaceC1303040ju7;
import X.ViewOnFocusChangeListenerC1303070juA;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.utils.LayoutBlockCheckExt;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.experiment.ViewLayoutBlockCheckAllExp;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.DisableAudioManagerHelper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class AmeSSActivity extends AmeActivity implements ICustomToast {
    public int mActivityAnimType;
    public C1210520hUt mAudioManagerHelper;
    public C0WNJ mCustomToast;
    public boolean mHideCustomToastStatusBar;
    public LayoutBlockCheckExt traversalBlockChecker;
    public SparseArray<IOnActivityResultListener> mIOnActivityResultListenerSparseArray = new SparseArray<>();
    public boolean mFocused = false;
    public boolean mIsFirstStart = true;
    public int mOriginTheme = -1;
    public int mCurTheme = -1;

    /* loaded from: classes13.dex */
    public interface IOnActivityResultListener {
        void onActivityResult(int i, int i2, Intent intent);
    }

    public void com_ss_android_ugc_aweme_base_activity_AmeSSActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_ss_android_ugc_aweme_base_activity_AmeSSActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    public boolean enableAudioFocusIntercept() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_ss_android_ugc_aweme_base_activity_AmeSSActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_ss_android_ugc_aweme_base_activity_AmeSSActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_base_activity_AmeSSActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        com_ss_android_ugc_aweme_base_activity_AmeSSActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onWindowFocusChanged(this, z);
    }

    private boolean isBackgroundSwitch() {
        if (AbsActivity.mStartNum == 0) {
            return true;
        }
        return false;
    }

    public void dismissCustomToast() {
        C0WNJ c0wnj = this.mCustomToast;
        if (c0wnj != null) {
            c0wnj.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.mIsFirstStart = false;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public void finish() {
        super.finish();
        int i = this.mActivityAnimType;
        if (i != 0) {
            C0WHO.LIZ(this, i);
        }
    }

    public void hideCustomToastStatusBar() {
        this.mHideCustomToastStatusBar = true;
        C0WNJ c0wnj = this.mCustomToast;
        if (c0wnj != null) {
            c0wnj.LJI = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C0WNJ c0wnj = this.mCustomToast;
        if (c0wnj != null) {
            c0wnj.LIZJ();
        }
    }

    public void showCustomToastStatusBar() {
        this.mHideCustomToastStatusBar = false;
        C0WNJ c0wnj = this.mCustomToast;
        if (c0wnj != null) {
            c0wnj.LJI = false;
        }
    }

    public boolean checkIfCanShowToast() {
        if (!isViewValid()) {
            return false;
        }
        if (this.mCustomToast == null) {
            C0WNJ c0wnj = new C0WNJ(this, false);
            this.mCustomToast = c0wnj;
            c0wnj.LJI = this.mHideCustomToastStatusBar;
            return true;
        }
        return true;
    }

    public void com_ss_android_ugc_aweme_base_activity_AmeSSActivity__onStop$___twin___() {
        C1210520hUt audioManagerHelper;
        super.onStop();
        if (!DisableAudioManagerHelper.isOpen() && (audioManagerHelper = getAudioManagerHelper(false)) != null && enableAudioFocusIntercept()) {
            audioManagerHelper.LIZ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C0WNJ c0wnj = this.mCustomToast;
        if (c0wnj != null) {
            c0wnj.LIZIZ();
        }
        SparseArray<IOnActivityResultListener> sparseArray = this.mIOnActivityResultListenerSparseArray;
        if (sparseArray != null) {
            sparseArray.clear();
            this.mIOnActivityResultListenerSparseArray = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        C1210520hUt audioManagerHelper;
        super.onResume();
        C0WNJ c0wnj = this.mCustomToast;
        if (c0wnj != null) {
            c0wnj.LJFF = false;
        }
        if (!DisableAudioManagerHelper.isOpen() && (audioManagerHelper = getAudioManagerHelper(true)) != null && enableAudioFocusIntercept()) {
            audioManagerHelper.LIZIZ(this);
        }
    }

    private C1210520hUt getAudioManagerHelper(boolean z) {
        if (this.mAudioManagerHelper == null) {
            this.mAudioManagerHelper = new C1210520hUt(this);
        }
        return this.mAudioManagerHelper;
    }

    public void com_ss_android_ugc_aweme_base_activity_AmeSSActivity__onWindowFocusChanged$___twin___(boolean z) {
        super.onWindowFocusChanged(z);
        C1131000fQd.LIZ.onNext(Boolean.valueOf(z));
    }

    public void setOnActivityResultListener(IOnActivityResultListener iOnActivityResultListener) {
        SparseArray<IOnActivityResultListener> sparseArray = this.mIOnActivityResultListenerSparseArray;
        if (sparseArray != null) {
            sparseArray.append(1001, iOnActivityResultListener);
        }
    }

    public void showCustomToast(String str) {
        if (!checkIfCanShowToast()) {
            return;
        }
        this.mCustomToast.LIZLLL(0, str, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    }

    public static void com_ss_android_ugc_aweme_base_activity_AmeSSActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AmeSSActivity ameSSActivity) {
        ameSSActivity.com_ss_android_ugc_aweme_base_activity_AmeSSActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(ameSSActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.act.ame2", "com_ss_android_ugc_aweme_base_activity_AmeSSActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        try {
            super.setTheme(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.act.ame2", "sethe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void showImeOnce(final View view) {
        if (this.mFocused) {
            return;
        }
        view.setOnFocusChangeListener(new ViewOnFocusChangeListenerC1303070juA(this, view, view.getOnFocusChangeListener()));
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ju8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.requestFocus();
            }
        });
        this.mFocused = true;
    }

    public void com_ss_android_ugc_aweme_base_activity_AmeSSActivity__onCreate$___twin___(Bundle bundle) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        try {
            super.onCreate(bundle);
            this.mHideCustomToastStatusBar = false;
            int i = this.mActivityAnimType;
            if (i != 0) {
                C0WHO.LIZIZ(this, i);
            }
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.act.ame2", "com_ss_android_ugc_aweme_base_activity_AmeSSActivity__onCreate$___twin___", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Lazy lazy = ViewLayoutBlockCheckAllExp.LIZ;
        if (((Number) ViewLayoutBlockCheckAllExp.LIZ.getValue()).intValue() == 1 && (window = getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            this.traversalBlockChecker = new LayoutBlockCheckExt(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        }
        if (this.mIOnActivityResultListenerSparseArray == null) {
            this.mIOnActivityResultListenerSparseArray = new SparseArray<>();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        LayoutBlockCheckExt layoutBlockCheckExt = this.traversalBlockChecker;
        if (layoutBlockCheckExt != null) {
            layoutBlockCheckExt.onMotionEvent(motionEvent);
        }
        if (motionEvent != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                C1303030ju6.LIZ = true;
                C1303030ju6.LIZJ = motionEvent.getX();
                C1303030ju6.LIZLLL = motionEvent.getY();
            } else if (actionMasked != 1 && actionMasked != 3) {
                if (actionMasked == 2) {
                    C1303030ju6.LJ = motionEvent.getX();
                    C1303030ju6.LJFF = motionEvent.getY();
                }
            } else {
                C1303030ju6.LIZ = false;
                C1303030ju6.LIZJ = -1.0f;
                C1303030ju6.LIZLLL = -1.0f;
                C1303030ju6.LJ = -1.0f;
                C1303030ju6.LJFF = -1.0f;
                C1303030ju6.LIZIZ = System.currentTimeMillis();
            }
        }
        if (C1303060ju9.LIZ) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) C1303060ju9.LIZIZ;
            if (!copyOnWriteArrayList.isEmpty() && motionEvent != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1303040ju7) it.next()).onTouchEvent(motionEvent);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void superOverridePendingTransition(int i, int i2) {
        super.overridePendingTransition(i, i2);
    }

    public void setOnActivityResultListener(int i, IOnActivityResultListener iOnActivityResultListener) {
        SparseArray<IOnActivityResultListener> sparseArray = this.mIOnActivityResultListenerSparseArray;
        if (sparseArray != null) {
            sparseArray.append(i, iOnActivityResultListener);
        }
    }

    public void showCustomLongToast(int i, String str) {
        if (!checkIfCanShowToast()) {
            return;
        }
        this.mCustomToast.LIZLLL(i, str, 3500);
    }

    public static void com_ss_android_ugc_aweme_base_activity_AmeSSActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onWindowFocusChanged(AmeSSActivity ameSSActivity, boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        com_ss_android_ugc_aweme_base_activity_AmeSSActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onWindowFocusChanged(ameSSActivity, z);
    }

    public void showCustomToast(int i, String str) {
        if (!checkIfCanShowToast()) {
            return;
        }
        this.mCustomToast.LIZLLL(i, str, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    }

    public static void com_ss_android_ugc_aweme_base_activity_AmeSSActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(AmeSSActivity ameSSActivity, Bundle bundle) {
        String name = ameSSActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(ameSSActivity.getSupportFragmentManager());
        }
        ameSSActivity.com_ss_android_ugc_aweme_base_activity_AmeSSActivity__onCreate$___twin___(bundle);
    }

    public static void com_ss_android_ugc_aweme_base_activity_AmeSSActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onWindowFocusChanged(AmeSSActivity ameSSActivity, boolean z) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            ameSSActivity.com_ss_android_ugc_aweme_base_activity_AmeSSActivity__onWindowFocusChanged$___twin___(z);
            return;
        }
        if (ameSSActivity instanceof Activity) {
            if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
                VideoBrightHelper.getInstance().recoverSystemAdjust(ameSSActivity, z);
            }
            MLCommonService.instance().onWindowFocusChanged(ameSSActivity, z);
            SplashAdServices.getSplashServiceV2().onWindowFocusChanged(ameSSActivity, z);
        }
        ameSSActivity.com_ss_android_ugc_aweme_base_activity_AmeSSActivity__onWindowFocusChanged$___twin___(z);
    }

    public void com_ss_android_ugc_aweme_base_activity_AmeSSActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.mIOnActivityResultListenerSparseArray.get(i) != null) {
            this.mIOnActivityResultListenerSparseArray.get(i).onActivityResult(i, i2, intent);
            return;
        }
        IOnActivityResultListener iOnActivityResultListener = this.mIOnActivityResultListenerSparseArray.get(1001);
        if (iOnActivityResultListener != null) {
            iOnActivityResultListener.onActivityResult(i, i2, intent);
        }
    }

    public void showCustomToast(String str, int i, int i2) {
        if (!checkIfCanShowToast()) {
            return;
        }
        this.mCustomToast.LIZLLL(0, str, i);
    }

    public static void com_ss_android_ugc_aweme_base_activity_AmeSSActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(AmeSSActivity ameSSActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(ameSSActivity.getClass().getSimpleName());
        }
        ameSSActivity.com_ss_android_ugc_aweme_base_activity_AmeSSActivity__onActivityResult$___twin___(i, i2, intent);
    }

    public void showCustomToast(int i, String str, int i2, int i3) {
        if (!checkIfCanShowToast()) {
            return;
        }
        this.mCustomToast.LIZLLL(i, str, i2);
    }
}
