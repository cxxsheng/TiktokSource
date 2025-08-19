package com.ss.android.ugc.aweme.cjpay;

import X.C11JZ;
import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayColorHelper;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.event.ICJReporter;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DyPayRooterActivity extends AppCompatActivity {
    public final C11JZ a;

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        CJHelper.LIZJ().i("DyPayRooterActivity", "RooterActivity finish");
        this.a.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        CJHelper.LIZJ().i("DyPayRooterActivity", "RooterActivity onBackPressed");
        this.a.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        CJHelper.LIZJ().i("DyPayRooterActivity", "RooterActivity onDestroy");
        this.a.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        CJHelper.LIZJ().i("DyPayRooterActivity", "RooterActivity onPause");
        this.a.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public DyPayRooterActivity() {
        C11JZ dyPayRooterActivityProxy;
        if (Intrinsics.areEqual(ABManager.getInstance().getStringValue(true, "awepay_android_entrance_framework_1", 31744, "0"), ProfileManager.VERSION)) {
            CJHelper.LIZJ().i("DyPayRooterActivity", "ABDyOuterPayEntranceFrameworkExp ORooterActivityProxy start");
            dyPayRooterActivityProxy = new ORooterActivityProxy(this);
        } else {
            CJHelper.LIZJ().i("DyPayRooterActivity", "ABDyOuterPayEntranceFrameworkExp DyPayRooterActivityProxy start");
            dyPayRooterActivityProxy = new DyPayRooterActivityProxy(this);
        }
        this.a = dyPayRooterActivityProxy;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        CJHelper.LIZJ().i("DyPayRooterActivity", "RooterActivity onResume");
        this.a.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RooterActivity onStop isAppBackGround=");
        sb.append(ActivityStack.isAppBackGround());
        aLogServiceLIZJ.i("DyPayRooterActivity", StringBuilderCache.release(sb));
        this.a.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.dyp", "com_ss_android_ugc_aweme_cjpay_DyPayRooterActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cjp.dyp", "com_ss_android_ugc_aweme_cjpay_DyPayRooterActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Uri data;
        ExportedComposeEntry.onExportedActivityInlet(this);
        super.onNewIntent(intent);
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RooterActivity onNewIntent, intent.data: ");
        if (intent != null) {
            data = intent.getData();
        } else {
            data = null;
        }
        sb.append(data);
        aLogServiceLIZJ.i("DyPayRooterActivity", StringBuilderCache.release(sb));
        this.a.onNewIntent(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = DyPayRooterActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RooterActivity beforeOnCreate， isReCreate: ");
        boolean z2 = true;
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        aLogServiceLIZJ.i("DyPayRooterActivity", StringBuilderCache.release(sb));
        this.a.LIZJ(bundle);
        super.onCreate(bundle);
        getWindow().setStatusBarColor(CJPayColorHelper.safeParseColor("#222222", 0));
        ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("RooterActivity onCreate， isReCreate: ");
        if (bundle == null) {
            z2 = false;
        }
        sb2.append(z2);
        aLogServiceLIZJ2.i("DyPayRooterActivity", StringBuilderCache.release(sb2));
        ICJReporter iCJReporter = (ICJReporter) CJServiceManager.INSTANCE.getService(ICJReporter.class);
        if (iCJReporter != null) {
            iCJReporter.reportCJBizModuleStart("outer_pay", null);
        }
        this.a.onCreate(bundle);
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onRestoreInstanceState(bundle, persistableBundle);
        CJHelper.LIZJ().i("DyPayRooterActivity", "onRestoreInstanceState");
        this.a.LIZIZ();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        super.onSaveInstanceState(outState, outPersistentState);
        CJHelper.LIZJ().i("DyPayRooterActivity", "RooterActivity onSaveInstanceState");
        this.a.onSaveInstanceState(outState, outPersistentState);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DyPayRooterActivity.class.getName(), null);
        }
        Boolean boolLIZ = this.a.LIZ(i);
        if (boolLIZ != null) {
            return boolLIZ.booleanValue();
        }
        return super.onKeyDown(i, keyEvent);
    }
}
