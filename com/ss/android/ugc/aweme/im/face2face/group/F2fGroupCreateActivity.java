package com.ss.android.ugc.aweme.im.face2face.group;

import X.AnonymousClass1164;
import X.C1232740i4j;
import X.C1232750i4k;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C358901Ku;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fGroupCreateActivity extends AmeSSActivity {
    public static final /* synthetic */ int c = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 378));
    public ImmersionBar b;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar immersionBar = this.b;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.fac1.gr.F2fGroupCreateActivity", "com_ss_android_ugc_aweme_im_face2face_group_F2fGroupCreateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.fac1.gr.F2fGroupCreateActivity", "com_ss_android_ugc_aweme_im_face2face_group_F2fGroupCreateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Bundle extras;
        String name = F2fGroupCreateActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (AnonymousClass1164.LIZIZ.LJIILIIL() && SimpleLocationHelper.Companion.isLocationPermissionsGranted()) {
            RelationService.INSTANCE.f2fService().f2fService();
            if (!C358901Ku.LIZ()) {
                super.finish();
                return;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d12d1);
            EnterF2fParams enterF2fParams = (EnterF2fParams) this.a.getValue();
            EnterF2fParams.Companion.getClass();
            enterF2fParams.setCallback(EnterF2fParams.enterF2fCallback);
            EnterF2fParams.enterF2fCallback = null;
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarView(R.id.h5u);
            if (((EnterF2fParams) this.a.getValue()).isUiForHLG()) {
                immersionBarWith.fitsSystemWindows(false);
            } else {
                immersionBarWith.statusBarColor(R.color.TextReverse);
            }
            this.b = immersionBarWith;
            immersionBarWith.init();
            C1232750i4k c1232750i4kLIZ = C1232740i4j.LIZ(this);
            String enterFrom = ((EnterF2fParams) this.a.getValue()).getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            c1232750i4kLIZ.getClass();
            c1232750i4kLIZ.a = enterFrom;
            ((EnterF2fParams) this.a.getValue()).getGroupTaskInfo();
            Intent intent = getIntent();
            if (intent != null && (extras = intent.getExtras()) != null) {
                extras.getString("ticket");
            }
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (supportFragmentManager == null || (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) == null) {
                return;
            }
            EnterF2fParams params = (EnterF2fParams) this.a.getValue();
            Intrinsics.checkNotNullParameter(params, "params");
            if (params.getExtMobParams() == null) {
                HashMap<String, String> map = new HashMap<>();
                map.put("enter_time", String.valueOf(System.currentTimeMillis()));
                params.setExtMobParams(map);
            } else {
                HashMap<String, String> extMobParams = params.getExtMobParams();
                Intrinsics.checkNotNull(extMobParams);
                String string = FormatExtensionKtKt.getString(extMobParams, "enter_time");
                if (string == null || string.length() == 0) {
                    HashMap<String, String> extMobParams2 = params.getExtMobParams();
                    Intrinsics.checkNotNull(extMobParams2);
                    extMobParams2.put("enter_time", String.valueOf(System.currentTimeMillis()));
                }
            }
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("enter_params", params);
            F2fGroupCreateFragment f2fGroupCreateFragment = new F2fGroupCreateFragment();
            f2fGroupCreateFragment.setArguments(bundle2);
            fragmentTransactionBeginTransaction.replace(R.id.iy7, f2fGroupCreateFragment);
            fragmentTransactionBeginTransaction.commit();
            return;
        }
        IMLog iMLog = IMLog.LIZ;
        super.finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), F2fGroupCreateActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
