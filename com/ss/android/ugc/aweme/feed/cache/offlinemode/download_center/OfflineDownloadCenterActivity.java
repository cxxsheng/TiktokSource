package com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1318804z9;
import X.C1499605nD;
import X.C1500005nH;
import X.C1500905nQ;
import X.C1501005nR;
import X.C1510205ov;
import X.C1510505oy;
import X.RunnableC1503705ns;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS390S0100000_2;
import Y.AContinuationS658S0100000_2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadedFragment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes23.dex */
public final class OfflineDownloadCenterActivity extends AmeSSActivity {
    public String a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 229));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 234));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 230));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 233));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(117));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 231));
    public long h;

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.Transparent);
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

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    public final void Y3() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已使用");
        sb.append(C1500005nH.LIZ(this.h));
        sb.append(" / 可用空间");
        sb.append(C1500005nH.LIZ(((Number) this.f.getValue()).longValue()));
        ((TextView) value).setText(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        Iterator<Aweme> it = OfflineActiveDownloadManager.LJIJ.iterator();
        while (it.hasNext()) {
            Aweme next = it.next();
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            Intrinsics.checkNotNull(next);
            OfflineActiveDownloadManager.LJJIIJ(offlineActiveDownloadManager, next, false, false, 6);
            OfflineActiveDownloadManager.LJJIIJZLJL(next, false);
        }
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.of.dow3.OfflineDownloadCenterActivity", "com_ss_android_ugc_aweme_feed_cache_offlinemode_download_center_OfflineDownloadCenterActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.ca.of.dow3.OfflineDownloadCenterActivity", "com_ss_android_ugc_aweme_feed_cache_offlinemode_download_center_OfflineDownloadCenterActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDownloadStateEvent(C1510505oy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == 5) {
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            this.h += OfflineActiveDownloadManager.LJIILIIL(event.LIZ);
            Y3();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNetStateChangeEvent(C1510205ov event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i != -1 && i != 1) {
            if (i == 0) {
                ((C1501005nR) this.g.getValue()).a.setValue(2);
                return;
            }
            return;
        }
        ((C1501005nR) this.g.getValue()).a.setValue(4);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDownloadStateChanged(C1500905nQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == 2) {
            ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(this, 232);
            boolean z = C1499605nD.LIZ;
            if (C1499605nD.LIZ) {
                Task.callInBackground(new ACallableS390S0100000_2((Function0) aLambdaS833S0100000_2, 2)).continueWith(new AContinuationS658S0100000_2(this, 2), Task.UI_THREAD_EXECUTOR);
            } else {
                Task.call(new ACallableS390S0100000_2((Function0) aLambdaS833S0100000_2, 2)).continueWith(new AContinuationS658S0100000_2(this, 3), Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        String name = OfflineDownloadCenterActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0961);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        String stringExtra = getIntent().getStringExtra("enter_from");
        if (stringExtra == null) {
            stringExtra = getIntent().getStringExtra("enter_method");
        }
        this.a = stringExtra;
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value, new ACListenerS40S0100000_2(this, 2053));
        ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(this, 235);
        boolean z = C1499605nD.LIZ;
        if (z) {
            Task.callInBackground(new ACallableS390S0100000_2((Function0) aLambdaS833S0100000_2, 2)).continueWith(new AContinuationS658S0100000_2(this, 8), Task.UI_THREAD_EXECUTOR);
        } else {
            Task.call(new ACallableS390S0100000_2((Function0) aLambdaS833S0100000_2, 2)).continueWith(new AContinuationS658S0100000_2(this, 9), Task.UI_THREAD_EXECUTOR);
        }
        ((C1501005nR) this.g.getValue()).b.observe(this, new C1318804z9(new ALambdaS886S0100000_2(this, 212)));
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        int i = OfflineActiveDownloadManager.LJIILLIIL;
        if (i > 0) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("个失效视频已删除");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, StringBuilderCache.release(sb), null, null, 0, false, null, false, 252, null);
            OfflineActiveDownloadManager.LJIILLIIL = 0;
            Schedulers.io().scheduleDirect(new RunnableC1503705ns(0));
        }
        Intent intent = getIntent();
        if (intent == null || (bundle2 = intent.getExtras()) == null) {
            bundle2 = new Bundle();
        }
        if (getSupportFragmentManager().findFragmentById(R.id.c0d) == null) {
            DownloadedFragment downloadedFragment = new DownloadedFragment();
            downloadedFragment.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.c0d, downloadedFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        OfflineActiveDownloadManager.LJJIJIIJIL();
        final String str = this.a;
        if (str != null) {
            if (z) {
                Task.callInBackground(new Callable() { // from class: X.05nb
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        OfflineReportEvent.LJIILJJIL(str);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                OfflineReportEvent.LJIILJJIL(str);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OfflineDownloadCenterActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
