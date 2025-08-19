package com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C491450J8y;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MicroGameBulletCardActivity extends FragmentActivity {
    public static final Companion Companion = new Companion();
    public BulletCardView bulletCardView;
    public List<String> subscribeEventNames;
    public final Lazy subscriber$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 76));

    public boolean com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onWindowFocusChanged(this, z);
    }

    private final MicroGameBulletCardActivity$subscriber$2$1 getSubscriber() {
        return (MicroGameBulletCardActivity$subscriber$2$1) this.subscriber$delegate.getValue();
    }

    public void com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onResume$___twin___() {
        super.onResume();
        BulletCardView bulletCardView = this.bulletCardView;
        if (bulletCardView != null) {
            bulletCardView.onEnterForeground();
        }
    }

    public void com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onStart$___twin___() {
        super.onStart();
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        BulletCardView bulletCardView = this.bulletCardView;
        if (bulletCardView != null) {
            bulletCardView.onEnterBackground();
        }
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ProcessMonitor processMonitor;
        BdpIPC bdpIpc;
        BdpBulletIpcProvider bdpBulletIpcProvider;
        super.onDestroy();
        unregisterJsEventSubscriber();
        int intExtra = getIntent().getIntExtra("restore_orientation", 2);
        String stringExtra = getIntent().getStringExtra("mp_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(stringExtra);
        if (bindLaunchInfo != null && (processMonitor = bindLaunchInfo.getProcessMonitor()) != null && (bdpIpc = processMonitor.getBdpIpc()) != null && (bdpBulletIpcProvider = (BdpBulletIpcProvider) bdpIpc.create(BdpBulletIpcProvider.class)) != null) {
            bdpBulletIpcProvider.onBulletCardActivityDestroy(stringExtra, intExtra);
        }
    }

    public final void registerJsEventSubscriber() {
        List<String> list = this.subscribeEventNames;
        if (list != null && !list.isEmpty()) {
            List<String> list2 = this.subscribeEventNames;
            Intrinsics.checkNotNull(list2);
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                EventCenter.registerJsEventSubscriber((String) it.next(), getSubscriber());
            }
        }
    }

    public final void unregisterJsEventSubscriber() {
        List<String> list = this.subscribeEventNames;
        if (list != null && !list.isEmpty()) {
            List<String> list2 = this.subscribeEventNames;
            Intrinsics.checkNotNull(list2);
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                EventCenter.unregisterJsEventSubscriber((String) it.next(), getSubscriber());
            }
        }
    }

    public static void com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(MicroGameBulletCardActivity microGameBulletCardActivity) {
        com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(microGameBulletCardActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(microGameBulletCardActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.m.bdp26.bul.MicroGameBulletCardActivity", "com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(MicroGameBulletCardActivity microGameBulletCardActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(microGameBulletCardActivity);
        microGameBulletCardActivity.com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onResume$___twin___();
    }

    public static void com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(MicroGameBulletCardActivity microGameBulletCardActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(microGameBulletCardActivity);
        microGameBulletCardActivity.com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onStart$___twin___();
    }

    public void com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onWindowFocusChanged$___twin___(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            BulletCardView bulletCardView = this.bulletCardView;
            if (bulletCardView != null) {
                bulletCardView.onEnterForeground();
                return;
            }
            return;
        }
        BulletCardView bulletCardView2 = this.bulletCardView;
        if (bulletCardView2 == null) {
            return;
        }
        bulletCardView2.onEnterBackground();
    }

    public static void com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(MicroGameBulletCardActivity microGameBulletCardActivity) {
        microGameBulletCardActivity.com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(microGameBulletCardActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.m.bdp26.bul.MicroGameBulletCardActivity", "com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onCreate$___twin___(Bundle bundle) {
        Map<String, ? extends Object> map;
        super.onCreate(bundle);
        C491450J8y.LJIIIIZZ(this);
        final String stringExtra = getIntent().getStringExtra("lynx_schema");
        Serializable serializableExtra = getIntent().getSerializableExtra("global_props");
        if (serializableExtra instanceof Map) {
            map = (Map) serializableExtra;
        } else {
            map = null;
        }
        Serializable serializableExtra2 = getIntent().getSerializableExtra("subscribe_event_names");
        if (serializableExtra2 instanceof List) {
            this.subscribeEventNames = (List) serializableExtra2;
        }
        BulletContextManager companion = BulletContextManager.Companion.getInstance();
        Uri uri = Uri.parse(stringExtra);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
        BulletContext orCreateContext = companion.getOrCreateContext("micro_game", uri, null, true, null);
        orCreateContext.getContainerContext().setGlobalProps(map);
        this.bulletCardView = new BulletCardView(this, null, 0);
        BulletCardView bulletCardView = this.bulletCardView;
        if (bulletCardView != null) {
            Uri uri2 = Uri.parse(stringExtra);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(schema)");
            bulletCardView.loadUri(uri2, null, orCreateContext, null, new IBulletLifeCycle.Base() { // from class: com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.MicroGameBulletCardActivity.onCreate.1
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                public void onClose() {
                    super.onClose();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("on lynx page close: ");
                    sb.append(stringExtra);
                    BdpLogger.e("MicroGameBulletCardActivity", StringBuilderCache.release(sb));
                    MicroGameBulletCardActivity microGameBulletCardActivity = MicroGameBulletCardActivity.this;
                    if (microGameBulletCardActivity.subscribeEventNames != null) {
                        microGameBulletCardActivity.unregisterJsEventSubscriber();
                    }
                    MicroGameBulletCardActivity.this.finish();
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public void onLoadFail(Uri uri3, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri3, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onLoadFail(uri3, e);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load uri fail: ");
                    sb.append(uri3);
                    sb.append('\n');
                    sb.append(e);
                    BdpLogger.e("MicroGameBulletCardActivity", StringBuilderCache.release(sb));
                    MicroGameBulletCardActivity.this.finish();
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public void onLoadUriSuccess(Uri uri3, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri3, "uri");
                    super.onLoadUriSuccess(uri3, iKitViewService);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load uri success: ");
                    sb.append(uri3);
                    BdpLogger.i("MicroGameBulletCardActivity", StringBuilderCache.release(sb));
                    MicroGameBulletCardActivity microGameBulletCardActivity = MicroGameBulletCardActivity.this;
                    if (microGameBulletCardActivity.subscribeEventNames != null) {
                        microGameBulletCardActivity.registerJsEventSubscriber();
                    }
                }
            });
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, this.bulletCardView);
    }

    public static void com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onWindowFocusChanged(MicroGameBulletCardActivity microGameBulletCardActivity, boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onWindowFocusChanged(microGameBulletCardActivity, z);
    }

    public static void com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(MicroGameBulletCardActivity microGameBulletCardActivity, Bundle bundle) {
        String name = microGameBulletCardActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(microGameBulletCardActivity.getSupportFragmentManager());
        }
        microGameBulletCardActivity.com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onCreate$___twin___(bundle);
    }

    public static void com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onWindowFocusChanged(MicroGameBulletCardActivity microGameBulletCardActivity, boolean z) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            microGameBulletCardActivity.com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onWindowFocusChanged$___twin___(z);
            return;
        }
        if (microGameBulletCardActivity instanceof Activity) {
            if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
                VideoBrightHelper.getInstance().recoverSystemAdjust(microGameBulletCardActivity, z);
            }
            MLCommonService.instance().onWindowFocusChanged(microGameBulletCardActivity, z);
            SplashAdServices.getSplashServiceV2().onWindowFocusChanged(microGameBulletCardActivity, z);
        }
        microGameBulletCardActivity.com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onWindowFocusChanged$___twin___(z);
    }

    public static boolean com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(MicroGameBulletCardActivity microGameBulletCardActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), microGameBulletCardActivity.getClass().getName(), null);
        }
        return microGameBulletCardActivity.com_bytedance_minigame_merge_app_miniapp_bdpservice_bullet_MicroGameBulletCardActivity__onKeyDown$___twin___(i, keyEvent);
    }

    /* loaded from: classes30.dex */
    public static final class Companion {
        public final boolean openMicroGameBulletCardActivity(BdpAppContext appContext, String schema, Map<String, String> map, String uniqueId, List<String> list, int i) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intent intent = new Intent();
            String appId = appContext.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            intent.putExtra("mp_id", appId);
            intent.putExtra("lynx_schema", schema);
            if (map != null) {
                HashMap map2 = new HashMap();
                map2.putAll(map);
                intent.putExtra("global_props", map2);
            }
            intent.putExtra("unique_id", uniqueId);
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                intent.putExtra("subscribe_event_names", arrayList);
            }
            intent.putExtra("restore_orientation", i);
            Activity currentActivity = appContext.getCurrentActivity();
            if (currentActivity != null) {
                intent.setClass(currentActivity, MicroGameBulletCardActivity.class);
                BdpPool.runOnMain(new ALambdaS545S0200000_20(currentActivity, intent, 25));
                return true;
            }
            return false;
        }
    }
}
