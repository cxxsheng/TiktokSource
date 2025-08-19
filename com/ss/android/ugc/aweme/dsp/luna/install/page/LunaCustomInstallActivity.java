package com.ss.android.ugc.aweme.dsp.luna.install.page;

import X.C1169604b5;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C12PU;
import X.C684730Qmi;
import X.C684740Qmj;
import android.app.UiModeManager;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.util.List;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LunaCustomInstallActivity extends AppCompatActivity {
    public String a = "install_before";
    public Fragment b;
    public C684740Qmj c;
    public Bundle d;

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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.ins.pag.LunaCustomInstallActivity", "com_ss_android_ugc_aweme_dsp_luna_install_page_LunaCustomInstallActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.lun.ins.pag.LunaCustomInstallActivity", "com_ss_android_ugc_aweme_dsp_luna_install_page_LunaCustomInstallActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C12PU c12pu;
        C12PU c12pu2;
        Fragment fragment = this.b;
        if (fragment != null) {
            if (fragment instanceof LunaCustomInstallingFragment) {
                LunaCustomInstallingFragment lunaCustomInstallingFragment = (LunaCustomInstallingFragment) fragment;
                if (lunaCustomInstallingFragment != null) {
                    if (System.currentTimeMillis() - lunaCustomInstallingFragment.u > 2000) {
                        lunaCustomInstallingFragment.u = System.currentTimeMillis();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), "正在安装，请稍后...", 0));
                        return;
                    }
                    lunaCustomInstallingFragment.u = System.currentTimeMillis();
                }
            } else {
                long j = 0;
                if (fragment instanceof LunaCustomInstallSuccessFragment) {
                    Bundle bundle = this.d;
                    if ((fragment instanceof C12PU) && (c12pu2 = (C12PU) fragment) != null) {
                        j = c12pu2.f;
                    }
                    MusicLoggerUtil.LJJIJIIJI(j, "return_douyin", bundle);
                } else if (fragment instanceof C684730Qmi) {
                    Bundle bundle2 = this.d;
                    if ((fragment instanceof C12PU) && (c12pu = (C12PU) fragment) != null) {
                        j = c12pu.f;
                    }
                    MusicLoggerUtil.LJJIJ(j, "return_douyin", bundle2);
                }
            }
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        super.onNewIntent(intent);
        if (intent != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "custom_install_log_extra")) != null) {
            this.d = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        }
        W3(intent);
    }

    public final void W3(Intent intent) {
        Bundle extras;
        MutableLiveData<Integer> mutableLiveData;
        if (intent != null && (extras = intent.getExtras()) != null) {
            long j = extras.getLong("custom_install_success_time", -1L);
            if (j > 0 && System.currentTimeMillis() >= j) {
                finish();
                return;
            }
            C684740Qmj c684740Qmj = this.c;
            if (c684740Qmj != null && (mutableLiveData = c684740Qmj.a) != null) {
                mutableLiveData.postValue(Integer.valueOf(extras.getInt("custom_install_status", 0)));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X3(final java.lang.String r5) {
        /*
            r4 = this;
            android.os.Looper r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            android.os.Looper r0 = android.os.Looper.myLooper()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L25
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r0)
            java.lang.String r0 = "LunaCustomInstallActivity_switchTo"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            X.0jqv r0 = new X.0jqv
            r0.<init>()
            r1.post(r0)
            return
        L25:
            androidx.fragment.app.FragmentManager r1 = r4.getSupportFragmentManager()
            java.lang.String r0 = r4.a
            androidx.fragment.app.Fragment r0 = r1.findFragmentByTag(r0)
            if (r0 == 0) goto L32
            return
        L32:
            int r1 = r5.hashCode()
            r0 = -1385348769(0xffffffffad6d415f, float:-1.3486406E-11)
            if (r1 == r0) goto L8a
            r0 = 900450407(0x35abc867, float:1.2798818E-6)
            if (r1 == r0) goto L7c
            r0 = 2034938690(0x794ab342, float:6.5779984E34)
            if (r1 != r0) goto L98
            java.lang.String r0 = "install_fail"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L98
            X.0Qmi r3 = new X.0Qmi
            r3.<init>()
        L52:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            android.os.Bundle r1 = r4.d
            if (r1 == 0) goto L60
            java.lang.String r0 = "custom_install_log_extra"
            r2.putBundle(r0, r1)
        L60:
            r3.setArguments(r2)
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            androidx.fragment.app.FragmentTransaction r1 = r0.beginTransaction()
            java.lang.String r0 = "beginTransaction(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = 2131371357(0x7f0a255d, float:1.8362746E38)
            r1.replace(r0, r3)
            r1.commitNowAllowingStateLoss()
            r4.b = r3
            return
        L7c:
            java.lang.String r0 = "installing"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.dsp.luna.install.page.LunaCustomInstallingFragment r3 = new com.ss.android.ugc.aweme.dsp.luna.install.page.LunaCustomInstallingFragment
            r3.<init>()
            goto L52
        L8a:
            java.lang.String r0 = "install_success"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.dsp.luna.install.page.LunaCustomInstallSuccessFragment r3 = new com.ss.android.ugc.aweme.dsp.luna.install.page.LunaCustomInstallSuccessFragment
            r3.<init>()
            goto L52
        L98:
            androidx.fragment.app.Fragment r3 = new androidx.fragment.app.Fragment
            r3.<init>()
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.luna.install.page.LunaCustomInstallActivity.X3(java.lang.String):void");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        UiModeManager uiModeManager;
        String name = LunaCustomInstallActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "custom_install_log_extra");
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null) {
            this.d = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        }
        Object systemService = getSystemService("uimode");
        if (systemService instanceof UiModeManager) {
            uiModeManager = (UiModeManager) systemService;
        } else {
            uiModeManager = null;
        }
        if (uiModeManager != null && uiModeManager.getNightMode() == 2) {
            setTheme(R.style.__res_0x7f120564);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d010a);
        if (getWindow() != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 9216) != 9216) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 9216);
            }
        }
        if (getWindow() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
            getWindow().setStatusBarColor(0);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, "getDecorView(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2) | OpenOptimizeTakePhotoMaxH.OPTION_H);
        }
        C684740Qmj c684740Qmj = (C684740Qmj) ViewModelProviders.of(this).get(C684740Qmj.class);
        this.c = c684740Qmj;
        if (c684740Qmj != null) {
            c684740Qmj.a.observe(this, new C1169604b5(new ALambdaS912S0100000_28(this, 102)));
        }
        W3(getIntent());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LunaCustomInstallActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
