package com.ss.android.ugc.aweme.live.game;

import X.ActivityC1302960jtz;
import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC819210Vy8;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes13.dex */
public final class LiveBgMirrorActivity extends ActivityC1302960jtz {
    public InterfaceC819210Vy8 d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(757));

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        InterfaceC819210Vy8 interfaceC819210Vy8 = this.d;
        if (interfaceC819210Vy8 != null) {
            Intrinsics.checkNotNull(interfaceC819210Vy8);
            interfaceC819210Vy8.finish();
        }
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        InterfaceC819210Vy8 interfaceC819210Vy8 = this.d;
        Intrinsics.checkNotNull(interfaceC819210Vy8);
        if (!interfaceC819210Vy8.onBackPressed()) {
            super.onBackPressed();
        }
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

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.gam.LiveBgMirrorActivity", "com_ss_android_ugc_aweme_live_game_LiveBgMirrorActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.gam.LiveBgMirrorActivity", "com_ss_android_ugc_aweme_live_game_LiveBgMirrorActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        InterfaceC819210Vy8 interfaceC819210Vy8CreateLiveBgBroadcastFragment;
        String string;
        String name = LiveBgMirrorActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d21dd);
        Bundle extras = getIntent().getExtras();
        if (extras != null && (string = extras.getString("is_all_in_one_mode", "")) != null && string.equals(ProfileManager.VERSION)) {
            ALogger.i("StartLiveAllInOne", "mark ve camera preOpen false.");
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
            if (iExternalService != null) {
                iExternalService.asyncServiceWithOutPanel("ScanQRCodeActivityV2#null", new SimpleServiceLoadCallback() { // from class: X.0Jd1
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        IAbilityService iAbilityServiceAbilityService;
                        Intrinsics.checkNotNullParameter(service, "service");
                        IExternalService iExternalService2 = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
                        if (iExternalService2 != null && (iAbilityServiceAbilityService = iExternalService2.abilityService()) != null) {
                            iAbilityServiceAbilityService.cameraMarkPreOpenRoutineOver();
                        }
                    }
                });
            }
        }
        if (getWindow() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(R.id.jjo, (Fragment) this.e.getValue(), "LiveBgMirrorActivity");
        fragmentTransactionBeginTransaction.commit();
        ILiveService serviceWithoutInit = Live.getServiceWithoutInit();
        Bundle bundle2 = new Bundle();
        bundle2.putString("ttlive_bg_fragment_type", "mirror");
        if (serviceWithoutInit != null) {
            interfaceC819210Vy8CreateLiveBgBroadcastFragment = serviceWithoutInit.createLiveBgBroadcastFragment(bundle2);
        } else {
            interfaceC819210Vy8CreateLiveBgBroadcastFragment = null;
        }
        this.d = interfaceC819210Vy8CreateLiveBgBroadcastFragment;
        FragmentTransaction fragmentTransactionBeginTransaction2 = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "beginTransaction(...)");
        Object obj = this.d;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        fragmentTransactionBeginTransaction2.add(R.id.hkp, (Fragment) obj);
        fragmentTransactionBeginTransaction2.commit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LiveBgMirrorActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
