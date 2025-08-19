package com.ss.android.ugc.aweme.live;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1EWD;
import X.C819710Vyw;
import X.C912940Zkv;
import X.InterfaceC1489005lV;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LiveTransparentActivity extends AmeActivity implements InterfaceC1489005lV {
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    public final void Z3() {
        C1EWD.LIZJ(4, "LiveTransparentActivity", "goShortVideoPage");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, ToolUtils.getLaunchIntentForPackage(this, getPackageName()));
        a4("0");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.LiveTransparentActivity", "com_ss_android_ugc_aweme_live_LiveTransparentActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.LiveTransparentActivity", "com_ss_android_ugc_aweme_live_LiveTransparentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(Bundle bundle) {
        try {
            C1EWD.LIZJ(4, "LiveTransparentActivity", "goLivePageAfterInitLive");
            LiveOuterService.LLLLLLIL().LJJIJLIJ();
            C819710Vyw.LIZ.LIZ();
            Lazy lazy = ServiceCache.LIZ;
            ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
            if (liveService != null) {
                Y3(liveService, bundle);
            } else {
                Z3();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.LiveTransparentActivity", "goLivePageAfterInitLive", "java/lang/Exception", ProfileManager.VERSION);
            C1EWD.LIZLLL("LiveTransparentActivity", "goLivePageAfterInitLive", e);
            Z3();
        }
    }

    public final void a4(String str) {
        String string;
        Bundle extras = getIntent().getExtras();
        String str2 = "";
        if (extras != null && (string = extras.getString("extra_crash_recover_crash_type", "")) != null) {
            str2 = string;
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("recover_crash_type", str2), TuplesKt.to("recover_type", str));
        C912940Zkv.LIZ.getClass();
        ILiveService iLiveServiceLIZIZ = C912940Zkv.LIZIZ();
        if (iLiveServiceLIZIZ != null) {
            iLiveServiceLIZIZ.sendLog("livesdk_recover_when_crash_end", mapMutableMapOf, new Object[0]);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = LiveTransparentActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(0);
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.getInt("extra_crash_class_type", 0) == 1) {
            try {
                C1EWD.LIZJ(4, "LiveTransparentActivity", "handleLiveBusiness");
                Lazy lazy = ServiceCache.LIZ;
                ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
                if (liveService != null) {
                    Y3(liveService, extras);
                } else {
                    X3(extras);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.LiveTransparentActivity", "handleLiveBusiness", "java/lang/Exception", ProfileManager.VERSION);
                Z3();
            }
        } else {
            Z3();
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LiveTransparentActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void Y3(ILiveService iLiveService, Bundle bundle) {
        C1EWD.LIZJ(4, "LiveTransparentActivity", "goLiveRoomPage");
        String string = bundle.getString("extra_crash_recover_room_id", "");
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            String string2 = bundle.getString("extra_crash_recover_enter_from_merge", "");
            String string3 = bundle.getString("extra_crash_recover_enter_from_method", "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://webcast_room?room_id=");
            sb.append(string);
            sb.append("&enter_from_merge=");
            sb.append(string2);
            sb.append("&enter_method=");
            sb.append(string3);
            Uri uri = Uri.parse(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("goLiveRoomPage uri :");
            sb2.append(uri);
            C1EWD.LIZJ(4, "LiveTransparentActivity", StringBuilderCache.release(sb2));
            iLiveService.handleSchema(this, uri);
            a4(ProfileManager.VERSION);
            return;
        }
        Z3();
    }
}
