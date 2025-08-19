package com.ss.android.ugc.aweme.face2face.v2;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1381380lwT;
import X.C1381410lwW;
import X.C1381460lwb;
import X.C831880WdT;
import X.InterfaceC831900WdV;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceApi;
import com.ss.android.ugc.aweme.face2face.v2.F2FActivityV2;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.pad_api.experiment.PadEnableEnterpriseRotateExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes24.dex */
public final class F2FActivityV2 extends AmeSSActivity {
    public static final /* synthetic */ int e = 0;
    public boolean a;
    public final Lazy b;
    public final ActivityStack.OnAppBackGroundListener c;
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f010257, R.anim.bottom_out);
        X3();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        ActivityStack.removeAppBackGroundListener(this.c);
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

    public F2FActivityV2() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 285));
        this.c = new ActivityStack.OnAppBackGroundListener() { // from class: X.0lwf
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                this.a.X3();
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                this.a.a = false;
            }
        };
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 284));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fac1.v2.F2FActivityV2", "com_ss_android_ugc_aweme_face2face_v2_F2FActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fac1.v2.F2FActivityV2", "com_ss_android_ugc_aweme_face2face_v2_F2FActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        C1381410lwW.LIZLLL(true);
        if (C1381380lwT.LIZ() && SimpleLocationHelper.Companion.isLocationEnabled() && !this.a) {
            this.a = true;
            F2FUserViewModel f2FUserViewModel = (F2FUserViewModel) this.b.getValue();
            for (Map.Entry<String, VideoReceivingState> entry : f2FUserViewModel.u.entrySet()) {
                if (entry.getValue() != VideoReceivingState.RECEIVING) {
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(f2FUserViewModel), null, null, new F2FUserViewModel$rejectAllPendingShareVideos$1$1(entry, null), 3, null);
                    f2FUserViewModel.u.put(entry.getKey(), VideoReceivingState.FINE);
                }
            }
            f2FUserViewModel.al1(f2FUserViewModel.x, f2FUserViewModel.u);
            LocationResult locationResult = C1381460lwb.LIZIZ;
            if (locationResult == null) {
                return;
            }
            Face2FaceApi.LIZ(locationResult.getLongitude(), locationResult.getLatitude(), 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = F2FActivityV2.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.bottom_in, R.anim.__res_0x7f010257);
        super.onCreate(bundle);
        if (bundle != null) {
            super.finish();
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00f9);
        ImmersionBar.with(this).init();
        ActivityStack.addAppBackGroundListener(this.c);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.k46, (Fragment) this.d.getValue(), "F2FActivityV2");
        fragmentTransactionBeginTransaction.commit();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C831880WdT.LIZIZ(this, this, new InterfaceC831900WdV() { // from class: X.0lwe
            @Override // X.InterfaceC831900WdV
            public final void LIZ(Configuration configuration) {
                if (!PadEnableEnterpriseRotateExperiment.LIZ()) {
                    F2FActivityV2 f2FActivityV2 = this.LIZ;
                    String stringExtra = f2FActivityV2.getIntent().getStringExtra("enter_from");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    C1378620ls1.LIZ(this.LIZ.getIntent().getIntExtra("FACE_TO_FACE_ENTRANCE_INTENT_KEY", 65280), f2FActivityV2, stringExtra);
                    this.LIZ.finish();
                }
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), F2FActivityV2.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
