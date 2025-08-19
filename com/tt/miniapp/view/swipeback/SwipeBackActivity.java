package com.tt.miniapp.view.swipeback;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.keyboarddetect.KeyboardHeightProvider;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.view.swipeback.SwipeBackLayout;
import com.tt.miniapphost.view.BaseActivity;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class SwipeBackActivity extends BaseActivity implements IKeyboardObserver {
    public boolean isKeyBoardShow;
    public int mDefaultFragmentBackground;
    public SwipeBackLayout mSwipeBackLayout;
    public KeyboardHeightProvider provider;

    public void com_tt_miniapp_view_swipeback_SwipeBackActivity__onStop$___twin___() {
        super.onStop();
    }

    public void com_tt_miniapp_view_swipeback_SwipeBackActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_tt_miniapp_view_swipeback_SwipeBackActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_tt_miniapp_view_swipeback_SwipeBackActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_view_swipeback_SwipeBackActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_view_swipeback_SwipeBackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public int getDefaultFragmentBackground() {
        return this.mDefaultFragmentBackground;
    }

    public SwipeBackLayout getSwipeBackLayout() {
        return this.mSwipeBackLayout;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tt.miniapphost.view.BaseActivity, android.app.Activity
    public void finish() {
        this.provider.removeObserver(this);
        super.finish();
    }

    public boolean swipeBackPriority() {
        if (getSupportFragmentManager().getBackStackEntryCount() <= 1) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        KeyboardHeightProvider keyboardHeightProvider = this.provider;
        if (keyboardHeightProvider != null) {
            keyboardHeightProvider.close();
            this.provider.removeObserver(this);
            this.provider = null;
        }
        super.onDestroy();
    }

    public void onActivityCreate() {
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundDrawable(null);
        this.mSwipeBackLayout = new SwipeBackLayout(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mSwipeBackLayout, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), new Runnable() { // from class: com.tt.miniapp.view.swipeback.SwipeBackActivity.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                KeyboardHeightProvider keyboardHeightProvider = SwipeBackActivity.this.provider;
                if (keyboardHeightProvider != null) {
                    keyboardHeightProvider.start();
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(getSwipeBackLayout(), 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getX() > 0.0f) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    public void setDefaultFragmentBackground(int i) {
        this.mDefaultFragmentBackground = i;
    }

    public void setEdgeLevel(SwipeBackLayout.EdgeLevel edgeLevel) {
        this.mSwipeBackLayout.setEdgeLevel(edgeLevel);
    }

    public void setSwipeBackEnable(boolean z) {
        this.mSwipeBackLayout.setEnableGesture(z);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public View findViewById(int i) {
        SwipeBackLayout swipeBackLayout;
        View viewFindViewById = super.findViewById(i);
        if (viewFindViewById == null && (swipeBackLayout = this.mSwipeBackLayout) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(swipeBackLayout, i);
        }
        return viewFindViewById;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        this.mSwipeBackLayout.attachToActivity(this);
    }

    public void setEdgeLevel(int i) {
        this.mSwipeBackLayout.setEdgeLevel(i);
    }

    public static void com_tt_miniapp_view_swipeback_SwipeBackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(SwipeBackActivity swipeBackActivity) {
        swipeBackActivity.com_tt_miniapp_view_swipeback_SwipeBackActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(swipeBackActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.v.swipeback.SwipeBackActivity", "com_tt_miniapp_view_swipeback_SwipeBackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void com_tt_miniapp_view_swipeback_SwipeBackActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        onActivityCreate();
        KeyboardHeightProvider keyboardHeightProvider = new KeyboardHeightProvider(this);
        this.provider = keyboardHeightProvider;
        keyboardHeightProvider.addObserver(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mSwipeBackLayout, new View.OnTouchListener() { // from class: com.tt.miniapp.view.swipeback.SwipeBackActivity.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                SwipeBackActivity swipeBackActivity = SwipeBackActivity.this;
                if (swipeBackActivity.isKeyBoardShow) {
                    InputMethodUtil.hideSoftKeyboard(swipeBackActivity);
                    return false;
                }
                return false;
            }
        });
        this.mSwipeBackLayout.setOnSwipeBackListener(new SwipeBackLayout.OnSwipeBackListener() { // from class: com.tt.miniapp.view.swipeback.SwipeBackActivity.2
            @Override // com.tt.miniapp.view.swipeback.SwipeBackLayout.OnSwipeBackListener
            public void onSwipeBack(Activity activity) {
                SwipeBackActivity.this.finish();
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver
    public void onKeyboardHeightChanged(int i, int i2) {
        if (i > 0) {
            this.isKeyBoardShow = true;
        } else {
            this.isKeyBoardShow = false;
        }
    }

    public static void com_tt_miniapp_view_swipeback_SwipeBackActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(SwipeBackActivity swipeBackActivity, Bundle bundle) {
        String name = swipeBackActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(swipeBackActivity.getSupportFragmentManager());
        }
        swipeBackActivity.com_tt_miniapp_view_swipeback_SwipeBackActivity__onCreate$___twin___(bundle);
    }

    public void com_tt_miniapp_view_swipeback_SwipeBackActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    public static void com_tt_miniapp_view_swipeback_SwipeBackActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(SwipeBackActivity swipeBackActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(swipeBackActivity.getClass().getSimpleName());
        }
        swipeBackActivity.com_tt_miniapp_view_swipeback_SwipeBackActivity__onActivityResult$___twin___(i, i2, intent);
    }
}
