package com.bytedance.minigame.merge.appbase.view;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowManager;
import com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowRoot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public class ViewWindowActivity extends AppCompatActivity {
    public static final Map<String, ViewWindowRoot> viewWindowRootMap = new ConcurrentHashMap();
    public String mViewKey;
    public ViewWindowRoot mViewWindowRoot;

    public boolean com_bytedance_minigame_merge_appbase_view_ViewWindowActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_bytedance_minigame_merge_appbase_view_ViewWindowActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_bytedance_minigame_merge_appbase_view_ViewWindowActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_bytedance_minigame_merge_appbase_view_ViewWindowActivity__onStop$___twin___() {
        super.onStop();
    }

    public void com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        ActivityUtil.onActivityExit(this, 0);
    }

    @Override // android.app.Activity
    public void finishAndRemoveTask() {
        super.finishAndRemoveTask();
        ActivityUtil.onActivityExit(this, 0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.mViewWindowRoot.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        viewWindowRootMap.remove(this.mViewKey);
    }

    public void processWindowOptions() {
        getWindow().setStatusBarColor(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), OpenOptimizeTakePhotoMaxH.OPTION_H);
    }

    public static void com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(ViewWindowActivity viewWindowActivity) {
        com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(viewWindowActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(viewWindowActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.v.ViewWindowActivity", "com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(ViewWindowActivity viewWindowActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(viewWindowActivity);
        viewWindowActivity.com_bytedance_minigame_merge_appbase_view_ViewWindowActivity__onResume$___twin___();
    }

    public static void com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(ViewWindowActivity viewWindowActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(viewWindowActivity);
        viewWindowActivity.com_bytedance_minigame_merge_appbase_view_ViewWindowActivity__onStart$___twin___();
    }

    public static void com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(ViewWindowActivity viewWindowActivity) {
        viewWindowActivity.com_bytedance_minigame_merge_appbase_view_ViewWindowActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(viewWindowActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.app.v.ViewWindowActivity", "com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_bytedance_minigame_merge_appbase_view_ViewWindowActivity__onCreate$___twin___(Bundle bundle) {
        ActivityUtil.onActivityIn(this, 0);
        super.onCreate(bundle);
        processWindowOptions();
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("view_key");
            this.mViewKey = stringExtra;
            Map<String, ViewWindowRoot> map = viewWindowRootMap;
            if (map.containsKey(stringExtra)) {
                ViewWindowRoot viewWindowRoot = map.get(this.mViewKey);
                if (viewWindowRoot != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, viewWindowRoot.getContainer());
                    viewWindowRoot.bindActivity(this);
                    this.mViewWindowRoot = viewWindowRoot;
                    return;
                }
                throw new Error("viewwindow is null");
            }
            throw new Error("no viewwindow in activity");
        }
        throw new Error("no viewwindow key in activity");
    }

    @Override // android.app.Activity
    public void overridePendingTransition(int i, int i2) {
        super.overridePendingTransition(i, i2);
    }

    public static void com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(ViewWindowActivity viewWindowActivity, Bundle bundle) {
        String name = viewWindowActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(viewWindowActivity.getSupportFragmentManager());
        }
        viewWindowActivity.com_bytedance_minigame_merge_appbase_view_ViewWindowActivity__onCreate$___twin___(bundle);
    }

    public void com_bytedance_minigame_merge_appbase_view_ViewWindowActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        ViewWindowManager.dispatchActivityResult(this, i, i2, intent);
    }

    public static boolean com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(ViewWindowActivity viewWindowActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), viewWindowActivity.getClass().getName(), null);
        }
        return viewWindowActivity.com_bytedance_minigame_merge_appbase_view_ViewWindowActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public static void com_bytedance_minigame_merge_appbase_view_ViewWindowActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(ViewWindowActivity viewWindowActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(viewWindowActivity.getClass().getSimpleName());
        }
        viewWindowActivity.com_bytedance_minigame_merge_appbase_view_ViewWindowActivity__onActivityResult$___twin___(i, i2, intent);
    }
}
