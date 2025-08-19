package com.ss.android.ugc.aweme.tools.draftui.draftbox;

import X.C0GFS;
import X.C0QNU;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1FEY;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.InterfaceC765020Tsv;
import Y.AObjectS491S0100000_9;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.UploaderService;
import com.ss.android.ugc.aweme.shortvideo.publish.SmartCompileModelSetting;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.List;
import kotlin.Lazy;

/* loaded from: classes2.dex */
public class DraftBoxActivity extends AppCompatActivity {
    public static final /* synthetic */ int b = 0;
    public DraftBoxFragment a;

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        UploadSpeedProbe.LIZJ();
    }

    public final void init() {
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ == null) {
            interfaceC765020TsvLIZ = C2317371Fga.LJJIII;
        }
        interfaceC765020TsvLIZ.LJIIZILJ().LJJIJIL();
        Lazy lazy = DraftTransManager.LIZ;
        DraftTransManager.LIZJ(C1FEY.LJ, C2268221DjV.LIZ().LIZ().getFileProvider().LJ("DraftTrans"));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        DraftBoxFragment draftBoxFragment = this.a;
        if (draftBoxFragment != null) {
            QmiHandler.removeCallbacks2(draftBoxFragment.I, draftBoxFragment.f13095J);
            DmtStatusView dmtStatusView = draftBoxFragment.h;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
            if (draftBoxFragment.C) {
                draftBoxFragment.C = false;
                draftBoxFragment.wV(false);
                draftBoxFragment.CV();
                draftBoxFragment.EV();
                return;
            }
            FragmentActivity activity = draftBoxFragment.getActivity();
            if (activity == null) {
                return;
            }
            activity.finish();
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        UploadSpeedProbe.LIZ();
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dra.dra4.DraftBoxActivity", "com_ss_android_ugc_aweme_tools_draftui_draftbox_DraftBoxActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dra.dra4.DraftBoxActivity", "com_ss_android_ugc_aweme_tools_draftui_draftbox_DraftBoxActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        SmartService smartService;
        if (SettingsManager.getInstance().getBooleanValue("enable_close_smart_compile_engine_after_init_outer", false) && (smartService = (SmartService) SmartCompileModelSetting.LIZ.getValue()) != null) {
            smartService.LIZLLL("close", null);
        }
        super.onDestroy();
        IExternalService.Companion.getOrDefault().publishService().startCacheTask();
        ImmersionBar.with(this).destroy();
        C2317371Fga.LJJIII.LJLL().LIZIZ().LIZLLL();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C0QNU.LIZ("draft_box_page");
        if (!IExternalService.Companion.isInjected()) {
            C1G59.LIZLLL(C0GFS.LIZIZ, "edit", "dylite plugin is not loaded in DraftBoxActivity");
            finish();
            return;
        }
        new AObjectS491S0100000_9(this, 2);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0133);
        init();
        DraftBoxFragment draftBoxFragment = (DraftBoxFragment) getSupportFragmentManager().findFragmentById(R.id.hkp);
        this.a = draftBoxFragment;
        if (draftBoxFragment == null) {
            this.a = new DraftBoxFragment();
            if (getIntent() != null) {
                this.a.setArguments(getIntent().getExtras());
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.hkp, this.a);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.fitsSystemWindows(true);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        UploaderService.LIZ(true);
        SmartCompileModelSetting.LIZIZ();
        C2268221DjV.LIZ().getPublishService().LJIIZILJ();
    }

    public static void W3(Context context, Bundle bundle) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) DraftBoxActivity.class);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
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
