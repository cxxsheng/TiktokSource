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
public final class CastSourcePluginLoadingActivity extends Activity {
    public static final Companion Companion = new Companion();
    public static WeakReference<CastSourcePluginLoadingActivity> activityIns;
    public static ICastPluginLoader tempController;
    public static ICastSourceUIDepend tempDepend;
    public FrameLayout contentFl;
    public ICastPluginLoader controller;
    public CastSourcePluginLoadingActivity$controllerLoadedListener$1 controllerLoadedListener = new IPluginLoadListener() { // from class: com.bytedance.ott.sourceui.api.plugin.view.CastSourcePluginLoadingActivity$controllerLoadedListener$1
        @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
        public void onSuccess() throws JSONException {
            CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(this.this$0.depend, SystemClock.uptimeMillis() - this.this$0.loadPluginTimestamp, true, 0, null, "cast");
            this.this$0.showSearchActivity();
        }

        @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
        public void onFailed(int i, String str) throws JSONException {
            CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(this.this$0.depend, SystemClock.uptimeMillis() - this.this$0.loadPluginTimestamp, false, i, str, "cast");
            CastSourcePluginLoadingView castSourcePluginLoadingView = this.this$0.pluginLoadingView;
            if (castSourcePluginLoadingView != null) {
                castSourcePluginLoadingView.updateViewStatus(2);
            }
        }
    };
    public ICastSourceUIDepend depend;
    public long loadPluginTimestamp;
    public CastSourcePluginLoadingView pluginLoadingView;
    public View searchView;

    @JvmStatic
    public static final void start(Context context, ICastSourceUIDepend iCastSourceUIDepend, ICastPluginLoader iCastPluginLoader) {
        Companion.start(context, iCastSourceUIDepend, iCastPluginLoader);
    }

    public boolean com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private final void initStatusBar() {
        ImmersedStatusBarUtils.INSTANCE.setStatusBarDarkMode(this);
    }

    public void com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity__onResume$___twin___() {
        super.onResume();
        initStatusBar();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (CastSourceUIManager.INSTANCE.getCastingDevice() == null) {
            CastSourceUIApiAppLogEvent.INSTANCE.exit();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WeakReference<CastSourcePluginLoadingActivity> weakReference = activityIns;
        if (weakReference != null) {
            weakReference.clear();
        }
        activityIns = null;
        ICastPluginLoader iCastPluginLoader = this.controller;
        if (iCastPluginLoader != null) {
            iCastPluginLoader.setPluginLoadListener(null);
        }
    }

    public final void showSearchActivity() {
        View castSearchView;
        FrameLayout frameLayout;
        PluginLoadingCastSourceUIDepend pluginLoadingCastSourceUIDepend = new PluginLoadingCastSourceUIDepend(new WeakReference(this), this.depend);
        ICastPluginLoader iCastPluginLoader = this.controller;
        if (iCastPluginLoader != null) {
            castSearchView = iCastPluginLoader.getCastSearchView(this, pluginLoadingCastSourceUIDepend);
        } else {
            castSearchView = null;
        }
        this.searchView = castSearchView;
        FrameLayout frameLayout2 = this.contentFl;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
        }
        View view = this.searchView;
        if (view != null && (frameLayout = this.contentFl) != null) {
            frameLayout.addView(view);
        }
    }

    public static void com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(CastSourcePluginLoadingActivity castSourcePluginLoadingActivity) {
        com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(castSourcePluginLoadingActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(castSourcePluginLoadingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.plu.v.CastSourcePluginLoadingActivity", "com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(CastSourcePluginLoadingActivity castSourcePluginLoadingActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(castSourcePluginLoadingActivity);
        castSourcePluginLoadingActivity.com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity__onResume$___twin___();
    }

    public static void com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(CastSourcePluginLoadingActivity castSourcePluginLoadingActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(castSourcePluginLoadingActivity);
        castSourcePluginLoadingActivity.com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity__onStart$___twin___();
    }

    public static void com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(CastSourcePluginLoadingActivity castSourcePluginLoadingActivity) {
        castSourcePluginLoadingActivity.com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(castSourcePluginLoadingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.plu.v.CastSourcePluginLoadingActivity", "com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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
        CastSourcePluginLoadingActivity castSourcePluginLoadingActivity;
        INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        WeakReference<CastSourcePluginLoadingActivity> weakReference = activityIns;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<CastSourcePluginLoadingActivity> weakReference2 = activityIns;
            if (weakReference2 != null && (castSourcePluginLoadingActivity = weakReference2.get()) != null) {
                castSourcePluginLoadingActivity.finish();
            }
            WeakReference<CastSourcePluginLoadingActivity> weakReference3 = activityIns;
            if (weakReference3 != null) {
                weakReference3.clear();
            }
        }
        activityIns = new WeakReference<>(this);
        this.depend = tempDepend;
        tempDepend = null;
        this.controller = tempController;
        tempController = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        initStatusBar();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3576);
        this.contentFl = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.e4f);
        CastSourcePluginLoadingView castSourcePluginLoadingView = new CastSourcePluginLoadingView(this, null, 0, this.depend);
        this.pluginLoadingView = castSourcePluginLoadingView;
        castSourcePluginLoadingView.setOnBackClick(new ALambdaS879S0100000_48(this, 32));
        CastSourcePluginLoadingView castSourcePluginLoadingView2 = this.pluginLoadingView;
        if (castSourcePluginLoadingView2 != null) {
            castSourcePluginLoadingView2.setOnRetryClick(new ALambdaS879S0100000_48(this, 33));
        }
        FrameLayout frameLayout = this.contentFl;
        if (frameLayout != null) {
            frameLayout.addView(this.pluginLoadingView);
        }
        ICastPluginLoader iCastPluginLoader = this.controller;
        if (iCastPluginLoader == null) {
            CastSourcePluginLoadingView castSourcePluginLoadingView3 = this.pluginLoadingView;
            if (castSourcePluginLoadingView3 != null) {
                castSourcePluginLoadingView3.updateViewStatus(2);
                return;
            }
            return;
        }
        if (iCastPluginLoader.hasLoadedController()) {
            showSearchActivity();
            return;
        }
        iCastPluginLoader.setPluginLoadListener(this.controllerLoadedListener);
        this.loadPluginTimestamp = SystemClock.uptimeMillis();
        ICastPluginLoader iCastPluginLoader2 = this.controller;
        if (iCastPluginLoader2 == null) {
            return;
        }
        ICastPluginLoader.DefaultImpls.loadPlugin$default(iCastPluginLoader2, false, 1, null);
    }

    public static final class PluginLoadingCastSourceUIDepend extends CastSourceUIDependWrapper {
        public final WeakReference<Activity> activityWR;

        public PluginLoadingCastSourceUIDepend(WeakReference<Activity> weakReference, ICastSourceUIDepend iCastSourceUIDepend) {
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

    public static void INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.CastSourcePluginLoadingActivity", "INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static final class Companion {
        @JvmStatic
        public final void start(Context context, ICastSourceUIDepend iCastSourceUIDepend, ICastPluginLoader iCastPluginLoader) {
            CastSourcePluginLoadingActivity.tempDepend = iCastSourceUIDepend;
            CastSourcePluginLoadingActivity.tempController = iCastPluginLoader;
            Intent intent = new Intent(context, (Class<?>) CastSourcePluginLoadingActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static boolean com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(CastSourcePluginLoadingActivity castSourcePluginLoadingActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), castSourcePluginLoadingActivity.getClass().getName(), null);
        }
        return castSourcePluginLoadingActivity.com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
