package com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer;

import X.C0XIN;
import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC714370RtQ;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.LynxViewContainerManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class TaskPageViewActivity extends AbsActivity implements C0XIN {
    public static final /* synthetic */ int b = 0;
    public final List<InterfaceC714370RtQ> a = new ArrayList();

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return 0;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.tas1.new2.TaskPageViewActivity", "com_ss_android_ugc_aweme_goldbooster_taskpage_newcontainer_TaskPageViewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.go.tas1.new2.TaskPageViewActivity", "com_ss_android_ugc_aweme_goldbooster_taskpage_newcontainer_TaskPageViewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XIN
    public final void unRegisterActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.a).remove(listener);
    }

    @Override // X.C0XIN
    public final void registerActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.a).contains(listener)) {
            ((ArrayList) this.a).add(listener);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        String stringExtra;
        super.onNewIntent(intent);
        if (intent != null && (stringExtra = intent.getStringExtra("url")) != null) {
            boolean z = LynxViewContainerManager.LIZ;
            String stringExtra2 = intent.getStringExtra("enter_from");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            BulletContainerView bulletContainerViewLIZJ = LynxViewContainerManager.LIZJ(this, stringExtra, stringExtra2);
            if (bulletContainerViewLIZJ != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, bulletContainerViewLIZJ);
                TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: X.0RtP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LynxViewContainerManager.LJIIJ();
                    }
                });
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = TaskPageViewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        ImmersionBar.with(this).init();
        String stringExtra = getIntent().getStringExtra("enter_from");
        String stringExtra2 = getIntent().getStringExtra("url");
        if (stringExtra2 != null) {
            boolean z = LynxViewContainerManager.LIZ;
            if (stringExtra == null) {
                stringExtra = "";
            }
            BulletContainerView bulletContainerViewLIZJ = LynxViewContainerManager.LIZJ(this, stringExtra2, stringExtra);
            if (bulletContainerViewLIZJ != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, bulletContainerViewLIZJ);
                LynxViewContainerManager.LJIIJ();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TaskPageViewActivity.class.getName(), null);
        }
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            if (((InterfaceC714370RtQ) it.next()).onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }
}
