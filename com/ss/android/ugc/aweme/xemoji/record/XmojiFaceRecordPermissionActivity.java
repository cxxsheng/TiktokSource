package com.ss.android.ugc.aweme.xemoji.record;

import X.AbstractActivityC706820RhF;
import X.C0G5Y;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2317371Fga;
import X.C706770RhA;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class XmojiFaceRecordPermissionActivity extends AbstractActivityC706820RhF {
    public static final /* synthetic */ int l = 0;
    public final String[] j = {"android.permission.CAMERA"};
    public boolean k;

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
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

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xem.rec.XmojiFaceRecordPermissionActivity", "com_ss_android_ugc_aweme_xemoji_record_XmojiFaceRecordPermissionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.xem.rec.XmojiFaceRecordPermissionActivity", "com_ss_android_ugc_aweme_xemoji_record_XmojiFaceRecordPermissionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = XmojiFaceRecordPermissionActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C2317371Fga.LJ();
        boolean zLJ = CreativePermissionManager.LJ(7, this);
        boolean z = false;
        if (zLJ) {
            Intent intent = new Intent(this, (Class<?>) XmojiFaceRecordActivity.class);
            intent.putExtras(getIntent());
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
            finish();
            overridePendingTransition(0, 0);
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d01a8);
        View viewFindViewById = findViewById(R.id.lj2);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = C706770RhA.LJIILIIL(this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, marginLayoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 4400));
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("route_param");
        if ((serializableExtra instanceof AIEmojiRouteParam) && serializableExtra != null) {
            z = true;
        }
        this.k = z;
        v4(Boolean.valueOf(zLJ), null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), XmojiFaceRecordPermissionActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void v4(Boolean bool, Boolean bool2) {
        boolean zBooleanValue;
        boolean zLJ;
        C0G5Y.LIZ = this.k;
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = C0G5Y.LIZ().getBoolean("xmoji_privacy_confirmed", false);
        }
        if (!zBooleanValue) {
            boolean z = this.k;
            ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(this, 1177);
            XmojiPrivacyHintDialogFragment xmojiPrivacyHintDialogFragment = new XmojiPrivacyHintDialogFragment();
            xmojiPrivacyHintDialogFragment.setAiEmoji(z);
            xmojiPrivacyHintDialogFragment.setCallback(aLambdaS900S0100000_16);
            xmojiPrivacyHintDialogFragment.show(getSupportFragmentManager(), "XmojiPrivacyHintDialog");
            return;
        }
        if (bool != null) {
            zLJ = bool.booleanValue();
        } else {
            zLJ = CreativePermissionManager.LJ(7, this);
        }
        if (!zLJ) {
            String[] strArr = this.j;
            CreativePermissionManager.LJJII(this, strArr, 7, new ALambdaS900S0100000_16(this, 1178), new ALambdaS896S0100000_12(this, 1112), new ALambdaS485S0200000_12(strArr, this, 398));
            return;
        }
        Intent intent = new Intent(this, (Class<?>) XmojiFaceRecordActivity.class);
        intent.putExtras(getIntent());
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
        finish();
        overridePendingTransition(0, 0);
    }
}
