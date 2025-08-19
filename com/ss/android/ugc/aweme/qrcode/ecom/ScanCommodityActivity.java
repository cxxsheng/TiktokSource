package com.ss.android.ugc.aweme.qrcode.ecom;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1HLD;
import X.C2329561G0p;
import X.C2360451HLk;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.qrcode.QRCodeParams;
import com.ss.android.ugc.aweme.qrcode.ab.ScanCommodityActivityPadFixSettings;
import com.ss.android.ugc.aweme.qrcode.data.BusinessInfoConfig;
import com.ss.android.ugc.aweme.qrcode.ecom.view.PermissionGuideView;
import com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ScanCommodityActivity extends AmeSSActivity {
    public static final /* synthetic */ int d = 0;
    public View a;
    public final C1HLD b = new C1HLD();
    public Bundle c;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C2360451HLk.LIZIZ.LIZIZ();
    }

    public ScanCommodityActivity() {
        BtmSDKWrapper.INSTANCE.registerPageClass(ScanCommodityActivity.class, "a1128.b6638", true);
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        String fragmentTag;
        if (this.b.isAdded()) {
            C1HLD c1hld = this.b;
            PermissionGuideView permissionGuideView = c1hld.y;
            if (permissionGuideView != null && ViewExtensionsKt.isVisibile(permissionGuideView) && permissionGuideView.d == 1) {
                permissionGuideView.setState(0);
            } else {
                AbstractScanFragment abstractScanFragment = c1hld.f4976m;
                if (abstractScanFragment != null) {
                    fragmentTag = abstractScanFragment.getFragmentTag();
                } else {
                    fragmentTag = null;
                }
                if (Intrinsics.areEqual(fragmentTag, c1hld.d)) {
                    c1hld.switchToFragment(c1hld.d, c1hld.c);
                } else {
                    super.onBackPressed();
                    return;
                }
            }
        }
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.eco.ScanCommodityActivity", "com_ss_android_ugc_aweme_qrcode_ecom_ScanCommodityActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.qr.eco.ScanCommodityActivity", "com_ss_android_ugc_aweme_qrcode_ecom_ScanCommodityActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void setRequestedOrientation(int i) {
        if (((Boolean) ScanCommodityActivityPadFixSettings.LIZ.getValue()).booleanValue()) {
            X3(this, 1);
        } else {
            X3(this, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        Bundle extras;
        Serializable serializableExtra;
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        ViewGroup.LayoutParams layoutParams;
        String name = ScanCommodityActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        Intent intent = getIntent();
        Boolean boolValueOf = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("source_btm_token");
        } else {
            stringExtra = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1128.b6638", stringExtra);
        if (bundle != null) {
            finish();
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0156);
        this.a = findViewById(R.id.wux);
        ViewUtils.LJIIL(this);
        View view = this.a;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtils.getStatusBarHeight(this);
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            intent2.getStringExtra("enter_from");
        }
        Intent intent3 = getIntent();
        if (intent3 != null) {
            extras = intent3.getExtras();
        } else {
            extras = null;
        }
        this.c = extras;
        Intent intent4 = getIntent();
        if (intent4 != null) {
            serializableExtra = intent4.getSerializableExtra("extra_params");
        } else {
            serializableExtra = null;
        }
        boolean z = serializableExtra instanceof QRCodeParams;
        BusinessInfoConfig.LIZ();
        Bundle bundle2 = this.c;
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this);
        asyncServiceAsyncSpi.execute(new ALambdaS499S0200000_26(this, bundle2, 42)).onFailure(AFLambdaS384S0000000_26.get$arr$(68));
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LLIILZL();
            boolValueOf = Boolean.valueOf(C2329561G0p.LIZ.hasPluginLoaded());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
            iLiveVideoFloatWindowService.stopShowNow();
        }
    }

    public static void X3(AmeSSActivity ameSSActivity, int i) {
        if (Build.VERSION.SDK_INT == 26) {
            super.setRequestedOrientation(i);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && (ameSSActivity.getClass().getSimpleName().equals("LivePlayActivity") || ameSSActivity.getClass().getSimpleName().equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = i;
        }
        super.setRequestedOrientation(i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ScanCommodityActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ScanCommodityActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (this.b.isAdded()) {
            this.b.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
