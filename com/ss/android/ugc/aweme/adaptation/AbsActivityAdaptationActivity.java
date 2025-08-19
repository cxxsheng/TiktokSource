package com.ss.android.ugc.aweme.adaptation;

import X.C1254810ieK;
import X.C2268221DjV;
import X.C2274461DtZ;
import X.C812490VnI;
import X.InterfaceC765180TtB;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCHandleActivityMethods;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.album.MvChoosePhotoActivity;
import com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity;
import com.ss.android.ugc.aweme.property.ToolSingleCreationDebugForceCheck;
import com.ss.android.ugc.aweme.setting.ABFrescoColorModeOpt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import java.util.List;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes11.dex */
public abstract class AbsActivityAdaptationActivity extends SCreationPreventionActivity {
    public boolean b;
    public boolean c;

    public String h4() {
        return null;
    }

    public boolean isRegisterEventBus() {
        return this instanceof MvChoosePhotoActivity;
    }

    public boolean useImmerseMode() {
        return !(this instanceof AdvancedEditorActivity);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.b = true;
    }

    public int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060703);
    }

    public void setStatusBarColor() {
        getWindow().setStatusBarColor(getStatusBarColor());
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ClassLoader getClassLoader() {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            ClassLoader classLoader2 = super.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader2, "getClassLoader(...)");
            return classLoader2;
        }
        return classLoader;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus eventBus = EventBus.getDefault();
        if (isRegisterEventBus() && eventBus.isRegistered(this)) {
            eventBus.unregister(this);
        }
        super.onDestroy();
        this.c = true;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.b = false;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ada1.AbsActivityAdaptationActivity", "com_ss_android_ugc_aweme_adaptation_AbsActivityAdaptationActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        C1254810ieK.LIZ(this, getWindow().getDecorView());
        if (useImmerseMode()) {
            setStatusBarColor();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Intent intentLIZ = C2268221DjV.LIZ().LJLJI().LIZ();
        if (intentLIZ != null && intent != null) {
            intent.replaceExtras(intentLIZ);
            intent.setExtrasClassLoader(getClass().getClassLoader());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        super.setContentView(view);
        C1254810ieK.LIZ(this, getWindow().getDecorView());
        if (useImmerseMode()) {
            setStatusBarColor();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Window window;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (C2268221DjV.LIZ() == null) {
            finish();
            return;
        }
        InterfaceC765180TtB applicationService = C2268221DjV.LIZ().getApplicationService();
        h4();
        applicationService.getClass();
        C2274461DtZ.LIZIZ(this, new ALambdaS542S0200000_17(this, new C812490VnI(this), 2));
        EventBus eventBus = EventBus.getDefault();
        if (!eventBus.isRegistered(this) && isRegisterEventBus()) {
            eventBus.register(this);
        }
        SCHandleActivityMethods sCHandleActivityMethodsC4 = c4();
        if (sCHandleActivityMethodsC4 != null) {
            sCHandleActivityMethodsC4.LJFF = SingleCreationIgnoreTag.class;
        }
        boolean zBooleanValue = ((Boolean) ToolSingleCreationDebugForceCheck.LIZ.getValue()).booleanValue();
        SCHandleActivityMethods sCHandleActivityMethodsC42 = c4();
        if (sCHandleActivityMethodsC42 != null) {
            sCHandleActivityMethodsC42.LJI = zBooleanValue;
        }
        if (!ABFrescoColorModeOpt.INSTANCE.getOpt() || Build.VERSION.SDK_INT < 26 || (window = getWindow()) == null) {
            return;
        }
        window.setColorMode(1);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
    public final void a4(Throwable throwable, String str) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(throwable, "single_creation");
    }
}
