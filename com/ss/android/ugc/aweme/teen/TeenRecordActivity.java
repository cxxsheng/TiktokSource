package com.ss.android.ugc.aweme.teen;

import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0R12;
import X.C0RZH;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2273761DsR;
import X.C2317371Fga;
import X.C704300RdB;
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
import X.InterfaceC694480R5v;
import X.InterfaceC694490R5w;
import X.InterfaceC709770Rm0;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordLogicCallbackComponent;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class TeenRecordActivity extends C0RZH implements C0GX3, InterfaceC1670600tSx, InterfaceC694490R5w, InterfaceC2274241DtD {
    public ActivityCallbackRegisterLogicComponent k;
    public RecordLogicCallbackComponent l;

    @Override // X.InterfaceC694490R5w
    /* renamed from: getActivityDelegate */
    public final InterfaceC2274241DtD mo975getActivityDelegate() {
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = this.k;
        if (activityCallbackRegisterLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            return null;
        }
        return activityCallbackRegisterLogicComponent;
    }

    @Override // X.InterfaceC694490R5w
    /* renamed from: getLogicDelegate */
    public final InterfaceC694480R5v mo976getLogicDelegate() {
        RecordLogicCallbackComponent recordLogicCallbackComponent = this.l;
        if (recordLogicCallbackComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logicDelegate");
            return null;
        }
        return recordLogicCallbackComponent;
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        RecordLogicCallbackComponent recordLogicCallbackComponent = this.l;
        if (recordLogicCallbackComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logicDelegate");
            recordLogicCallbackComponent = null;
        }
        recordLogicCallbackComponent.Mi();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = this.k;
        if (activityCallbackRegisterLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityCallbackRegisterLogicComponent = null;
        }
        activityCallbackRegisterLogicComponent.onBackPressed(this);
    }

    @Override // X.C0RZH, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = this.k;
        if (activityCallbackRegisterLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityCallbackRegisterLogicComponent = null;
        }
        activityCallbackRegisterLogicComponent.finish(this);
        super.finish();
        overridePendingTransition(0, R.anim.bottom_out);
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0RZH, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.TeenRecordActivity", "com_ss_android_ugc_aweme_teen_TeenRecordActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.TeenRecordActivity", "com_ss_android_ugc_aweme_teen_TeenRecordActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0R12
    public final void finish(C0R12 c0r12) {
        super.finish();
    }

    @Override // X.InterfaceC2274421DtV
    public final boolean onBackPressed(InterfaceC2274421DtV interfaceC2274421DtV) {
        super.onBackPressed();
        return true;
    }

    @Override // X.InterfaceC2274411DtU
    public final void onEnterAnimationComplete(InterfaceC2274411DtU interfaceC2274411DtU) {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        onEnterAnimationComplete();
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = this.k;
        if (activityCallbackRegisterLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityCallbackRegisterLogicComponent = null;
        }
        activityCallbackRegisterLogicComponent.onTrimMemory(i, this);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        RecordLogicCallbackComponent recordLogicCallbackComponent = this.l;
        if (recordLogicCallbackComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logicDelegate");
            recordLogicCallbackComponent = null;
        }
        recordLogicCallbackComponent.Di(z);
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecordLogicCallbackComponent recordLogicCallbackComponent = this.l;
        if (recordLogicCallbackComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logicDelegate");
            recordLogicCallbackComponent = null;
        }
        recordLogicCallbackComponent.LJJIJIIJIL(listener);
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecordLogicCallbackComponent recordLogicCallbackComponent = this.l;
        if (recordLogicCallbackComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logicDelegate");
            recordLogicCallbackComponent = null;
        }
        recordLogicCallbackComponent.LJJLIL(listener);
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecordLogicCallbackComponent recordLogicCallbackComponent = this.l;
        if (recordLogicCallbackComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logicDelegate");
            recordLogicCallbackComponent = null;
        }
        recordLogicCallbackComponent.LJL(listener);
    }

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecordLogicCallbackComponent recordLogicCallbackComponent = this.l;
        if (recordLogicCallbackComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logicDelegate");
            recordLogicCallbackComponent = null;
        }
        recordLogicCallbackComponent.LLIIZ(listener);
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecordLogicCallbackComponent recordLogicCallbackComponent = this.l;
        if (recordLogicCallbackComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logicDelegate");
            recordLogicCallbackComponent = null;
        }
        recordLogicCallbackComponent.X(listener);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, intent, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = this.k;
        if (activityCallbackRegisterLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityCallbackRegisterLogicComponent = null;
        }
        activityCallbackRegisterLogicComponent.onSaveInstanceState(outState, this);
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = this.k;
        if (activityCallbackRegisterLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityCallbackRegisterLogicComponent = null;
        }
        return activityCallbackRegisterLogicComponent.onTouchEvent(event, this);
    }

    @Override // X.C0RZH, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = TeenRecordActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = new ActivityCallbackRegisterLogicComponent();
        RecordLogicCallbackComponent recordLogicCallbackComponent = new RecordLogicCallbackComponent();
        this.k = activityCallbackRegisterLogicComponent;
        this.l = recordLogicCallbackComponent;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        C704300RdB.LIZ(application);
        C2317371Fga.LIZ = (Application) getApplicationContext();
        C2317371Fga.LIZLLL(true);
        C2317371Fga.LJ();
        overridePendingTransition(R.anim.bottom_in, R.anim.__res_0x7f010307);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        super.onCreate(bundle);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, getIntent(), null);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d014d);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        final TeenRecordScene teenRecordScene = new TeenRecordScene(activityCallbackRegisterLogicComponent, recordLogicCallbackComponent, intent, this);
        AlsDSLKt.LJIIIZ(this);
        C2273761DsR c2273761DsR = new C2273761DsR(this, TeenRecordScene.class);
        c2273761DsR.LJ = R.id.wx;
        c2273761DsR.LJI = new InterfaceC709770Rm0() { // from class: X.0RKg
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                return teenRecordScene;
            }
        };
        c2273761DsR.LJFF = false;
        c2273761DsR.LIZJ = false;
        c2273761DsR.LIZLLL = false;
        c2273761DsR.LJII = "TeenRecordActivity";
        c2273761DsR.LIZ();
    }

    @Override // X.InterfaceC2274431DtW
    public final void onTrimMemory(int i, InterfaceC2274431DtW interfaceC2274431DtW) {
        super.onTrimMemory(i);
    }

    @Override // X.InterfaceC2274381DtR
    public final void onNewIntent(Intent intent, InterfaceC2274381DtR interfaceC2274381DtR) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
    }

    @Override // X.InterfaceC2274401DtT
    public final boolean onTouchEvent(MotionEvent ev, InterfaceC2274401DtT interfaceC2274401DtT) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.onTouchEvent(ev);
    }

    @Override // X.InterfaceC2274341DtN
    public final boolean dispatchTouchEvent(MotionEvent ev, InterfaceC2274341DtN interfaceC2274341DtN) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = this.k;
        if (activityCallbackRegisterLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityCallbackRegisterLogicComponent = null;
        }
        return activityCallbackRegisterLogicComponent.dispatchTouchEvent(ev, this);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = this.k;
        if (activityCallbackRegisterLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityCallbackRegisterLogicComponent = null;
        }
        return activityCallbackRegisterLogicComponent.onKeyLongPress(i, event, this);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = this.k;
        if (activityCallbackRegisterLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityCallbackRegisterLogicComponent = null;
        }
        return activityCallbackRegisterLogicComponent.onKeyUp(i, event, this);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        RecordLogicCallbackComponent recordLogicCallbackComponent = null;
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            RecordLogicCallbackComponent recordLogicCallbackComponent2 = this.l;
            if (recordLogicCallbackComponent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logicDelegate");
            } else {
                recordLogicCallbackComponent = recordLogicCallbackComponent2;
            }
            recordLogicCallbackComponent.Ci(z, z2);
            return;
        }
        if (SlideSlipBottomStickerExperiment.LIZ()) {
            RecordLogicCallbackComponent recordLogicCallbackComponent3 = this.l;
            if (recordLogicCallbackComponent3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logicDelegate");
            } else {
                recordLogicCallbackComponent = recordLogicCallbackComponent3;
            }
            recordLogicCallbackComponent.Ci(true, false);
            return;
        }
        RecordLogicCallbackComponent recordLogicCallbackComponent4 = this.l;
        if (recordLogicCallbackComponent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logicDelegate");
        } else {
            recordLogicCallbackComponent = recordLogicCallbackComponent4;
        }
        recordLogicCallbackComponent.Ci(z, false);
    }

    @Override // X.InterfaceC2274331DtM
    public final void onConfigurationChanged(Configuration newConfig, InterfaceC2274331DtM interfaceC2274331DtM) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.TeenRecordActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_teen_TeenRecordActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent event) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenRecordActivity.class.getName(), null);
        }
        Intrinsics.checkNotNullParameter(event, "event");
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = this.k;
        if (activityCallbackRegisterLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityCallbackRegisterLogicComponent = null;
        }
        return activityCallbackRegisterLogicComponent.onKeyDown(i, event, this);
    }

    @Override // X.InterfaceC2274391DtS
    public final void onSaveInstanceState(Bundle outState, InterfaceC2274391DtS interfaceC2274391DtS) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            getIntent();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, outState);
        }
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

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("TeenRecordActivity");
        }
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = this.k;
        if (activityCallbackRegisterLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityCallbackRegisterLogicComponent = null;
        }
        activityCallbackRegisterLogicComponent.onActivityResult(i, i2, intent, this, null);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC2274321DtL
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults, InterfaceC2274321DtL interfaceC2274321DtL) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = this.k;
        if (activityCallbackRegisterLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDelegate");
            activityCallbackRegisterLogicComponent = null;
        }
        activityCallbackRegisterLogicComponent.onRequestPermissionsResult(i, permissions, grantResults, this);
    }

    @Override // X.InterfaceC2274211DtA
    public final void onActivityResult(int i, int i2, Intent intent, InterfaceC2274211DtA interfaceC2274211DtA, Object obj) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        super.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
