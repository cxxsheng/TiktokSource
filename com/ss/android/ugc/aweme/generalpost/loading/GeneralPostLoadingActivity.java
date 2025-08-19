package com.ss.android.ugc.aweme.generalpost.loading;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2273761DsR;
import X.C2274291DtI;
import X.C717680Ryl;
import X.C718040RzL;
import X.InterfaceC429780GmT;
import X.InterfaceC709770Rm0;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.objectcontainer.ObjectContainer;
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
import com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class GeneralPostLoadingActivity extends AppCompatActivity {
    public ActivityEventComponent a;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        ActivityEventComponent activityEventComponent = this.a;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        new C718040RzL(activityEventComponent).onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.generalpost.loa5.GeneralPostLoadingActivity", "com_ss_android_ugc_aweme_generalpost_loading_GeneralPostLoadingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.generalpost.loa5.GeneralPostLoadingActivity", "com_ss_android_ugc_aweme_generalpost_loading_GeneralPostLoadingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ActivityEventComponent activityEventComponent = this.a;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        new C718040RzL(activityEventComponent).onNewIntent(intent);
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ActivityEventComponent activityEventComponent = this.a;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.generalpost.loa5.GeneralPostLoadingActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_generalpost_loading_GeneralPostLoadingActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        ActivityEventComponent activityEventComponent = this.a;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        new C718040RzL(activityEventComponent).onConfigurationChanged(newConfig);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = GeneralPostLoadingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0108);
        C2274291DtI.LIZ(this, new ALambdaS901S0100000_17(this, 73));
        AlsDSLKt.LIZ(this, AFLambdaS362S0000000_9.get$arr$(138));
        final ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ(this).LJFF();
        if (objectContainerLJFF != null) {
            C2273761DsR c2273761DsR = new C2273761DsR(this, C717680Ryl.class);
            c2273761DsR.LJ = R.id.lr2;
            c2273761DsR.LJI = new InterfaceC709770Rm0() { // from class: X.0Ro8
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    return new C717680Ryl(objectContainerLJFF);
                }
            };
            c2273761DsR.LJFF = false;
            c2273761DsR.LJII = "GeneralPostLoading";
            c2273761DsR.LIZ();
            Object objLJII = objectContainerLJFF.LJII(null, InterfaceC429780GmT.class);
            Intrinsics.checkNotNull(objLJII, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent");
            this.a = (ActivityEventComponent) objLJII;
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        ActivityEventComponent activityEventComponent = this.a;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onKeyLongPress(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        ActivityEventComponent activityEventComponent = this.a;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onKeyUp(i, keyEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GeneralPostLoadingActivity.class.getName(), null);
        }
        ActivityEventComponent activityEventComponent = this.a;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("GeneralPostLoadingActivity");
        }
        super.onActivityResult(i, i2, intent);
        ActivityEventComponent activityEventComponent = this.a;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        new C718040RzL(activityEventComponent).onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
