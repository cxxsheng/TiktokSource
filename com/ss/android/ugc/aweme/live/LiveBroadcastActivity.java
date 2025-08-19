package com.ss.android.ugc.aweme.live;

import X.ActivityC1302960jtz;
import X.C04ZY;
import X.C0B14;
import X.C0CFB;
import X.C0HJN;
import X.C1053140dP3;
import X.C1301110jr0;
import X.C1302790jti;
import X.C1302810jtk;
import X.C1EWD;
import X.C21634119eq;
import X.C707760Ril;
import X.C944780aaH;
import X.InterfaceC1053130dP2;
import X.InterfaceC1302800jtj;
import X.InterfaceC1302820jtl;
import X.InterfaceC1489005lV;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.livesdkapi.service.IBaseBroadcastService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.live.ui.SurfaceOptimizeFrameLayout;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class LiveBroadcastActivity extends ActivityC1302960jtz implements InterfaceC1489005lV, InterfaceC1053130dP2 {
    public Fragment d;
    public C1301110jr0 e;
    public boolean f;
    public C1302810jtk g = new C1302810jtk(this);
    public C1302790jti h = null;

    @Override // X.InterfaceC1053130dP2
    public final boolean isAnchor() {
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ActivityResultCaller activityResultCaller = this.d;
        if ((activityResultCaller instanceof C04ZY) && ((C04ZY) activityResultCaller).onBackPressed()) {
            return;
        }
        C1EWD.LIZJ(6, "LiveBroadcastActivityTag", "onBackPressed");
        super.onBackPressed();
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv547", "com_ss_android_ugc_aweme_live_LiveBroadcastActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1053130dP2
    public final C1053140dP3 K() {
        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if ("AbsInteractionFragment".equals(fragment.getTag())) {
                return new C1053140dP3(fragment.getView(), fragment.getChildFragmentManager());
            }
        }
        return null;
    }

    @Override // X.InterfaceC1053130dP2
    public final ShortVideoRoomType LLJJIJI() {
        Lazy lazy = ServiceCache.LIZ;
        ServiceCache.LIZJ(ILiveSDKService.class, false);
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(C0CFB.class) != null && ((IMiddlewareBaseInteractService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(C0CFB.class)).getCurrentScene() == 10) {
            return ShortVideoRoomType.ACQUAINTANCE_PUBLIC;
        }
        return ShortVideoRoomType.NORMAL_ROOM;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        if (this.f) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, C0HJN.LIZ(this, getPackageName()));
        }
        super.finish();
        C1EWD.LIZJ(6, "LiveBroadcastActivityTag", Log.getStackTraceString(new Throwable("finish is running")));
    }

    public void X3() {
        Bundle extras;
        ServiceManager serviceManager;
        ILiveOuterService iLiveOuterService;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        C1301110jr0 c1301110jr0 = new C1301110jr0(this);
        this.e = c1301110jr0;
        Intent intent = c1301110jr0.LIZ.getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("extra_start_live_mode_intent", "");
            if ((extras.getBoolean("extra_start_live_with_new_stream_reuse", false) && Intrinsics.areEqual(string, "VIDEO")) || ((serviceManager = ServiceManager.get()) != null && (iLiveOuterService = (ILiveOuterService) serviceManager.getService(ILiveOuterService.class)) != null && Intrinsics.areEqual(iLiveOuterService.getLiveSettingValue("live_broadcast_single_page_from_shoot_enable", Boolean.FALSE), Boolean.TRUE) && extras.getBoolean("direct_enter_activity", false))) {
                C707760Ril.LIZIZ(c1301110jr0.LIZ);
                Window window = c1301110jr0.LIZ.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(0);
                }
                ALogger.i("LiveBroadcastFunctionBridge", "convertActivityToTranslucent");
                c1301110jr0.LIZIZ.postDelayed(c1301110jr0.LIZJ, 6000L);
            }
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C1301110jr0 c1301110jr0 = this.e;
        if (c1301110jr0 != null) {
            QmiHandler.removeCallbacksAndMessages2(c1301110jr0.LIZIZ, null);
        }
        this.g = null;
        super.onDestroy();
        C1EWD.LIZJ(6, "LiveBroadcastActivityTag", "onDestroy");
        Lazy lazy = ServiceCache.LIZ;
        ServiceCache.LIZJ(ILiveSDKService.class, true);
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService() != null) {
            ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService().getLiveGiftPlayControllerManager().release(hashCode());
            if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService().roomService() != null) {
                ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService().roomService().setStreamerRoom(null);
            }
        }
        if (this.h != null) {
            C1EWD.LIZJ(4, "LiveBroadcastActivityTag", "unregisterNpthCrashTag ");
            C944780aaH.LIZIZ();
            getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(this.h);
            this.h = null;
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26) {
            super.setRequestedOrientation(i);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && (getClass().getSimpleName().equals("LivePlayActivity") || getClass().getSimpleName().equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = i;
        }
        super.setRequestedOrientation(i);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            if (ABManager.getInstance().getBooleanValue(true, "live_anchor_page_restore_opt", 31744, false)) {
                bundle.putBoolean("live_anchor_page_restore_opt", true);
            }
            if (getIntent() != null && getIntent().getExtras() != null && getIntent().getExtras().containsKey("extra_start_live_room_ready_intent")) {
                bundle.putBoolean("extra_start_live_room_ready_intent", getIntent().getExtras().getBoolean("extra_start_live_room_ready_intent"));
            }
        }
        Lazy lazy = ServiceCache.LIZ;
        ServiceCache.LIZJ(ILiveSDKService.class, false);
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IBaseBroadcastService.class) != null) {
            ((IBaseBroadcastService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IBaseBroadcastService.class)).onSaveInstanceState(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        boolean zBooleanValue;
        String stringExtra;
        super.onNewIntent(intent);
        setIntent(intent);
        Bundle bundle = new Bundle();
        if (getIntent() != null && getIntent().getExtras() != null) {
            bundle = getIntent().getExtras();
        }
        Bundle arguments = this.d.getArguments();
        if (LiveOuterService.LLLLLLIL() != null) {
            zBooleanValue = ((Boolean) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_broadcast_single_page_from_shoot_enable", Boolean.FALSE)).booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue && bundle.getBoolean("direct_enter_activity", false)) {
            if (arguments != null) {
                Bundle bundle2 = arguments.getBundle(MiPushMessage.KEY_EXTRA);
                if (bundle2 != null) {
                    bundle2.putAll(bundle);
                    bundle = bundle2;
                }
                arguments.putBundle(MiPushMessage.KEY_EXTRA, bundle);
            }
        } else if (arguments != null) {
            arguments.putBundle(MiPushMessage.KEY_EXTRA, bundle);
        }
        this.d.setArguments(arguments);
        if (LiveOuterService.LLLLLLIL() != null && ((Boolean) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_broadcast_single_page_from_shoot_enable", Boolean.FALSE)).booleanValue()) {
            if (bundle.getBoolean("recreate_enable", false)) {
                ActivityResultCaller activityResultCaller = this.d;
                if (activityResultCaller instanceof InterfaceC1302800jtj) {
                    ((InterfaceC1302800jtj) activityResultCaller).fl();
                    return;
                } else {
                    if (!(activityResultCaller instanceof InterfaceC1302820jtl)) {
                        return;
                    }
                    ((InterfaceC1302820jtl) activityResultCaller).CJ();
                    return;
                }
            }
            if (LiveOuterService.LLLLLLIL() == null || !((Boolean) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_broadcast_update_source_params", Boolean.TRUE)).booleanValue() || (stringExtra = intent.getStringExtra("extra_live_source_params")) == null) {
                return;
            }
            ActivityResultCaller activityResultCaller2 = this.d;
            if (activityResultCaller2 instanceof InterfaceC1302800jtj) {
                ((InterfaceC1302800jtj) activityResultCaller2).LLLLIL(stringExtra);
            } else {
                if (!(activityResultCaller2 instanceof InterfaceC1302820jtl)) {
                    return;
                }
                ((InterfaceC1302820jtl) activityResultCaller2).LLLLIL(stringExtra);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.0jti] */
    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle bundleConsumeRestoredStateForKey;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (bundle != null) {
            C21634119eq.LIZ(bundle);
        }
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b453723", (String) null);
        super.onCreate(bundle);
        if (getSavedStateRegistry().LIZLLL && ABManager.getInstance().getBooleanValue(true, "live_anchor_page_restore_opt", 31744, false) && (bundleConsumeRestoredStateForKey = getSavedStateRegistry().consumeRestoredStateForKey("shell_frag_save_state")) != null) {
            boolean z = bundleConsumeRestoredStateForKey.getBoolean("fragment_save_state_not_in_liveStreaming", false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate: savedInstanceState BundlableSavedStateRegistry = ");
            sb.append(z);
            C1EWD.LIZJ(4, "LiveBroadcastActivityTag", StringBuilderCache.release(sb));
            if (z && getIntent() != null) {
                getIntent().putExtra("extra_start_live_optimization", true);
                getIntent().putExtra("extra_start_live_all_in_one", true);
                String string = bundleConsumeRestoredStateForKey.getString("extra_live_from_type");
                if (!TextUtils.isEmpty(string)) {
                    getIntent().putExtra("extra_live_from_type", string);
                }
                String string2 = bundleConsumeRestoredStateForKey.getString("extra_live_source_params");
                if (!TextUtils.isEmpty(string2)) {
                    getIntent().putExtra("extra_live_source_params", string2);
                }
                getIntent().putExtra("extra_live_restored", true);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onCreate: show preview fragment ");
                sb2.append(string);
                sb2.append(" ");
                sb2.append(string2);
                C1EWD.LIZJ(4, "LiveBroadcastActivityTag", StringBuilderCache.release(sb2));
            }
        }
        C1EWD.LIZJ(6, "LiveBroadcastActivityTag", "onCreate");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d21dc);
        if (getWindow() != null) {
            getWindow().setSoftInputMode(48);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
            try {
                if (((Boolean) LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_anchor_broadcast_adapt_status_bar", Boolean.TRUE)).booleanValue() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()) != null) {
                    if (((Integer) LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_new_live_stream_reuse_type", 0)).intValue() > 0 && bundle == null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        X3();
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        if (LiveOuterService.LLLLLLIL() != null && ((Boolean) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_broadcast_single_page_from_shoot_enable", Boolean.FALSE)).booleanValue() && getIntent() != null && getIntent().getExtras() != null && getIntent().getExtras().getBoolean("direct_enter_activity", false)) {
                            X3();
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv547", "neeada1stabar", "java/lang/Exception", ProfileManager.VERSION);
                C1EWD.LIZLLL("LiveBroadcastActivityTag", null, e);
            }
        }
        Bundle bundle2 = new Bundle();
        if (getIntent() != null) {
            bundle2 = getIntent().getExtras();
        }
        if (bundle != null) {
            if (bundle2 != null) {
                bundle2.putBoolean("extra_start_live_room_ready_intent", bundle.getBoolean("extra_start_live_room_ready_intent", false));
                if (bundle.getBoolean("extra_start_live_rebuild", false)) {
                    bundle2.putBoolean("extra_start_live_rebuild", true);
                }
                if (bundle.getString("is_daily_mode", "false").equals("true")) {
                    bundle2.putString("is_daily_mode", "true");
                }
                this.f = bundle2.getBoolean("extra_start_live_multi_process_restart", false);
            }
        } else if (bundle2 != null) {
            this.f = bundle2.getBoolean("extra_start_live_multi_process_restart", false);
        }
        View viewFindViewById = findViewById(R.id.hkp);
        if (viewFindViewById instanceof SurfaceOptimizeFrameLayout) {
            ((SurfaceOptimizeFrameLayout) viewFindViewById).setOutterControl(new C0B14());
        }
        C944780aaH.LIZJ(false);
        Lazy lazy = ServiceCache.LIZ;
        ServiceCache.LIZJ(ILiveSDKService.class, true);
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService() != null) {
            ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService().getLiveGiftPlayControllerManager().LIZIZ(hashCode(), this);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            Fragment fragmentCreateLiveBroadcastFragment = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService().createLiveBroadcastFragment(this.g, bundle2);
            this.d = fragmentCreateLiveBroadcastFragment;
            fragmentTransactionBeginTransaction.add(R.id.hkp, fragmentCreateLiveBroadcastFragment);
            fragmentTransactionBeginTransaction.commit();
        }
        if (ABManager.getInstance().getBooleanValue(true, "live_anchor_npth_tag_fix", 31744, true) && getIntent().getBooleanExtra("extra_start_live_all_in_one", false)) {
            C1EWD.LIZJ(4, "LiveBroadcastActivityTag", "registerNpthCrashTag ");
            C944780aaH.LIZ();
            this.h = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0jti
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
                    super.onFragmentViewDestroyed(fragmentManager, fragment);
                    if (fragment instanceof DialogFragment) {
                        if (C944780aaH.LIZJ) {
                            C944780aaH.LIZ.clear();
                            ApmAgent.removePerfTag("live_stream_scene", "streaming");
                        }
                        C1EWD.LIZJ(4, "LiveBroadcastActivityTag", "onFragmentViewCreated  streamEnded");
                    }
                }

                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle3) {
                    super.onFragmentViewCreated(fragmentManager, fragment, view, bundle3);
                    if (fragment instanceof DialogFragment) {
                        C944780aaH.LIZJ(false);
                        C1EWD.LIZJ(4, "LiveBroadcastActivityTag", "onFragmentViewCreated  startStream");
                    }
                }
            };
            getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.h, false);
        }
    }
}
