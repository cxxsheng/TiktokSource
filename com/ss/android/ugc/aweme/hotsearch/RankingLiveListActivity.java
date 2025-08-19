package com.ss.android.ugc.aweme.hotsearch;

import X.AbstractC945640abf;
import X.C0W3X;
import X.C0W3Y;
import X.C0WHO;
import X.C1261510ip8;
import X.C1261570ipE;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RankingLiveListActivity extends AmeSSActivity {
    public ILiveService a;
    public final C0W3X b;

    public RankingLiveListActivity() {
        C0W3X c0w3x = (C0W3X) SettingsManager.getInstance().getValueSafely("live_overall_rank_config", C0W3X.class, C0W3Y.LIZ);
        this.b = c0w3x == null ? new C0W3X("") : c0w3x;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot1.RankingLiveListActivity", "com_ss_android_ugc_aweme_hotsearch_RankingLiveListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.hot1.RankingLiveListActivity", "com_ss_android_ugc_aweme_hotsearch_RankingLiveListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        String str;
        final Disposable disposableSubscribe;
        String name = RankingLiveListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null) {
            ALog.e("RankingLiveListActivity", "LiveService is null, TTLiveSDK may not initialize");
            finish();
            return;
        }
        this.a = liveService;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0103);
        boolean z = false;
        if (getIntent().getIntExtra("enter_animation", 0) == 1) {
            i = 4;
        } else {
            i = 0;
        }
        C0WHO.LIZIZ(this, i);
        String strLIZ = this.b.LIZ();
        if (strLIZ == null) {
            str = "";
        } else {
            str = strLIZ;
        }
        if (str.length() == 0) {
            z = true;
        }
        ILiveService iLiveService = null;
        if (z) {
            ALog.w("RankingLiveListActivity", "overall_rank_lynx_enable is true, but schema is empty");
        } else {
            ILiveService iLiveService2 = this.a;
            if (iLiveService2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("service");
                iLiveService2 = null;
            }
            Observable<Unit> observableAddExternalJsBridgeFactory = iLiveService2.addExternalJsBridgeFactory("", new AbstractC945640abf() { // from class: X.0aCm
                {
                    this.LIZ = true;
                }

                @Override // X.AbstractC945640abf
                public final Map<String, BaseStatefulMethod.Provider> LIZ() {
                    C930190aCk.a.getClass();
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("overallRankListTracker", C930190aCk.b));
                }
            });
            if (observableAddExternalJsBridgeFactory != null) {
                disposableSubscribe = observableAddExternalJsBridgeFactory.subscribe();
            } else {
                disposableSubscribe = null;
            }
            getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03Vv
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    Disposable disposable = disposableSubscribe;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                }
            });
            ILiveService iLiveService3 = this.a;
            if (iLiveService3 != null) {
                iLiveService = iLiveService3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("service");
            }
            Fragment liveLynxFragment = iLiveService.getLiveLynxFragment(this, strLIZ);
            if (liveLynxFragment != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.hkp, liveLynxFragment);
                fragmentTransactionBeginTransaction.commit();
                return;
            }
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RankingLiveListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
