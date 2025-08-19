package com.ss.android.ugc.aweme.live;

import X.ActivityC1302960jtz;
import X.C04ZY;
import X.C0B14;
import X.C0CFB;
import X.C1053140dP3;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1EWD;
import X.C21634119eq;
import X.InterfaceC1053130dP2;
import X.InterfaceC1489005lV;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.livesdkapi.service.IBaseBroadcastService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.live.ui.SurfaceOptimizeFrameLayout;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LiveSubBroadcastActivity extends ActivityC1302960jtz implements InterfaceC1489005lV, InterfaceC1053130dP2 {
    public final String d = "LiveSubBroadcastActivity";
    public final String e = "LiveMultiCameraType";
    public Fragment f;

    @Override // X.InterfaceC1053130dP2
    public final boolean isAnchor() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        C1EWD.LIZJ(6, this.d, Log.getStackTraceString(new Throwable("finish is running")));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ActivityResultCaller activityResultCaller = this.f;
        if (activityResultCaller instanceof C04ZY) {
            Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.view.IBackPress");
            if (((C04ZY) activityResultCaller).onBackPressed()) {
                return;
            }
        }
        C1EWD.LIZJ(6, this.d, "onBackPressed");
        super.onBackPressed();
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Npth.removeTag(this.e);
        C1EWD.LIZJ(6, this.d, "onDestroy");
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.InterfaceC1053130dP2
    public final ShortVideoRoomType LLJJIJI() {
        Lazy lazy = ServiceCache.LIZ;
        IMiddlewareBaseInteractService iMiddlewareBaseInteractService = (IMiddlewareBaseInteractService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(C0CFB.class);
        if (iMiddlewareBaseInteractService != null && iMiddlewareBaseInteractService.getCurrentScene() == 10) {
            return ShortVideoRoomType.ACQUAINTANCE_PUBLIC;
        }
        return ShortVideoRoomType.NORMAL_ROOM;
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv723", "com_ss_android_ugc_aweme_live_LiveSubBroadcastActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.liv723", "com_ss_android_ugc_aweme_live_LiveSubBroadcastActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1053130dP2
    public final C1053140dP3 K() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (Intrinsics.areEqual("AbsInteractionFragment", fragment.getTag())) {
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                View view = fragment.getView();
                Intrinsics.checkNotNull(view);
                return new C1053140dP3(view, childFragmentManager);
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Bundle arguments;
        super.onNewIntent(intent);
        setIntent(intent);
        Bundle bundle = new Bundle();
        if (getIntent() != null) {
            bundle = getIntent().getExtras();
        }
        Fragment fragment = this.f;
        if (fragment != null) {
            arguments = fragment.getArguments();
            if (arguments != null) {
                arguments.putBundle(MiPushMessage.KEY_EXTRA, bundle);
            }
        } else {
            arguments = null;
        }
        Fragment fragment2 = this.f;
        if (fragment2 != null) {
            fragment2.setArguments(arguments);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        Lazy lazy = ServiceCache.LIZ;
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IBaseBroadcastService.class) != null) {
            IService service = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IBaseBroadcastService.class);
            Intrinsics.checkNotNull(service);
            ((IBaseBroadcastService) service).onSaveInstanceState(outState);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26) {
            super.setRequestedOrientation(i);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && ("LiveSubBroadcastActivity".equals("LivePlayActivity") || "LiveSubBroadcastActivity".equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = i;
        }
        super.setRequestedOrientation(i);
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = LiveSubBroadcastActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (bundle != null) {
            C21634119eq.LIZ(bundle);
        }
        super.onCreate(bundle);
        C1EWD.LIZJ(6, this.d, "onCreate");
        Npth.addTags(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(this.e, "SubDevice")));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d21e5);
        if (getWindow() != null) {
            getWindow().setSoftInputMode(48);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
            try {
                Object objLIZ = LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_anchor_broadcast_adapt_status_bar", Boolean.TRUE);
                Intrinsics.checkNotNullExpressionValue(objLIZ, "getLiveSettingValue(...)");
                if (((Boolean) objLIZ).booleanValue() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv723", "neeada1stabar", "java/lang/Exception", ProfileManager.VERSION);
                C1EWD.LIZLLL(this.d, null, e);
            }
        }
        Bundle bundle2 = new Bundle();
        if (getIntent() != null) {
            bundle2 = getIntent().getExtras();
        }
        View viewFindViewById = findViewById(R.id.hkp);
        if (viewFindViewById instanceof SurfaceOptimizeFrameLayout) {
            ((SurfaceOptimizeFrameLayout) viewFindViewById).setOutterControl(new C0B14());
        }
        Lazy lazy = ServiceCache.LIZ;
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService() != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
            Intrinsics.checkNotNull(liveService);
            Fragment fragmentCreateLiveSubBroadcastFragment = liveService.createLiveSubBroadcastFragment(null, bundle2);
            this.f = fragmentCreateLiveSubBroadcastFragment;
            Intrinsics.checkNotNull(fragmentCreateLiveSubBroadcastFragment);
            fragmentTransactionBeginTransaction.add(R.id.hkp, fragmentCreateLiveSubBroadcastFragment);
            fragmentTransactionBeginTransaction.commit();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LiveSubBroadcastActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
