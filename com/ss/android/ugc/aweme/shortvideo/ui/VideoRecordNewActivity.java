package com.ss.android.ugc.aweme.shortvideo.ui;

import X.AbstractC2274071Dsw;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0QLV;
import X.C0R12;
import X.C0RZH;
import X.C0RZX;
import X.C1180380giH;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2274461DtZ;
import X.C3079011e;
import X.InterfaceC1017790cU2;
import X.InterfaceC1670600tSx;
import X.InterfaceC2273981Dsn;
import X.InterfaceC2274211DtA;
import X.InterfaceC2274241DtD;
import X.InterfaceC2274251DtE;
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
import X.InterfaceC562740LvR;
import X.InterfaceC694480R5v;
import X.InterfaceC694490R5w;
import Y.AObjectS47S0000000_44;
import Y.AObjectS51S0000000_49;
import Y.AObjectS526S0100000_49;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes46.dex */
public class VideoRecordNewActivity extends C0RZH implements C0GX3, InterfaceC1670600tSx, InterfaceC694490R5w, InterfaceC2274241DtD, C0QLV, InterfaceC2273981Dsn, InterfaceC562740LvR {
    public static final /* synthetic */ int n = 0;
    public final Intent k = new Intent();
    public InterfaceC2274251DtE l;

    /* renamed from: m, reason: collision with root package name */
    public C1180380giH f12581m;

    @Override // X.InterfaceC2273981Dsn
    public final FragmentActivity getActivity() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final boolean isRegisterEventBus() {
        return false;
    }

    @Override // X.InterfaceC2273981Dsn
    public final NavigationScene LJJIJ() {
        return this.l.LJJIJ();
    }

    @Override // X.C0R65
    /* renamed from: LJJJJI, reason: merged with bridge method [inline-methods] */
    public final AbstractC2274071Dsw LLZLL() {
        return this.l.LJJJJI();
    }

    @Override // X.C0RZH, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        this.l.finish();
    }

    @Override // X.InterfaceC694490R5w
    @Deprecated(message = "此函数弃用，请使用 SCRecordRootScene的getActivityDelegate")
    /* renamed from: getActivityDelegate */
    public final InterfaceC2274241DtD mo975getActivityDelegate() {
        return this.l.getActivityDelegate();
    }

    @Override // X.AbstractActivityC706820RhF
    public final int getBgColor() {
        return this.l.getBgColor();
    }

    @Override // X.InterfaceC694490R5w
    /* renamed from: getLogicDelegate */
    public final InterfaceC694480R5v mo976getLogicDelegate() {
        return this.l.getLogicDelegate();
    }

    @Override // X.C0RZH, X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.l.isRecording();
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        this.l.Mi();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final void setStatusBarColor() {
        this.l.setStatusBarColor();
    }

    @Override // X.C0R65
    public final boolean LJJJJZI() {
        InterfaceC2274251DtE interfaceC2274251DtE = this.l;
        if (interfaceC2274251DtE == null) {
            return false;
        }
        return interfaceC2274251DtE.LJJJJZI();
    }

    @Override // X.C0QLV
    public final InterfaceC1017790cU2 getInflater() {
        if (this.f12581m == null) {
            C2274461DtZ.LIZ(this, new AObjectS526S0100000_49(this, 4));
        }
        return this.f12581m;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        this.l.onBackPressed();
    }

    @Override // X.C0RZH, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.l.n0();
        super.onDestroy();
        this.l.D3();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        this.l.d0();
        super.onPause();
        this.l.j2();
    }

    static {
        if (!C3079011e.LIZ()) {
            BtmSDK.INSTANCE.registerPageClass(VideoRecordNewActivity.class, "a1128.b27683", true);
        }
    }

    @Override // X.InterfaceC2273981Dsn
    public final List<Scene> N1() {
        NavigationScene navigationSceneLJJIJ = LJJIJ();
        List<Scene> sceneList = null;
        if (navigationSceneLJJIJ != null) {
            sceneList = navigationSceneLJJIJ.getSceneList();
        }
        if (!(sceneList instanceof List) || sceneList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return sceneList;
    }

    @Override // android.app.Activity
    public final Intent getIntent() {
        if (EnableLargeTransactionNotReplaceIntent.LIZ() && this.k.getExtras() != null) {
            return this.k;
        }
        return super.getIntent();
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        this.l.onEnterAnimationComplete();
        SceneContextTracker.pop(zPush);
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        this.l.Y();
        super.onResume();
        this.l.onPostResume();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        this.l.LLLLZLL();
        super.onStart();
        this.l.onPostStart();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
    public final boolean X3() {
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ() && LJJJJZI()) {
            return ((Boolean) SCreationConfig.LJIILL.getValue()).booleanValue();
        }
        new AObjectS47S0000000_44(26);
        return ((Boolean) new AObjectS51S0000000_49(5).invoke()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
    public final boolean Y3() {
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ() && LJJJJZI()) {
            return ((Boolean) SCreationConfig.LJIILJJIL.getValue()).booleanValue();
        }
        new AObjectS47S0000000_44(25);
        return ((Boolean) new AObjectS51S0000000_49(4).invoke()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
    public final boolean Z3() {
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ() && LJJJJZI()) {
            return ((Boolean) SCreationConfig.LJIILIIL.getValue()).booleanValue();
        }
        new AObjectS47S0000000_44(24);
        return ((Boolean) new AObjectS51S0000000_49(3).invoke()).booleanValue();
    }

    @Override // X.C0RZH, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        this.l.LLIIJLIL();
        super.onStop();
        this.l.LLLLL();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.vid232", "com_ss_android_ugc_aweme_shortvideo_ui_VideoRecordNewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.vid232", "com_ss_android_ugc_aweme_shortvideo_ui_VideoRecordNewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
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

    @Override // X.C0RZH, X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.l.LJLLLL(z);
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
        this.l.onConfigurationChanged(configuration);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        this.l.onNewIntent(intent);
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        C0RZX.LIZ = false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        this.l.onTrimMemory(i);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        this.l.Di(z);
    }

    @Override // X.C0R12
    public final void finish(C0R12 c0r12) {
        C2274461DtZ.LIZIZ(this, new AObjectS526S0100000_49(this, 3));
    }

    @Override // X.InterfaceC2274411DtU
    public final void onEnterAnimationComplete(InterfaceC2274411DtU interfaceC2274411DtU) {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        super.onEnterAnimationComplete();
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.l.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return this.l.dispatchTouchEvent(motionEvent);
        }
        boolean zDispatchTouchEvent = this.l.dispatchTouchEvent(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zDispatchTouchEvent;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.l.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    @Override // X.C0RZH, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r4) {
        /*
            r3 = this;
            java.lang.Class r0 = r3.getClass()
            java.lang.String r2 = r0.getName()
            androidx.fragment.app.FixSpecialEffectControllerSetting r0 = androidx.fragment.app.FixSpecialEffectControllerSetting.INSTANCE
            java.util.List r1 = r0.getActivityList()
            if (r1 == 0) goto L23
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L23
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L23
            androidx.fragment.app.FragmentManager r0 = r3.getSupportFragmentManager()
            androidx.fragment.app.IgnoreAttachWindowSpecialEffectController.setController(r0)
        L23:
            java.lang.String r0 = "record_page"
            X.C0QNU.LIZ(r0)
            com.ss.android.ugc.tools.large.transaction.LargeTransaction r2 = com.ss.android.ugc.tools.large.transaction.LargeTransaction.LIZ
            android.content.Intent r1 = super.getIntent()
            android.content.Intent r0 = r3.k
            r2.getClass()
            r2 = 0
            com.ss.android.ugc.tools.large.transaction.LargeTransaction.LIZLLL(r3, r1, r0, r4, r2)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LJIIIZ()
            if (r0 == 0) goto Laf
            android.content.Intent r1 = r3.getIntent()
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "sc_activity"
            boolean r0 = r1.getBooleanExtra(r0, r2)
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.SCRecordPageAbilityDelegate r0 = new com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.SCRecordPageAbilityDelegate
            r0.<init>(r3)
            r3.l = r0
        L57:
            X.1DtE r0 = r3.l
            super.getIntent()
            com.ss.android.ugc.aweme.adaptation.singlecreation.delegate.RecordPageOnCreateCheckStatus r0 = r0.M1(r4)
            int[] r1 = X.C0RZY.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto La2
            r0 = 2
            if (r1 == r0) goto La2
            r0 = 3
            if (r1 == r0) goto La2
            r0 = 4
            if (r1 == r0) goto La2
            super.onCreate(r4)
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LJIIIZ()
            if (r0 == 0) goto L9b
            android.widget.FrameLayout r1 = new android.widget.FrameLayout
            r1.<init>(r3)
            r0 = 2131362789(0x7f0a03e5, float:1.8345368E38)
            r1.setId(r0)
            java.lang.String r0 = "com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity.com_ss_android_ugc_aweme_shortvideo_ui_VideoRecordNewActivity__onCreate$___twin___()"
            com.bytedance.timon.scenecontext.util.SceneContextHookUtil.setViewInvokePoint(r1, r0)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r3, r1)
        L90:
            X.1DtE r0 = r3.l
            r0.onPostCreate(r4)
        L95:
            java.lang.String r0 = "preload_camera"
            X.C671202ct.LIZIZ(r0)
            return
        L9b:
            r0 = 2131558733(0x7f0d014d, float:1.874279E38)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r3, r0)
            goto L90
        La2:
            super.onCreate(r4)
            X.C1766180vx7.LIZ()
            X.C0RZE.LIZ()
            r3.finish()
            goto L95
        Laf:
            com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.RecordPageAbilityDelegate r0 = new com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.RecordPageAbilityDelegate
            r0.<init>(r3)
            r3.l = r0
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity.onCreate(android.os.Bundle):void");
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

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        this.l.Ci(z, z2);
    }

    @Override // X.InterfaceC2274401DtT
    public final boolean onTouchEvent(MotionEvent motionEvent, InterfaceC2274401DtT interfaceC2274401DtT) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return this.l.onKeyLongPress(i, keyEvent);
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onRestoreInstanceState(bundle, persistableBundle);
        C0RZX.LIZ = false;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onSaveInstanceState(bundle, persistableBundle);
        this.l.onSaveInstanceState(bundle, persistableBundle);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        boolean zPush = SceneContextTracker.push(this, "onKeyUp", "activity");
        boolean zOnKeyUp = this.l.onKeyUp(i, keyEvent);
        SceneContextTracker.pop(zPush);
        return zOnKeyUp;
    }

    @Override // X.InterfaceC2274331DtM
    public final void onConfigurationChanged(Configuration configuration, InterfaceC2274331DtM interfaceC2274331DtM) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vid232", "INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoRecordNewActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean zPush = SceneContextTracker.push(this, "onKeyDown", "activity");
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        boolean zOnKeyDown = this.l.onKeyDown(i, keyEvent);
        SceneContextTracker.pop(zPush);
        return zOnKeyDown;
    }

    @Override // X.InterfaceC2274361DtP
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent, InterfaceC2274361DtP interfaceC2274361DtP) {
        return super.onKeyLongPress(i, keyEvent);
    }

    @Override // X.InterfaceC2274351DtO
    public final boolean onKeyDown(int i, KeyEvent keyEvent, InterfaceC2274351DtO interfaceC2274351DtO) {
        boolean zPush = SceneContextTracker.push(this, "onKeyDown", "activity");
        boolean zOnKeyDown = super.onKeyDown(i, keyEvent);
        SceneContextTracker.pop(zPush);
        return zOnKeyDown;
    }

    @Override // X.InterfaceC2274371DtQ
    public final boolean onKeyUp(int i, KeyEvent keyEvent, InterfaceC2274371DtQ interfaceC2274371DtQ) {
        boolean zPush = SceneContextTracker.push(this, "onKeyUp", "activity");
        boolean zOnKeyUp = super.onKeyUp(i, keyEvent);
        SceneContextTracker.pop(zPush);
        return zOnKeyUp;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        this.l.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        this.l.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC2274321DtL
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr, InterfaceC2274321DtL interfaceC2274321DtL) {
        if (!HeliosOptimize.shouldSkip(102611, this)) {
            Object[] objArr = {Integer.valueOf(i), strArr, iArr};
            if (!HeliosOptimize.shouldSkip(102611, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                extraInfo.setHashTokenValue(-1238759890);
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
