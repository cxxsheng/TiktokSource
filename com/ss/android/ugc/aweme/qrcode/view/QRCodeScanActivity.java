package com.ss.android.ugc.aweme.qrcode.view;

import X.C00E4;
import X.C1224360hrD;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2329561G0p;
import X.C2360451HLk;
import X.C3121012u;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.qrcode.data.BusinessInfoConfig;
import com.ss.android.ugc.aweme.qrcode.data.TargetFragment;
import com.ss.android.ugc.aweme.qrcode.utils.ScanLoggerImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class QRCodeScanActivity extends AmeSSActivity {
    public static final /* synthetic */ int i = 0;
    public FrameLayout a;
    public View b;
    public TargetFragment c;
    public String d;
    public ScanFragment e;
    public TargetFragment f;
    public Bundle g;
    public final ActivityStack.OnAppBackGroundListener h;

    public QRCodeScanActivity() {
        BtmSDK.INSTANCE.registerPageClass(QRCodeScanActivity.class, "a1128.b6638", true);
        this.h = new ActivityStack.OnAppBackGroundListener() { // from class: X.0hrF
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                if (this.a.c != TargetFragment.SCAN) {
                    return;
                }
                C1HKV.LJ();
                if (!C112O.LIZJ.getDisableQrPermissionCheck() && ContextCompat.checkSelfPermission(this.a, "android.permission.CAMERA") != 0 && !this.a.isFinishing()) {
                    this.a.finish();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ActivityStack.removeAppBackGroundListener(this.h);
        C2360451HLk c2360451HLk = C2360451HLk.LIZIZ;
        c2360451HLk.getClass();
        C2360451HLk.LIZJ.LIZJ("扫码流程结束 -> 退出扫码页QRCodeScanActivity");
        c2360451HLk.LIZIZ();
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

    public final void X3() {
        Bundle bundle = this.g;
        C2360451HLk.LIZIZ.getClass();
        C2360451HLk.LIZJ.LIZJ("权限通过，相机服务开始加载");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this);
        asyncServiceAsyncSpi.execute(new ALambdaS499S0200000_26(this, bundle, 44)).onFailure(AFLambdaS384S0000000_26.get$arr$(70));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.v.QRCodeScanActivity", "com_ss_android_ugc_aweme_qrcode_view_QRCodeScanActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.qr.v.QRCodeScanActivity", "com_ss_android_ugc_aweme_qrcode_view_QRCodeScanActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ScanFragment scanFragment;
        String str;
        String str2;
        if (C3121012u.LIZ) {
            if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
                finish();
                return;
            } else {
                super.onBackPressed();
                return;
            }
        }
        TargetFragment targetFragment = this.c;
        TargetFragment targetFragment2 = this.f;
        if (targetFragment == targetFragment2) {
            if (targetFragment == TargetFragment.SCAN && (scanFragment = this.e) != null && !scanFragment.A && scanFragment.x && (str = scanFragment.y) != null && str.length() > 0 && (str2 = scanFragment.z) != null && str2.length() > 0) {
                String str3 = scanFragment.z;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                String str5 = scanFragment.y;
                if (str5 != null) {
                    str4 = str5;
                }
                scanFragment.switchToFragment(str3, str4);
                scanFragment.x = false;
                scanFragment.y = null;
                scanFragment.z = null;
                return;
            }
            finish();
            return;
        }
        if (targetFragment2 != TargetFragment.SCAN) {
            return;
        }
        X3();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        Serializable serializableExtra;
        TargetFragment targetFragment;
        Serializable serializableExtra2;
        TargetFragment targetFragment2;
        Bundle extras;
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        ViewGroup.LayoutParams layoutParams;
        String name = QRCodeScanActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (!C00E4.LIZ && bundle != null) {
            finish();
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0148);
        this.a = (FrameLayout) findViewById(R.id.u_7);
        this.b = findViewById(R.id.u_8);
        ViewUtils.LJIIL(this);
        View view = this.b;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtils.getStatusBarHeight(this);
        }
        Intent intent = getIntent();
        Boolean boolValueOf = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("enter_from");
        } else {
            stringExtra = null;
        }
        this.d = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            serializableExtra = intent2.getSerializableExtra("target_fragment");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof TargetFragment) {
            targetFragment = (TargetFragment) serializableExtra;
        } else {
            targetFragment = null;
        }
        this.c = targetFragment;
        Intent intent3 = getIntent();
        if (intent3 != null) {
            serializableExtra2 = intent3.getSerializableExtra("target_fragment");
        } else {
            serializableExtra2 = null;
        }
        if (serializableExtra2 instanceof TargetFragment) {
            targetFragment2 = (TargetFragment) serializableExtra2;
        } else {
            targetFragment2 = null;
        }
        this.f = targetFragment2;
        Intent intent4 = getIntent();
        if (intent4 != null) {
            extras = intent4.getExtras();
        } else {
            extras = null;
        }
        this.g = extras;
        C2360451HLk.LIZIZ.getClass();
        ScanLoggerImpl scanLoggerImpl = C2360451HLk.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("进入扫码页, enterFrom=");
        sb.append(this.d);
        scanLoggerImpl.LIZJ(StringBuilderCache.release(sb));
        BusinessInfoConfig.LIZ();
        TargetFragment targetFragment3 = this.c;
        if (targetFragment3 == null || C1224360hrD.LIZ[targetFragment3.ordinal()] == 1) {
            X3();
        } else {
            X3();
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LLIILZL();
            boolValueOf = Boolean.valueOf(C2329561G0p.LIZ.hasPluginLoaded());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
            iLiveVideoFloatWindowService.stopShowNow();
        }
        ActivityStack.addAppBackGroundListener(this.h);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), QRCodeScanActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        Fragment fragmentFindFragmentByTag;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("QRCodeScanActivity");
        }
        super.onActivityResult(i2, i3, intent);
        if (i2 == 101 && (fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("scan_fragment")) != null) {
            fragmentFindFragmentByTag.onActivityResult(i2, i3, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
