package com.ss.android.ugc.aweme.share.ui;

import X.C0HQ8;
import X.C0LF9;
import X.C0LFC;
import X.C0LFF;
import X.C0LGZ;
import X.C0LHJ;
import X.C0LHN;
import X.C0LHO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C537720KwB;
import X.C544140LFp;
import X.InterfaceC1843430xxi;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.ViewOffsetBehavior;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareSDKFrom;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity;
import com.ss.android.ugc.aweme.share.ui.SystemShareNewActivity;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SystemShareNewActivity extends OpenPlatformShareRealActivity implements InterfaceC1843430xxi {
    public ShareDataWrapService k;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12336m;
    public boolean n;
    public C0LHJ o;
    public SmartImageView p;
    public RecyclerView q;
    public DmtTextView r;
    public final boolean l = C0LHO.LIZ();
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(413));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12337t = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(412));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(414));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 305));

    @Override // X.InterfaceC1843430xxi
    public final String Y1() {
        return ((C0LHN) this.u.getValue()).LJIIIIZZ;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ALog.d("OpenPlatform_SHARE_SystemShareNewActivity", "onAttachedToWindow");
    }

    @Override // X.InterfaceC1843430xxi
    public final void x3() {
        C0LHO.LJIIJ("takewords");
        a4("message");
    }

    @Override // X.InterfaceC1843430xxi
    public final void LJLIL() {
        ((ShareCallbackMob) this.v.getValue()).LIZ(ShareCallbackMob.ShareResult.PUBLISH_SUCCESS, 20000, 20000, null, false, 1);
    }

    @Override // X.InterfaceC1843430xxi
    public final void U0() {
        getStatusView().setBackgroundResource(R.color.transparent);
        getStatusView().setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        ((SharePipeline) this.s.getValue()).LJ(this, getShareData());
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.n && !this.f12336m) {
            Z3();
        }
    }

    @Override // com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.InterfaceC1843430xxi
    public final void R1() {
        C0LHN c0lhn = new C0LHN(new Bundle());
        c0lhn.LIZIZ = "";
        c0lhn.LIZ = new C544140LFp();
        new ShareCallbackMob(c0lhn, getShareLaunchTime(), getShareLaunchTime(), this.l).LIZ(ShareCallbackMob.ShareResult.PUBLISHING_FAILED, 20001, 20001, null, false, 1);
    }

    public final void Z3() {
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && !iIMService.isImReduction()) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            C0LHJ c0lhj = this.o;
            if (c0lhj == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imSystemShareFragment");
                c0lhj = null;
            }
            fragmentTransactionBeginTransaction.add(R.id.i73, c0lhj);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.f12336m = true;
            this.n = false;
            return;
        }
        U0();
    }

    @Override // com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.ui.SystemShareNewActivity", "com_ss_android_ugc_aweme_share_ui_SystemShareNewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sha.ui.SystemShareNewActivity", "com_ss_android_ugc_aweme_share_ui_SystemShareNewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1843430xxi
    public final void w() {
        C0LHO.LJIIJ("share");
        a4("message");
        ((ShareCallbackMob) this.v.getValue()).LIZLLL(ShareCallbackMob.TerminalPage.IM);
        ((ShareCallbackMob) this.v.getValue()).LIZJ();
    }

    @Override // X.InterfaceC1843430xxi
    public final void D0() {
        a4("search");
        View viewFindViewById = findViewById(R.id.px);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        final CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        if (behavior instanceof AppBarLayout.Behavior) {
            final int i = -viewFindViewById.getMeasuredHeight();
            final int topAndBottomOffset = ((ViewOffsetBehavior) behavior).getTopAndBottomOffset();
            float f = topAndBottomOffset / i;
            long j = (long) (300 * (1.0f - f));
            if (j <= 0) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 1.0f);
            valueAnimatorOfFloat.setDuration(j);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0LHI
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    int iFloatValue = (int) (((Float) animatedValue).floatValue() * i);
                    if (topAndBottomOffset != iFloatValue) {
                        ((ViewOffsetBehavior) behavior).setTopAndBottomOffset(iFloatValue);
                    }
                }
            });
            valueAnimatorOfFloat.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity
    public final void Y3() throws Throwable {
        getStatusView().setBackgroundResource(R.color.BGPrimary);
        Intent intent = getIntent();
        if (intent != null) {
            intent.putExtra("open_share_sdk_from", ShareSDKFrom.OPEN_SYSTEM_IM.getType());
        }
        getShareData();
        ((SharePipeline) this.s.getValue()).LIZLLL((C0LGZ) this.f12337t.getValue());
        ((SharePipeline) this.s.getValue()).LIZLLL(new C0LGZ() { // from class: X.0LGs
            @Override // X.C0LGZ, X.InterfaceC544500LGz
            public final void LJI(final C0LFF shareData) {
                Intrinsics.checkNotNullParameter(shareData, "shareData");
                final SystemShareNewActivity systemShareNewActivity = this.LIZ;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0LHF
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:32:0x015e  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x0172  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x01c4  */
                    /* JADX WARN: Removed duplicated region for block: B:49:0x01d7  */
                    /* JADX WARN: Type inference failed for: r0v81, types: [T, java.lang.String] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() throws java.lang.Throwable {
                        /*
                            Method dump skipped, instructions count: 548
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0LHF.run():void");
                    }
                });
            }

            @Override // X.C0LGZ, X.InterfaceC544500LGz
            public final void LJII(C0LFF shareData) {
                Intrinsics.checkNotNullParameter(shareData, "shareData");
                this.LIZ.finish();
            }

            @Override // X.C0LGZ, X.InterfaceC544500LGz
            public final void LJIIIIZZ(C0LFF shareData) {
                Intrinsics.checkNotNullParameter(shareData, "shareData");
                this.LIZ.getStatusView().showLoading();
            }

            @Override // X.C0LGZ, X.InterfaceC544500LGz
            public final void LJ(Activity activity, OpenShareResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                try {
                    this.LIZ.finish();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ui.SystemShareNewActivity$checkoutShareState$1", "onShareResult", "java/lang/Exception", ProfileManager.VERSION);
                    C535900KtF.LIZLLL("OpenPlatform_SHARE_SystemShareNewActivity", e);
                }
            }
        });
        this.e.add(((SharePipeline) this.s.getValue()).LJIIJJI(this, getShareData(), false, new ALambdaS896S0100000_12(this, 802)));
        this.c = "friends";
    }

    @Override // X.InterfaceC1843430xxi
    public final void LJZL() {
        C0LHJ c0lhj;
        long length;
        C0LFF shareData = getShareData();
        ArrayList arrayList = new ArrayList();
        shareData.LJ().size();
        Iterator<T> it = shareData.LJ().iterator();
        while (true) {
            c0lhj = null;
            if (!it.hasNext()) {
                break;
            }
            C0LF9 c0lf9 = (C0LF9) it.next();
            if (Intrinsics.areEqual(c0lf9.LIZIZ, UGCMonitor.TYPE_VIDEO) && c0lf9.LJ != null) {
                C0LHJ c0lhj2 = this.o;
                if (c0lhj2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imSystemShareFragment");
                } else {
                    c0lhj = c0lhj2;
                }
                C0LFC c0lfc = c0lf9.LJ;
                Intrinsics.checkNotNull(c0lfc);
                long j = c0lfc.LIZJ;
                File file = new File(c0lf9.LIZJ);
                if (file.isDirectory()) {
                    length = C0HQ8.LJIIL(file);
                } else if (file.exists() && file.isFile()) {
                    length = file.length();
                } else {
                    length = -1;
                }
                if (c0lhj.uV(j, length)) {
                }
            }
            arrayList.add(new Pair(C537720KwB.LIZIZ(c0lf9.LIZJ).toString(), Boolean.valueOf(Intrinsics.areEqual(c0lf9.LIZIZ, UGCMonitor.TYPE_VIDEO))));
        }
        if (!arrayList.isEmpty()) {
            C0LHJ c0lhj3 = this.o;
            if (c0lhj3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imSystemShareFragment");
            } else {
                c0lhj = c0lhj3;
            }
            c0lhj.vV(arrayList);
        }
    }

    public static void a4(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("system_share_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.ui.SystemShareNewActivity", "com.ss.android.ugc.aweme.share.ui.SystemShareNewActivity", "logSystemSharePanelClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = SystemShareNewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        ALog.d("OpenPlatform_SHARE_SystemShareNewActivity", "onCreate");
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.__res_0x7f06011f);
        }
        super.onCreate(bundle);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f06011f);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            ALog.d("OpenPlatform_SHARE_SystemShareNewActivity", "onWindowFocusChanged");
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
        ALog.d("OpenPlatform_SHARE_SystemShareNewActivity", "onWindowFocusChanged");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SystemShareNewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
