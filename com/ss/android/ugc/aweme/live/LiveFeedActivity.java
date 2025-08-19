package com.ss.android.ugc.aweme.live;

import X.ActivityC1302960jtz;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1ENK;
import X.C2249061Cth;
import X.C937420aOP;
import X.InterfaceC1489005lV;
import X.InterfaceC817150Vuo;
import X.InterfaceC819180Vy5;
import Y.ARunnableS355S0100000_19;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class LiveFeedActivity extends ActivityC1302960jtz implements InterfaceC1489005lV, C1ENK {
    public static final /* synthetic */ int f = 0;
    public TextTitleBar d;
    public DmtLoadingLayout e;

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTranslucent(this);
    }

    @Override // X.C1ENK
    public final void LJJLIIIIJ() {
        this.e.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (isTaskRoot()) {
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJI(this, "aweme://main");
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.LiveFeedActivity", "com_ss_android_ugc_aweme_live_LiveFeedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.LiveFeedActivity", "com_ss_android_ugc_aweme_live_LiveFeedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C1ENK
    public final void y(String str) {
        TextTitleBar textTitleBar = this.d;
        if (textTitleBar != null) {
            textTitleBar.setTitle(str);
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Lazy lazy = ServiceCache.LIZ;
        if (!((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).isLiveValid()) {
            CrashlyticsWrapper.log(6, "LiveFeedActivity", "livesdk not Initialized !!");
            super.finish();
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d21df);
        DmtLoadingLayout dmtLoadingLayout = (DmtLoadingLayout) findViewById(R.id.f_y_res_0x7f0a2cfd);
        this.e = dmtLoadingLayout;
        dmtLoadingLayout.setUseScreenHeight(getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        this.e.setVisibility(0);
        TextTitleBar textTitleBar = (TextTitleBar) findViewById(R.id.o9g);
        this.d = textTitleBar;
        textTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0Vy4
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.finish();
            }
        });
        getWindow().setSoftInputMode(48);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Fragment fragmentCreateLiveFeedFragment = ((InterfaceC819180Vy5) C937420aOP.LIZIZ(InterfaceC819180Vy5.class)).createLiveFeedFragment();
        if (fragmentCreateLiveFeedFragment == null) {
            CrashlyticsWrapper.log(6, "LiveFeedActivity", "feedFragment is null !!");
            super.finish();
        } else {
            fragmentTransactionBeginTransaction.add(R.id.hkp, fragmentCreateLiveFeedFragment);
            fragmentTransactionBeginTransaction.commit();
            TimonTransmit.android_app_Activity_runOnUiThread(this, new ARunnableS355S0100000_19(this, 17));
            new GenericLifecycleObserver(this) { // from class: X.0BE7
                public long a;
                public long b;

                {
                    this.getLifecycle().addObserver(this);
                }

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    int i = C277460AnN.LIZ[event.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                lifecycleOwner.getLifecycle().removeObserver(this);
                                return;
                            }
                            return;
                        } else {
                            this.b = SystemClock.elapsedRealtime();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from_merge", "live_merge");
                            eventMapBuilderNewBuilder.appendParam("duration", this.b - this.a);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_feed_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.LiveFeedActivity", "com.ss.android.ugc.aweme.live.LiveFeedActivity$LifecycleLog", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "0");
                            return;
                        }
                    }
                    this.a = SystemClock.elapsedRealtime();
                }
            };
        }
    }

    public static void X3(Context context, Map<String, String> map) {
        Intent intent = new Intent(context, (Class<?>) LiveFeedActivity.class);
        if (map != null) {
            for (String str : map.keySet()) {
                intent.putExtra(str, map.get(str));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
