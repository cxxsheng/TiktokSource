package com.ss.android.ugc.aweme.ecommerce;

import X.AbstractActivityC706820RhF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1DRD;
import X.C2317371Fga;
import Y.ACListenerS543S0100000_16;
import Y.ACListenerS5S0310000_16;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.ecommerce.ECommerceRecordActivity;
import com.ss.android.ugc.aweme.ecommerce.ECommerceRecordPermissionActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ECommerceRecordPermissionActivity extends AbstractActivityC706820RhF {
    public static final String[] j = new String[0];

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eco1.eco11", "com_ss_android_ugc_aweme_ecommerce_ECommerceRecordPermissionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.eco1.eco11", "com_ss_android_ugc_aweme_ecommerce_ECommerceRecordPermissionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() throws Resources.NotFoundException {
        boolean z;
        String str;
        Resources resources = getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "config_showNavigationBar", "bool", "android");
        int dimensionPixelSize = 0;
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            z = resources.getBoolean(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            z = false;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"qemu.hw.mainkeys"});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eco1.uti.cor11", "chdevhanavbar", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!ProfileManager.VERSION.equals(str)) {
            if (!"0".equals(str)) {
                if (z) {
                }
            }
            Resources resources2 = getResources();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, "navigation_bar_height", "dimen", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 > 0) {
                dimensionPixelSize = resources2.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2);
            }
        }
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        int iLJIIIIZZ = aVScreenAdaptPresenter.LJIIIIZZ();
        if (iLJIIIIZZ != 0 && dimensionPixelSize != iLJIIIIZZ) {
            AVScreenAdaptPresenter.LIZIZ.storeInt("key_navibar_height", dimensionPixelSize);
            aVScreenAdaptPresenter.LJFF(dimensionPixelSize);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ECommerceRecordPermissionActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        super.onCreate(bundle);
        C2317371Fga.LJ();
        w4(j, new ECommerceRecordPermissionActivity$onCreate$isPermissionsGranted$2(this));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECommerceRecordPermissionActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void w4(final String[] strArr, final Function1<? super Context, Boolean> function1) {
        if (function1.invoke(this).booleanValue()) {
            Intent intent = new Intent(this, (Class<?>) ECommerceRecordActivity.class);
            intent.putExtras(getIntent());
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intent, 1234);
        } else {
            CreativePermissionManager.LJJIIJ();
            CreativePermissionManager.LJJI(this, strArr, 6, new PermissionResultListener() { // from class: X.0QaM
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    if (grantedList.isEmpty() && deniedList.isEmpty()) {
                        return;
                    }
                    if (!deniedList.isEmpty()) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ECommerceRecordPermissionActivity$checkPermissionAndRecord$2_onResult");
                        final ECommerceRecordPermissionActivity eCommerceRecordPermissionActivity = this.a;
                        final String[] strArr2 = strArr;
                        final Function1<Context, Boolean> function12 = function1;
                        transmitHandler.post(new Runnable() { // from class: X.0QaN
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                eCommerceRecordPermissionActivity.v4(strArr2, function12);
                            }
                        });
                        return;
                    }
                    ECommerceRecordPermissionActivity eCommerceRecordPermissionActivity2 = this.a;
                    eCommerceRecordPermissionActivity2.getClass();
                    Intent intent2 = new Intent(eCommerceRecordPermissionActivity2, (Class<?>) ECommerceRecordActivity.class);
                    intent2.putExtras(eCommerceRecordPermissionActivity2.getIntent());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(eCommerceRecordPermissionActivity2, intent2, 1234);
                }
            });
        }
    }

    public final void v4(String[] strArr, Function1<? super Context, Boolean> function1) {
        boolean zLJIJI = CreativePermissionManager.LJIJI(this, strArr);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = getString(R.string.__res_0x7f1129a8);
        c1drd.LIZ(getString(R.string.__res_0x7f110cca), new ACListenerS543S0100000_16(this, 1));
        c1drd.LIZIZ(getString(R.string.__res_0x7f111e64), new ACListenerS5S0310000_16(zLJIJI, (boolean) this, (ECommerceRecordPermissionActivity) strArr, (String[]) function1, (Function1<? super Context, Boolean>) 0));
        c1drd.LIZ.LJIJJLI = new DialogInterface.OnCancelListener() { // from class: X.0QaP
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.finish();
            }
        };
        CreativeStyleDialogFactory.LIZ(this, 1601, c1drd).show();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ECommerceRecordPermissionActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 1234) {
            setResult(i2, intent);
            finish();
        }
        SceneContextTracker.pop(zPush);
    }
}
