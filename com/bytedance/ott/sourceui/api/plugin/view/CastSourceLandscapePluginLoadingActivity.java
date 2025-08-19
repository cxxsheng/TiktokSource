package com.bytedance.ott.sourceui.api.plugin.view;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.bean.CastSourceUIDependWrapper;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceKeyEventHandler;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceAnimView;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader;
import com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener;
import com.bytedance.ott.sourceui.api.utils.ImmersedStatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class CastSourceLandscapePluginLoadingActivity extends Activity {
    public static final Companion Companion = new Companion();
    public static WeakReference<CastSourceLandscapePluginLoadingActivity> activityIns;
    public static ICastPluginLoader tempController;
    public static ICastSourceUIDepend tempDepend;
    public FrameLayout contentFl;
    public ICastPluginLoader controller;
    public CastSourceLandscapePluginLoadingActivity$controllerLoadedListener$1 controllerLoadedListener = new IPluginLoadListener() { // from class: com.bytedance.ott.sourceui.api.plugin.view.CastSourceLandscapePluginLoadingActivity$controllerLoadedListener$1
        @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
        public void onSuccess() throws JSONException {
            CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(this.this$0.depend, SystemClock.uptimeMillis() - this.this$0.loadPluginTimestamp, true, 0, null, "cast");
            CastSourceLandscapePluginLoadingActivity castSourceLandscapePluginLoadingActivity = this.this$0;
            if (castSourceLandscapePluginLoadingActivity.isEnterAnimFinish) {
                castSourceLandscapePluginLoadingActivity.showSearchActivity();
            }
        }

        @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
        public void onFailed(int i, String str) throws JSONException {
            CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(this.this$0.depend, SystemClock.uptimeMillis() - this.this$0.loadPluginTimestamp, false, i, str, "cast");
            CastSourceLandscapePluginLoadingView castSourceLandscapePluginLoadingView = this.this$0.pluginLoadingView;
            if (castSourceLandscapePluginLoadingView != null) {
                castSourceLandscapePluginLoadingView.updateViewStatus(2);
            }
        }
    };
    public ICastSourceUIDepend depend;
    public boolean isEnterAnimFinish;
    public long loadPluginTimestamp;
    public CastSourceLandscapePluginLoadingView pluginLoadingView;
    public View searchView;

    @JvmStatic
    public static final void start(Context context, ICastSourceUIDepend iCastSourceUIDepend, ICastPluginLoader iCastPluginLoader) {
        Companion.start(context, iCastSourceUIDepend, iCastPluginLoader);
    }

    public boolean com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private final void initStatusBar() {
        ImmersedStatusBarUtils.INSTANCE.enterFullScreenHideNavigation(this);
    }

    public void com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity__onResume$___twin___() {
        super.onResume();
        initStatusBar();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WeakReference<CastSourceLandscapePluginLoadingActivity> weakReference = activityIns;
        if (weakReference != null) {
            weakReference.clear();
        }
        activityIns = null;
        ICastPluginLoader iCastPluginLoader = this.controller;
        if (iCastPluginLoader != null) {
            iCastPluginLoader.setPluginLoadListener(null);
        }
    }

    public final void realFinish() {
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f0102e0, R.anim.__res_0x7f0102e0);
        if (CastSourceUIManager.INSTANCE.getCastingDevice() == null) {
            CastSourceUIApiAppLogEvent.INSTANCE.exit();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        KeyEvent.Callback callback = this.searchView;
        if (!(callback instanceof ICastSourceAnimView)) {
            callback = null;
        }
        ICastSourceAnimView iCastSourceAnimView = (ICastSourceAnimView) callback;
        if (iCastSourceAnimView != null) {
            iCastSourceAnimView.performExit(new ALambdaS879S0100000_48(this, 27));
            return;
        }
        CastSourceLandscapePluginLoadingView castSourceLandscapePluginLoadingView = this.pluginLoadingView;
        if ((castSourceLandscapePluginLoadingView instanceof ICastSourceAnimView) && castSourceLandscapePluginLoadingView != null) {
            castSourceLandscapePluginLoadingView.performExit(new ALambdaS879S0100000_48(this, 28));
        } else {
            realFinish();
        }
    }

    public final void showSearchActivity() {
        View castLandscapeSearchView2;
        FrameLayout frameLayout;
        LandscapePluginLoadingCastSourceUIDepend landscapePluginLoadingCastSourceUIDepend = new LandscapePluginLoadingCastSourceUIDepend(new WeakReference(this), this.depend);
        ICastPluginLoader iCastPluginLoader = this.controller;
        if (iCastPluginLoader != null) {
            castLandscapeSearchView2 = iCastPluginLoader.getCastLandscapeSearchView2(this, landscapePluginLoadingCastSourceUIDepend, false);
        } else {
            castLandscapeSearchView2 = null;
        }
        this.searchView = castLandscapeSearchView2;
        FrameLayout frameLayout2 = this.contentFl;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
        }
        View view = this.searchView;
        if (view != null && (frameLayout = this.contentFl) != null) {
            frameLayout.addView(view);
        }
    }

    public static void com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(CastSourceLandscapePluginLoadingActivity castSourceLandscapePluginLoadingActivity) {
        com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(castSourceLandscapePluginLoadingActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(castSourceLandscapePluginLoadingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.plu.v.CastSourceLandscapePluginLoadingActivity", "com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(CastSourceLandscapePluginLoadingActivity castSourceLandscapePluginLoadingActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(castSourceLandscapePluginLoadingActivity);
        castSourceLandscapePluginLoadingActivity.com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity__onResume$___twin___();
    }

    public static void com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(CastSourceLandscapePluginLoadingActivity castSourceLandscapePluginLoadingActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(castSourceLandscapePluginLoadingActivity);
        castSourceLandscapePluginLoadingActivity.com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity__onStart$___twin___();
    }

    public static void com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(CastSourceLandscapePluginLoadingActivity castSourceLandscapePluginLoadingActivity) {
        castSourceLandscapePluginLoadingActivity.com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(castSourceLandscapePluginLoadingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.plu.v.CastSourceLandscapePluginLoadingActivity", "com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.Callback callback = this.searchView;
        Integer numValueOf = null;
        if (!(callback instanceof ICastSourceKeyEventHandler)) {
            callback = null;
        }
        ICastSourceKeyEventHandler iCastSourceKeyEventHandler = (ICastSourceKeyEventHandler) callback;
        if (iCastSourceKeyEventHandler != null) {
            if (keyEvent != null) {
                numValueOf = Integer.valueOf(keyEvent.getKeyCode());
            }
            if (iCastSourceKeyEventHandler.onInterceptKeyDown(numValueOf, keyEvent)) {
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        CastSourceLandscapePluginLoadingActivity castSourceLandscapePluginLoadingActivity;
        INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        WeakReference<CastSourceLandscapePluginLoadingActivity> weakReference = activityIns;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<CastSourceLandscapePluginLoadingActivity> weakReference2 = activityIns;
            if (weakReference2 != null && (castSourceLandscapePluginLoadingActivity = weakReference2.get()) != null) {
                castSourceLandscapePluginLoadingActivity.finish();
            }
            WeakReference<CastSourceLandscapePluginLoadingActivity> weakReference3 = activityIns;
            if (weakReference3 != null) {
                weakReference3.clear();
            }
        }
        activityIns = new WeakReference<>(this);
        ICastSourceUIDepend iCastSourceUIDepend = tempDepend;
        this.depend = iCastSourceUIDepend;
        tempDepend = null;
        this.controller = tempController;
        tempController = null;
        if (iCastSourceUIDepend != null && iCastSourceUIDepend.landscapeActivitySensorEnable()) {
            i = 6;
        } else {
            i = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, i);
        initStatusBar();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3575);
        this.contentFl = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.e4f);
        CastSourceLandscapePluginLoadingView castSourceLandscapePluginLoadingView = new CastSourceLandscapePluginLoadingView(this, null, 0, this.depend);
        this.pluginLoadingView = castSourceLandscapePluginLoadingView;
        castSourceLandscapePluginLoadingView.setOnEnterAnimFinish(new ALambdaS879S0100000_48(this, 29));
        CastSourceLandscapePluginLoadingView castSourceLandscapePluginLoadingView2 = this.pluginLoadingView;
        if (castSourceLandscapePluginLoadingView2 != null) {
            castSourceLandscapePluginLoadingView2.setOnBackClick(new ALambdaS879S0100000_48(this, 30));
        }
        CastSourceLandscapePluginLoadingView castSourceLandscapePluginLoadingView3 = this.pluginLoadingView;
        if (castSourceLandscapePluginLoadingView3 != null) {
            castSourceLandscapePluginLoadingView3.setOnRetryClick(new ALambdaS879S0100000_48(this, 31));
        }
        FrameLayout frameLayout = this.contentFl;
        if (frameLayout != null) {
            frameLayout.addView(this.pluginLoadingView);
        }
        ICastPluginLoader iCastPluginLoader = this.controller;
        if (iCastPluginLoader == null) {
            CastSourceLandscapePluginLoadingView castSourceLandscapePluginLoadingView4 = this.pluginLoadingView;
            if (castSourceLandscapePluginLoadingView4 != null) {
                castSourceLandscapePluginLoadingView4.updateViewStatus(2);
                return;
            }
            return;
        }
        if (iCastPluginLoader.hasLoadedController()) {
            if (this.isEnterAnimFinish) {
                showSearchActivity();
            }
        } else {
            iCastPluginLoader.setPluginLoadListener(this.controllerLoadedListener);
            this.loadPluginTimestamp = SystemClock.uptimeMillis();
            ICastPluginLoader iCastPluginLoader2 = this.controller;
            if (iCastPluginLoader2 == null) {
                return;
            }
            ICastPluginLoader.DefaultImpls.loadPlugin$default(iCastPluginLoader2, false, 1, null);
        }
    }

    public static final class LandscapePluginLoadingCastSourceUIDepend extends CastSourceUIDependWrapper {
        public final WeakReference<Activity> activityWR;

        public LandscapePluginLoadingCastSourceUIDepend(WeakReference<Activity> weakReference, ICastSourceUIDepend iCastSourceUIDepend) {
            super(iCastSourceUIDepend);
            this.activityWR = weakReference;
        }

        @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDependWrapper, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
        public void onSearchPageClose(Context context, boolean z, int i) {
            Activity activity = this.activityWR.get();
            if (activity != null) {
                activity.finish();
            }
            super.onSearchPageClose(context, z, i);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.CastSourceLandscapePluginLoadingActivity", "INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static final class Companion {
        @JvmStatic
        public final void start(Context context, ICastSourceUIDepend iCastSourceUIDepend, ICastPluginLoader iCastPluginLoader) {
            CastSourceLandscapePluginLoadingActivity.tempDepend = iCastSourceUIDepend;
            CastSourceLandscapePluginLoadingActivity.tempController = iCastPluginLoader;
            Intent intent = new Intent(context, (Class<?>) CastSourceLandscapePluginLoadingActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static boolean com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(CastSourceLandscapePluginLoadingActivity castSourceLandscapePluginLoadingActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), castSourceLandscapePluginLoadingActivity.getClass().getName(), null);
        }
        return castSourceLandscapePluginLoadingActivity.com_bytedance_ott_sourceui_api_plugin_view_CastSourceLandscapePluginLoadingActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
