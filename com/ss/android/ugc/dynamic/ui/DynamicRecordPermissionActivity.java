package com.ss.android.ugc.dynamic.ui;

import X.AbstractActivityC706820RhF;
import X.C0TRM;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1339650krA;
import X.C2268221DjV;
import X.C2317371Fga;
import X.HandlerC285100Azh;
import X.InterfaceC497690JWy;
import Y.AObjectS307S0100000_16;
import Y.AObjectS494S0100000_12;
import Y.ARunnableS151S0200000_12;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.dynamic.utils.DynamicToolsHelperKt;
import com.ss.android.ugc.dynamic.utils.PerformanceHelper;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class DynamicRecordPermissionActivity extends AbstractActivityC706820RhF {
    public static final /* synthetic */ int l = 0;
    public final HandlerC285100Azh j;
    public int k;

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

    public DynamicRecordPermissionActivity() {
        HandlerC285100Azh handlerC285100Azh = new HandlerC285100Azh(this);
        QmiHandler.setName2(handlerC285100Azh, "DynamicRecordPermissionActivity_<init>_handler");
        this.j = handlerC285100Azh;
        this.k = -1;
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(0);
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.dy.ui.DynamicRecordPermissionActivity", "com_ss_android_ugc_dynamic_ui_DynamicRecordPermissionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.dy.ui.DynamicRecordPermissionActivity", "com_ss_android_ugc_dynamic_ui_DynamicRecordPermissionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, intent, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            getIntent();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, bundle);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, getIntent(), bundle);
        }
        this.k = getIntent().getIntExtra("dynamic_record_scene", -1);
        if (C2268221DjV.LIZ().LJIILLIIL().needLoginBeforeRecord()) {
            CreativeLoginDSLKt.LIZ(new AObjectS307S0100000_16(this, 22));
        } else {
            v4(this);
        }
    }

    public final void w4(List<Bundle> list) {
        PerformanceHelper.LIZ = SystemClock.elapsedRealtime();
        RecordTaskManager.LIZIZ(C2268221DjV.LIZ().LJIIJJI().LIZLLL());
        Intent intent = getIntent();
        if (list != null) {
            Iterator<Bundle> it = list.iterator();
            while (it.hasNext()) {
                intent.putExtras(it.next());
            }
        }
        DynamicToolsHelperKt.LIZJ(intent);
        C0TRM.LJIIIIZZ(intent);
        intent.setComponent(new ComponentName(this, (Class<?>) DynamicVideoRecordActivity.class));
        this.j.LJI(new ARunnableS151S0200000_12(this, intent, 2));
    }

    public final void v4(Activity activity) {
        AObjectS494S0100000_12 aObjectS494S0100000_12 = new AObjectS494S0100000_12(this, 12);
        if (C2317371Fga.LJIJI.isTeenModeOn()) {
            CreativeStyleToastFactory.LIZJ(activity.getApplicationContext(), activity.getString(R.string.__res_0x7f1188ca));
            finish();
            return;
        }
        boolean booleanExtra = activity.getIntent().getBooleanExtra("extra_recreate_record_activity", false);
        if (((C1339650krA) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).xRtcSDKAbilityService()).LIZ()) {
            CreativeStyleToastFactory.LIZJ(activity.getApplicationContext(), activity.getString(R.string.__res_0x7f1124ac));
            finish();
            return;
        }
        if (C2317371Fga.LJFF()) {
            CreativeStyleToastFactory.LIZJ(activity.getApplicationContext(), activity.getString(R.string.__res_0x7f1174fe));
            finish();
            return;
        }
        if (C2268221DjV.LIZ().LJIILLIIL().isRecording() && !booleanExtra) {
            InterfaceC497690JWy interfaceC497690JWy = C2317371Fga.LJIJI;
            if (interfaceC497690JWy != null && interfaceC497690JWy.getCurrentUser() != null && interfaceC497690JWy.getCurrentUser().LIZ()) {
                CreativeStyleToastFactory.LIZJ(activity.getApplicationContext(), activity.getString(R.string.__res_0x7f1174fe));
            } else {
                CreativeStyleToastFactory.LIZJ(activity.getApplicationContext(), activity.getString(R.string.__res_0x7f1132d6));
            }
            finish();
            return;
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && orNull.publishService().checkIsAlreadyPublished(activity)) {
            aObjectS494S0100000_12.invoke();
        } else {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
