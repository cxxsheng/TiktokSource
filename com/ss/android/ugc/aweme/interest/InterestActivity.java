package com.ss.android.ugc.aweme.interest;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2268951Dkg;
import X.C853480XTj;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.interest.InterestActivity;
import com.ss.android.ugc.aweme.interest.model.InterestPageParam;
import com.ss.android.ugc.aweme.interest.quick.InterestPageRootModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.NavigationBarColorCaller;
import com.ss.android.ugc.aweme.utils.StatusBarColorCaller;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class InterestActivity extends AppCompatActivity {
    public static final /* synthetic */ int d = 0;
    public final QUIManager a = new QUIManager();
    public InterestPageParam b;
    public InterestLaunchParam c;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.a.unbind(InterestPageRootModule.class);
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, R.anim.slide_in_left, R.anim.slide_out_right);
        } else {
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        }
    }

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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.int27.InterestActivity", "com_ss_android_ugc_aweme_interest_InterestActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.int27.InterestActivity", "com_ss_android_ugc_aweme_interest_InterestActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putSerializable("launch_param", this.c);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        InterestLaunchParam interestLaunchParam;
        C2268951Dkg tabManager;
        Serializable serializable;
        InterestLaunchParam interestLaunchParam2;
        String name = InterestActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d158a);
        View viewFindViewById = findViewById(R.id.kpu);
        Intrinsics.checkNotNull(viewFindViewById);
        this.a.init(new InterestPageRootModule(viewFindViewById), this);
        Serializable serializableExtra = getIntent().getSerializableExtra("launch_param");
        InterestPageParam interestPageParam = null;
        if (serializableExtra instanceof InterestLaunchParam) {
            interestLaunchParam = (InterestLaunchParam) serializableExtra;
        } else {
            interestLaunchParam = null;
        }
        this.c = interestLaunchParam;
        if (interestLaunchParam == null) {
            if (bundle != null) {
                serializable = bundle.getSerializable("launch_param");
            } else {
                serializable = null;
            }
            if (serializable instanceof InterestLaunchParam) {
                interestLaunchParam2 = (InterestLaunchParam) serializable;
            } else {
                interestLaunchParam2 = null;
            }
            this.c = interestLaunchParam2;
        }
        InterestLaunchParam interestLaunchParam3 = this.c;
        if (interestLaunchParam3 != null) {
            interestPageParam = new InterestPageParam(interestLaunchParam3.getEnterMethod(), interestLaunchParam3.getEnterFrom(), interestLaunchParam3.getEventType(), interestLaunchParam3.isMulti(), interestLaunchParam3.getInterestLabelList(), interestLaunchParam3.getTitle(), interestLaunchParam3.getDefaultLandingTab());
        }
        this.b = interestPageParam;
        if (interestPageParam != null && (tabManager = interestPageParam.getTabManager()) != null) {
            ((ArrayList) tabManager.LIZ).clear();
            int size = tabManager.LIZLLL.getInterestLabelList().size();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < size; i++) {
                arrayList.add(tabManager.LJ(i));
            }
            ((ArrayList) tabManager.LIZ).addAll(arrayList);
            ((ArrayList) tabManager.LIZIZ).clear();
            int size2 = tabManager.LIZLLL.getInterestLabelList().size();
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < size2; i2++) {
                arrayList2.add(tabManager.LIZLLL(i2));
            }
            ((ArrayList) tabManager.LIZIZ).addAll(arrayList2);
        }
        TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.1Dke
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterestActivity interestActivity = this.a;
                interestActivity.a.bind(InterestPageRootModule.class, interestActivity.b);
            }
        });
        if (TiktokSkinHelper.isNightMode()) {
            C853480XTj.LIZJ(this, false, StatusBarColorCaller.INTEREST_ACTIVITY_START);
            C853480XTj.LIZ(this, ViewCompat.MEASURED_STATE_MASK, NavigationBarColorCaller.INTEREST_ACTIVITY_START, false, null);
        } else {
            C853480XTj.LIZJ(this, true, StatusBarColorCaller.INTEREST_ACTIVITY_START);
            C853480XTj.LIZ(this, -1, NavigationBarColorCaller.INTEREST_ACTIVITY_START, false, null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), InterestActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
