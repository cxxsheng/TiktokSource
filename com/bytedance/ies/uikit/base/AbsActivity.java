package com.bytedance.ies.uikit.base;

import X.C1254810ieK;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.AppHooks;
import com.bytedance.ies.uikit.layout.SafeViewLayout;
import com.bytedance.ies.uikit.statusbar.WindowTintManager;
import com.bytedance.ies.uikit.util.SafeViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes14.dex */
public abstract class AbsActivity extends AppCompatActivity implements IComponent {
    public static volatile int sActivityId;
    public boolean mDisableOptimizeViewHierarchy;
    public BroadcastReceiver mExitAppReceiver;
    public String mKey;
    public boolean mStatusActive;
    public boolean mStatusDestroyed;
    public WindowTintManager mTintManager;
    public static Set<String> sActivitySet = new HashSet();
    public static WeakContainer<AbsActivity> sFinishedActivityContainer = new WeakContainer<>();
    public static int mStartNum = 0;
    public WeakContainer<LifeCycleMonitor> mMonitors = new WeakContainer<>();
    public long mDestoryTime = 0;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.ies.uikit.base.AbsActivity.onSupportContentChanged()");
    }

    public static void android_widget_FrameLayout_fork_by_sceneContext_setId(FrameLayout frameLayout, int i) {
        frameLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.ies.uikit.base.AbsActivity.onSupportContentChanged()");
    }

    public void com_bytedance_ies_uikit_base_AbsActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_bytedance_ies_uikit_base_AbsActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    public boolean enableInitHook() {
        return true;
    }

    public boolean enableMobClick() {
        return true;
    }

    public int getRootViewId() {
        return 0;
    }

    public int getStatusBarBgColor() {
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public int getWindowsFlags() {
        return 0;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_bytedance_ies_uikit_base_AbsActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_bytedance_ies_uikit_base_AbsActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_bytedance_ies_uikit_base_AbsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void requestDisableOptimizeViewHierarchy() {
        this.mDisableOptimizeViewHierarchy = true;
    }

    public boolean useImmerseMode() {
        return true;
    }

    public WindowTintManager getTintManager() {
        return this.mTintManager;
    }

    public boolean isActive() {
        return this.mStatusActive;
    }

    public boolean isDestroyed2() {
        return this.mStatusDestroyed;
    }

    public boolean isViewValid() {
        return !this.mStatusDestroyed;
    }

    public int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060703);
    }

    public void setStatusBarColor() {
        getWindow().setStatusBarColor(getStatusBarColor());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        AppHooks.AppBackgroundHook appBackgroundHook;
        super.onStart();
        if (mStartNum == 0 && (appBackgroundHook = AppHooks.getAppBackgroundHook()) != null) {
            appBackgroundHook.onAppBackgoundSwitch(false);
        }
        mStartNum++;
    }

    public void com_bytedance_ies_uikit_base_AbsActivity__onStop$___twin___() {
        AppHooks.AppBackgroundHook appBackgroundHook;
        super.onStop();
        int i = mStartNum - 1;
        mStartNum = i;
        if (i == 0 && (appBackgroundHook = AppHooks.getAppBackgroundHook()) != null) {
            appBackgroundHook.onAppBackgoundSwitch(true);
        }
        this.mStatusActive = false;
        if (!this.mMonitors.isEmpty()) {
            Iterator<LifeCycleMonitor> it = this.mMonitors.iterator();
            while (it.hasNext()) {
                LifeCycleMonitor next = it.next();
                if (next != null) {
                    next.onStop();
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.mStatusActive = false;
        AppHooks.ActivityLifeCycleHook activityHook = AppHooks.getActivityHook();
        if (activityHook != null) {
            activityHook.onActivityPaused(this);
        }
        if (!this.mMonitors.isEmpty()) {
            Iterator<LifeCycleMonitor> it = this.mMonitors.iterator();
            while (it.hasNext()) {
                LifeCycleMonitor next = it.next();
                if (next != null) {
                    next.onPause();
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.mStatusActive = true;
        AppHooks.ActivityLifeCycleHook activityHook = AppHooks.getActivityHook();
        if (activityHook != null) {
            activityHook.onActivityResumed(this);
        }
        if (!this.mMonitors.isEmpty()) {
            Iterator<LifeCycleMonitor> it = this.mMonitors.iterator();
            while (it.hasNext()) {
                LifeCycleMonitor next = it.next();
                if (next != null) {
                    next.onResume();
                }
            }
        }
    }

    public static String getAliveActivitiesString() {
        Set<String> set = sActivitySet;
        if (set != null && !set.isEmpty()) {
            try {
                StringBuilder sb = new StringBuilder();
                int i = 0;
                for (String str : sActivitySet) {
                    if (i < sActivitySet.size() - 1) {
                        sb.append(str);
                        sb.append("|");
                    } else {
                        sb.append(str);
                    }
                    i++;
                }
                return sb.toString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.uik.ba.AbsActivity", "getAliveActivitiesString", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return "";
    }

    public static String getFinishedActivitiesString() {
        WeakContainer<AbsActivity> weakContainer = sFinishedActivityContainer;
        if (weakContainer != null && !weakContainer.isEmpty()) {
            try {
                StringBuilder sb = new StringBuilder();
                Iterator<AbsActivity> it = sFinishedActivityContainer.iterator();
                int i = 0;
                while (it.hasNext()) {
                    AbsActivity next = it.next();
                    if (next != null && !sActivitySet.contains(next.mKey) && next.isFinishing()) {
                        if (i < sFinishedActivityContainer.size() - 1) {
                            sb.append(next.mKey);
                            sb.append("|");
                        } else {
                            sb.append(next.mKey);
                        }
                    }
                    i++;
                }
                return sb.toString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.uik.ba.AbsActivity", "getFinishedActivitiesString", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return "";
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        LocalBroadcastManager.getInstance(this).unregisterReceiver(this.mExitAppReceiver);
        super.onDestroy();
        this.mDestoryTime = System.currentTimeMillis();
        this.mStatusDestroyed = true;
        if (!this.mMonitors.isEmpty()) {
            Iterator<LifeCycleMonitor> it = this.mMonitors.iterator();
            while (it.hasNext()) {
                LifeCycleMonitor next = it.next();
                if (next != null) {
                    next.onDestroy();
                }
            }
            this.mMonitors.clear();
        }
        onActivityDestroy(this);
        Logger.debug();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public void onSupportContentChanged() {
        View viewFindViewById;
        super.onSupportContentChanged();
        if (this.mDisableOptimizeViewHierarchy || (viewFindViewById = findViewById(R.id.action_bar_root)) == null) {
            return;
        }
        ViewParent parent = viewFindViewById.getParent();
        if (!FrameLayout.class.isInstance(parent)) {
            return;
        }
        View viewFindViewById2 = findViewById(android.R.id.content);
        if (FrameLayout.class.isInstance(viewFindViewById2)) {
            ViewGroup viewGroup = (ViewGroup) viewFindViewById2;
            if (viewGroup.getChildCount() == 1) {
                View childAt = viewGroup.getChildAt(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                FrameLayout frameLayout = (FrameLayout) parent;
                frameLayout.addView(childAt);
                android_view_View_fork_by_sceneContext_setId(viewFindViewById2, -1);
                android_widget_FrameLayout_fork_by_sceneContext_setId(frameLayout, android.R.id.content);
            }
        }
    }

    public void registerLifeCycleMonitor(LifeCycleMonitor lifeCycleMonitor) {
        this.mMonitors.add(lifeCycleMonitor);
    }

    public void setStatusBarBgColor(int i) {
        this.mTintManager.setStatusBarTintColor(i);
    }

    public void unregisterLifeCycleMonitor(LifeCycleMonitor lifeCycleMonitor) {
        this.mMonitors.remove(lifeCycleMonitor);
    }

    public static void com_bytedance_ies_uikit_base_AbsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AbsActivity absActivity) {
        absActivity.com_bytedance_ies_uikit_base_AbsActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(absActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.uik.ba.AbsActivity", "com_bytedance_ies_uikit_base_AbsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void onActivityCreate(AbsActivity absActivity) {
        if (absActivity != null) {
            try {
                sFinishedActivityContainer.add(absActivity);
                sActivitySet.add(absActivity.mKey);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.uik.ba.AbsActivity", "onActivityCreate", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void onActivityDestroy(AbsActivity absActivity) {
        if (absActivity != null) {
            try {
                sActivitySet.remove(absActivity.mKey);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.uik.ba.AbsActivity", "oacdes", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        if (bundle != null && bundle.containsKey("abs_Activity_Key")) {
            this.mKey = bundle.getString("abs_Activity_Key");
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            bundle.putString("abs_Activity_Key", this.mKey);
            bundle.putBoolean("WORKAROUND_FOR_BUG_19917_KEY", true);
        }
    }

    public void onSetContentView(View view) {
        SafeViewLayout safeViewLayout = new SafeViewLayout(this);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        safeViewLayout.setPadding(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(safeViewLayout, layoutParams);
        INVOKESPECIAL_com_bytedance_ies_uikit_base_AbsActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, safeViewLayout, new ViewGroup.LayoutParams(-1, -1));
        safeViewLayout.addView(view, -1, -1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        if (SafeViewManager.SafeViewSetting) {
            onSetContentView(view);
        } else {
            INVOKESPECIAL_com_bytedance_ies_uikit_base_AbsActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view);
        }
        if (useImmerseMode()) {
            setStatusBarColor();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        if (SafeViewManager.SafeViewSetting) {
            try {
                onSetContentView(LayoutInflater.from(this).inflate(i, (ViewGroup) null));
            } catch (InflateException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.ba.AbsActivity", "secon2v", "android/view/InflateException", ProfileManager.VERSION);
                INVOKESPECIAL_com_bytedance_ies_uikit_base_AbsActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, i);
            }
        } else {
            INVOKESPECIAL_com_bytedance_ies_uikit_base_AbsActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, i);
        }
        if (useImmerseMode()) {
            setStatusBarColor();
        }
    }

    public void com_bytedance_ies_uikit_base_AbsActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && bundle.containsKey("abs_Activity_Key")) {
            this.mKey = bundle.getString("abs_Activity_Key");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getCanonicalName());
            sb.append("@");
            int i = sActivityId;
            sActivityId = i + 1;
            sb.append(i);
            this.mKey = StringBuilderCache.release(sb);
        }
        AppHooks.InitHook initHook = AppHooks.getInitHook();
        if (initHook != null && enableInitHook()) {
            initHook.tryInit(this);
        }
        this.mExitAppReceiver = new BroadcastReceiver() { // from class: com.bytedance.ies.uikit.base.AbsActivity.1
            public AsyncContext _async_context;

            public void com_bytedance_ies_uikit_base_AbsActivity$1_fork_by_transmit_onReceive(Context context, Intent intent) {
                com_bytedance_ies_uikit_base_AbsActivity$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_bytedance_ies_uikit_base_AbsActivity$1_fork_by_transmit_onReceive(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_bytedance_ies_uikit_base_AbsActivity$1__onReceive$___twin___(Context context, Intent intent) {
                if (!AbsActivity.this.isFinishing()) {
                    AbsActivity.this.finish();
                }
            }

            public static void com_bytedance_ies_uikit_base_AbsActivity$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                com_bytedance_ies_uikit_base_AbsActivity$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context, intent);
            }

            public static void com_bytedance_ies_uikit_base_AbsActivity$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                anonymousClass1.com_bytedance_ies_uikit_base_AbsActivity$1__onReceive$___twin___(context, intent);
            }
        };
        LocalBroadcastManager.getInstance(this).registerReceiver(this.mExitAppReceiver, new IntentFilter("com.ss.android.common.app.action.exit_app"));
        onActivityCreate(this);
    }

    public static void INVOKESPECIAL_com_bytedance_ies_uikit_base_AbsActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(AppCompatActivity appCompatActivity, int i) {
        super.setContentView(i);
        C1254810ieK.LIZ(appCompatActivity, appCompatActivity.getWindow().getDecorView());
    }

    public static void INVOKESPECIAL_com_bytedance_ies_uikit_base_AbsActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(AppCompatActivity appCompatActivity, View view) {
        super.setContentView(view);
        C1254810ieK.LIZ(appCompatActivity, appCompatActivity.getWindow().getDecorView());
    }

    public static void com_bytedance_ies_uikit_base_AbsActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(AbsActivity absActivity, Bundle bundle) {
        String name = absActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(absActivity.getSupportFragmentManager());
        }
        absActivity.com_bytedance_ies_uikit_base_AbsActivity__onCreate$___twin___(bundle);
    }

    public void initImmersion(View view, boolean z) {
        if ((view != null || (getRootViewId() > 0 && (view = findViewById(getRootViewId())) != null)) && getRootViewId() >= 0) {
            immersionWindow(view, z);
        } else {
            if (getRootViewId() != -1) {
                return;
            }
            Window window = getWindow();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(getStatusBarBgColor());
        }
    }

    public void immersionWindow(View view, boolean z) {
        int i;
        Window window = getWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        int windowsFlags = getWindowsFlags();
        int statusBarBgColor = getStatusBarBgColor();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        if (z) {
            i = 0;
        } else {
            i = 8192;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i | OpenOptimizeTakePhotoMaxH.OPTION_H);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), android.R.color.transparent));
        WindowTintManager windowTintManager = new WindowTintManager(this, view, windowsFlags);
        this.mTintManager = windowTintManager;
        windowTintManager.setTintColor(statusBarBgColor);
        this.mTintManager.setStatusBarTintEnabled(true);
        this.mTintManager.setNavigationBarTintEnabled(false);
    }

    public void com_bytedance_ies_uikit_base_AbsActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        AppHooks.ActivityResultHook activityResultHook = AppHooks.getActivityResultHook();
        if (activityResultHook == null || !activityResultHook.onActivityResult(this, i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_ies_uikit_base_AbsActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(AppCompatActivity appCompatActivity, View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        C1254810ieK.LIZ(appCompatActivity, appCompatActivity.getWindow().getDecorView());
    }

    public static void com_bytedance_ies_uikit_base_AbsActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(AbsActivity absActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(absActivity.getClass().getSimpleName());
        }
        absActivity.com_bytedance_ies_uikit_base_AbsActivity__onActivityResult$___twin___(i, i2, intent);
    }
}
