package com.ss.android.ugc.aweme.im.sdk.relations.core.active;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1847980y53;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.jvm.internal.ALambdaS363S0300000_12;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public final class UserActivePrivacyHintDialogHolder extends FragmentActivity {
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.co.act8.UserActivePrivacyHintDialogHolder", "com_ss_android_ugc_aweme_im_sdk_relations_core_active_UserActivePrivacyHintDialogHolder_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.rel.co.act8.UserActivePrivacyHintDialogHolder", "com_ss_android_ugc_aweme_im_sdk_relations_core_active_UserActivePrivacyHintDialogHolder_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        T string2;
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        String name = UserActivePrivacyHintDialogHolder.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1671);
        Intent intent = getIntent();
        T string3 = 0;
        string3 = 0;
        if (intent == null || (extras3 = intent.getExtras()) == null || (string = extras3.getString("enter_from")) == null) {
            string = "";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Intent intent2 = getIntent();
        if (intent2 != null && (extras2 = intent2.getExtras()) != null) {
            string2 = extras2.getString("token");
        } else {
            string2 = 0;
        }
        objectRef.element = string2;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Intent intent3 = getIntent();
        if (intent3 != null && (extras = intent3.getExtras()) != null) {
            string3 = extras.getString("activity_id");
        }
        objectRef2.element = string3;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C1847980y53 c1847980y53 = UserActivePrivacyHintDialogFragment.Companion;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(this, 268);
        ALambdaS363S0300000_12 aLambdaS363S0300000_12 = new ALambdaS363S0300000_12(objectRef, (Ref.ObjectRef<String>) booleanRef, (Ref.BooleanRef) objectRef2, (Ref.ObjectRef<String>) 1);
        c1847980y53.getClass();
        C1847980y53.LIZLLL(supportFragmentManager, string, aLambdaS886S0100000_2, aLambdaS363S0300000_12);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), UserActivePrivacyHintDialogHolder.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
