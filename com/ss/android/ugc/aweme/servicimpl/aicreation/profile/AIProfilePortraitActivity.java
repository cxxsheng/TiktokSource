package com.ss.android.ugc.aweme.servicimpl.aicreation.profile;

import X.C0GR3;
import X.C0GR4;
import X.C0GU4;
import X.C0GVW;
import X.C0GX3;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2273761DsR;
import X.C706790RhC;
import X.InterfaceC703110RbG;
import X.InterfaceC709770Rm0;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfileMultiPortraitIMJumper;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class AIProfilePortraitActivity extends BaseAICreationActivity implements C0GX3 {
    public InterfaceC703110RbG c;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(492));
    public final List<C0GR4> d = new ArrayList();
    public final List<C0GR3> e = new ArrayList();

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        InterfaceC703110RbG interfaceC703110RbG = this.c;
        if (interfaceC703110RbG != null && interfaceC703110RbG.onBackPressed()) {
            return;
        }
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        InterfaceC703110RbG interfaceC703110RbG = this.c;
        if (interfaceC703110RbG != null && interfaceC703110RbG.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Job job = AIProfileMultiPortraitIMJumper.LIZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        AIProfileMultiPortraitIMJumper.LIZ = null;
        ImmersionBar.with(this).destroy();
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

    @Override // com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.pr.aip3", "com_ss_android_ugc_aweme_servicimpl_aicreation_profile_AIProfilePortraitActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser1.aic.pr.aip3", "com_ss_android_ugc_aweme_servicimpl_aicreation_profile_AIProfilePortraitActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.e).remove(listener);
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.e).add(listener);
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.e).add(0, listener);
    }

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.d).add(listener);
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.d).remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        boolean zDispatchTouchEvent = true;
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Intrinsics.checkNotNullParameter(ev, "ev");
            try {
                zDispatchTouchEvent = super.dispatchTouchEvent(ev);
                return zDispatchTouchEvent;
            } catch (IndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.pr.aip3", "com_ss_android_ugc_aweme_servicimpl_aicreation_profile_AIProfilePortraitActivity__dispatchTouchEvent$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                return zDispatchTouchEvent;
            }
        }
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        } catch (IndexOutOfBoundsException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.aic.pr.aip3", "com_ss_android_ugc_aweme_servicimpl_aicreation_profile_AIProfilePortraitActivity__dispatchTouchEvent$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
        }
        OperateMonitor.LIZJ(ev);
        return zDispatchTouchEvent;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.pr.aip3", "INVOKESPECIAL_com_ss_android_ugc_aweme_servicimpl_aicreation_profile_AIProfilePortraitActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        ((ActivityCallbackRegisterLogicComponent) this.b.getValue()).onConfigurationChanged(newConfig, null);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean booleanExtra;
        int i;
        String name = AIProfilePortraitActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d02bc);
        final C0GU4 c0gu4 = new C0GU4();
        C2273761DsR c2273761DsR = new C2273761DsR(this, C0GU4.class);
        c2273761DsR.LJ = R.id.wvs;
        c2273761DsR.LJI = new InterfaceC709770Rm0() { // from class: X.0GTb
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                return c0gu4;
            }
        };
        c2273761DsR.LJFF = false;
        c2273761DsR.LJII = "LifecycleScene";
        this.c = c2273761DsR.LIZ();
        C2273761DsR c2273761DsR2 = new C2273761DsR(this, C0GVW.class);
        c2273761DsR2.LJ = R.id.wvs;
        c2273761DsR2.LJI = new InterfaceC709770Rm0() { // from class: X.0GQQ
            /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00ea  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00f4  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00fa A[PHI: r3
              0x00fa: PHI (r3v4 java.lang.String) = (r3v3 java.lang.String), (r3v7 java.lang.String) binds: [B:50:0x00f7, B:33:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0108  */
            @Override // X.InterfaceC709770Rm0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.scene.Scene LIZ(java.lang.ClassLoader r18, java.lang.String r19, android.os.Bundle r20) {
                /*
                    Method dump skipped, instructions count: 275
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0GQQ.LIZ(java.lang.ClassLoader, java.lang.String, android.os.Bundle):com.bytedance.scene.Scene");
            }
        };
        c2273761DsR2.LJFF = false;
        c2273761DsR2.LJII = "AIPortraitProfileActivity";
        c2273761DsR2.LIZ();
        Intent intent = getIntent();
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("force_dark", true);
        } else {
            booleanExtra = true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 1024);
        C706790RhC.LJ(this);
        if (booleanExtra) {
            i = ViewCompat.MEASURED_STATE_MASK;
        } else {
            i = -1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(i);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.autoNavigationBarDarkModeEnable(true);
        immersionBarWith.statusBarDarkFont(!booleanExtra);
        immersionBarWith.init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AIProfilePortraitActivity.class.getName(), null);
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            if (((C0GR3) it.next()).onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("AIProfilePortraitActivity");
        }
        Iterator it = ((ArrayList) this.d).iterator();
        while (true) {
            if (it.hasNext()) {
                if (((C0GR4) it.next()).onActivityResult(i, i2, intent)) {
                    break;
                }
            } else {
                super.onActivityResult(i, i2, intent);
                break;
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
