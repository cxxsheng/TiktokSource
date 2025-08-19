package com.ss.android.ugc.aweme.shortvideo.ui.scan;

import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0QLV;
import X.C0R12;
import X.C0RK6;
import X.C0RZH;
import X.C1180380giH;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C18C5;
import X.C1G59;
import X.C2274461DtZ;
import X.InterfaceC1017790cU2;
import X.InterfaceC1670600tSx;
import X.InterfaceC2274211DtA;
import X.InterfaceC2274241DtD;
import X.InterfaceC2274321DtL;
import X.InterfaceC2274331DtM;
import X.InterfaceC2274341DtN;
import X.InterfaceC2274351DtO;
import X.InterfaceC2274361DtP;
import X.InterfaceC2274371DtQ;
import X.InterfaceC2274381DtR;
import X.InterfaceC2274391DtS;
import X.InterfaceC2274401DtT;
import X.InterfaceC2274411DtU;
import X.InterfaceC2274421DtV;
import X.InterfaceC2274431DtW;
import X.InterfaceC687550QrG;
import X.InterfaceC694480R5v;
import X.InterfaceC694490R5w;
import Y.AObjectS110S0000000_16;
import Y.AObjectS526S0100000_49;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;

/* loaded from: classes46.dex */
public class ScanNewActivity extends C0RZH implements C0GX3, InterfaceC1670600tSx, InterfaceC694490R5w, InterfaceC2274241DtD, C0QLV {
    public static final /* synthetic */ int o = 0;
    public ActivityCallbackRegisterLogicComponent k;
    public ScanLogicCallbackComponent l;

    /* renamed from: m, reason: collision with root package name */
    public C1180380giH f12624m;
    public VideoScanScene n;

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final boolean isRegisterEventBus() {
        return false;
    }

    @Override // X.InterfaceC694490R5w
    /* renamed from: getActivityDelegate */
    public final InterfaceC2274241DtD mo975getActivityDelegate() {
        return this.k;
    }

    @Override // X.InterfaceC694490R5w
    /* renamed from: getLogicDelegate */
    public final InterfaceC694480R5v mo976getLogicDelegate() {
        return this.l;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // X.C0RZH, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        this.k.finish(this);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        this.l.Mi();
    }

    @Override // X.C0QLV
    public final InterfaceC1017790cU2 getInflater() {
        if (this.f12624m == null) {
            C2274461DtZ.LIZ(this, new AObjectS526S0100000_49(this, 6));
        }
        return this.f12624m;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.uikit_transparent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        this.k.onBackPressed(this);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final void setStatusBarColor() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 0, Integer.MIN_VALUE);
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        this.k.onEnterAnimationComplete(this);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C0RZH, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        VideoScanScene videoScanScene = this.n;
        if (videoScanScene != null && videoScanScene.LLJJJ() != null) {
            InterfaceC687550QrG interfaceC687550QrGLLJJJ = this.n.LLJJJ();
            C0RK6 c0rk6 = C0RK6.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ScanNewActivity on Destroy cameraApiComponent is");
            sb.append(interfaceC687550QrGLLJJJ);
            C1G59.LJIJ(c0rk6, StringBuilderCache.release(sb));
            if (interfaceC687550QrGLLJJJ != null) {
                C1G59.LJIJ(c0rk6, "ScanNewActivity on Destroy cameraApiComponent is not null");
                interfaceC687550QrGLLJJJ.l0().release();
                interfaceC687550QrGLLJJJ.Of1().onDestroy();
            }
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", new AObjectS110S0000000_16(17));
        perfStepMonitor.path("creative_tools_pref_path_effect_record_first_frame", new AObjectS110S0000000_16(18));
        perfStepMonitor.path("creative_tools_pref_path_music_record_first_frame", new AObjectS110S0000000_16(19));
        super.onResume();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", new AObjectS110S0000000_16(14));
        perfStepMonitor.path("creative_tools_pref_path_effect_record_first_frame", new AObjectS110S0000000_16(15));
        perfStepMonitor.path("creative_tools_pref_path_music_record_first_frame", new AObjectS110S0000000_16(16));
        super.onStart();
    }

    @Override // X.C0RZH, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.sca.sca37", "com_ss_android_ugc_aweme_shortvideo_ui_scan_ScanNewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.sca.sca37", "com_ss_android_ugc_aweme_shortvideo_ui_scan_ScanNewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0R12
    public final void finish(C0R12 c0r12) {
        super.finish();
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 c0gr3) {
        this.l.LJJIJIIJIL(c0gr3);
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 c0gr3) {
        this.l.LJJLIL(c0gr3);
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 c0gr3) {
        this.l.LJL(c0gr3);
    }

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 c0gr4) {
        this.l.LLIIZ(c0gr4);
    }

    @Override // X.C0GX3
    public final void X(C0GR4 c0gr4) {
        this.l.X(c0gr4);
    }

    @Override // X.InterfaceC2274421DtV
    public final boolean onBackPressed(InterfaceC2274421DtV interfaceC2274421DtV) {
        super.onBackPressed();
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.k.onConfigurationChanged(configuration, this);
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        C18C5.LIZ = false;
        super.onRestoreInstanceState(bundle);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        this.k.onTrimMemory(i, this);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        this.l.Di(z);
    }

    @Override // X.InterfaceC2274411DtU
    public final void onEnterAnimationComplete(InterfaceC2274411DtU interfaceC2274411DtU) {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        super.onEnterAnimationComplete();
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.k.onTouchEvent(motionEvent, this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return this.k.dispatchTouchEvent(motionEvent, this);
        }
        boolean zDispatchTouchEvent = this.k.dispatchTouchEvent(motionEvent, this);
        OperateMonitor.LIZJ(motionEvent);
        return zDispatchTouchEvent;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Intent intent2;
        Parcelable parcelableExtra;
        if (intent != null && intent.hasExtra("target_intent")) {
            try {
                parcelableExtra = intent.getParcelableExtra("target_intent");
            } catch (Exception e) {
                e = e;
                intent2 = intent;
            }
            if (parcelableExtra instanceof Intent) {
                intent2 = (Intent) parcelableExtra;
                try {
                    intent2.setExtrasClassLoader(getClassLoader());
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.sca37", "oneint2", "java/lang/Exception", ProfileManager.VERSION);
                    intent = intent2;
                    C1G59.LIZJ(C0RK6.LIZIZ, "ScanNewActivity onNewIntent");
                    this.k.onNewIntent(intent, this);
                }
                intent = intent2;
            }
        }
        C1G59.LIZJ(C0RK6.LIZIZ, "ScanNewActivity onNewIntent");
        this.k.onNewIntent(intent, this);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (ABManager.getInstance().getBooleanValue(true, "tools_record_activity_save_instance_fix", 31744, true)) {
            bundle.remove("android:fragments");
            Bundle bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle2 != null) {
                bundle2.remove("android:support:fragments");
            }
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                getIntent();
                largeTransaction.getClass();
                LargeTransaction.LJIIL(this, bundle);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    @Override // X.C0RZH, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.scan.ScanNewActivity.onCreate(android.os.Bundle):void");
    }

    @Override // X.InterfaceC2274381DtR
    public final void onNewIntent(Intent intent, InterfaceC2274381DtR interfaceC2274381DtR) {
        super.onNewIntent(intent);
    }

    @Override // X.InterfaceC2274391DtS
    public final void onSaveInstanceState(Bundle bundle, InterfaceC2274391DtS interfaceC2274391DtS) {
        super.onSaveInstanceState(bundle);
    }

    @Override // X.InterfaceC2274431DtW
    public final void onTrimMemory(int i, InterfaceC2274431DtW interfaceC2274431DtW) {
        super.onTrimMemory(i);
    }

    @Override // X.InterfaceC2274341DtN
    public final boolean dispatchTouchEvent(MotionEvent motionEvent, InterfaceC2274341DtN interfaceC2274341DtN) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // X.InterfaceC2274401DtT
    public final boolean onTouchEvent(MotionEvent motionEvent, InterfaceC2274401DtT interfaceC2274401DtT) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return this.k.onKeyLongPress(i, keyEvent, this);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        return this.k.onKeyUp(i, keyEvent, this);
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        C18C5.LIZ = false;
        super.onRestoreInstanceState(bundle, persistableBundle);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        if (SlideSlipBottomStickerExperiment.LIZ()) {
            this.l.Ci(true, false);
        } else {
            this.l.Ci(z, false);
        }
    }

    @Override // X.InterfaceC2274331DtM
    public final void onConfigurationChanged(Configuration configuration, InterfaceC2274331DtM interfaceC2274331DtM) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.sca37", "INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_scan_ScanNewActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return this.k.onKeyDown(i, keyEvent, this);
    }

    @Override // X.InterfaceC2274351DtO
    public final boolean onKeyDown(int i, KeyEvent keyEvent, InterfaceC2274351DtO interfaceC2274351DtO) {
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.InterfaceC2274361DtP
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent, InterfaceC2274361DtP interfaceC2274361DtP) {
        return super.onKeyLongPress(i, keyEvent);
    }

    @Override // X.InterfaceC2274371DtQ
    public final boolean onKeyUp(int i, KeyEvent keyEvent, InterfaceC2274371DtQ interfaceC2274371DtQ) {
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        this.k.onRequestPermissionsResult(i, strArr, iArr, this);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        this.k.onActivityResult(i, i2, intent, this, null);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC2274321DtL
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr, InterfaceC2274321DtL interfaceC2274321DtL) {
        if (!HeliosOptimize.shouldSkip(102611, this)) {
            Object[] objArr = {Integer.valueOf(i), strArr, iArr};
            if (!HeliosOptimize.shouldSkip(102611, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                extraInfo.setHashTokenValue(1578610795);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102611, "com/ss/android/ugc/aweme/shortvideo/ui/RecordSessionActivity", "onRequestPermissionsResult", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // X.InterfaceC2274211DtA
    public final void onActivityResult(int i, int i2, Intent intent, InterfaceC2274211DtA interfaceC2274211DtA, Object obj) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        super.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
