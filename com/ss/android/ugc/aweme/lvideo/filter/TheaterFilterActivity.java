package com.ss.android.ugc.aweme.lvideo.filter;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AwemeBaseActivity;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;

/* loaded from: classes14.dex */
public final class TheaterFilterActivity extends AwemeBaseActivity {
    public Map<Integer, View> f = new LinkedHashMap();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 498));

    @Override // com.ss.android.ugc.aweme.base.AwemeBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.AwemeBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AwemeBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AwemeBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.fi.TheaterFilterActivity", "com_ss_android_ugc_aweme_lvideo_filter_TheaterFilterActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lv.fi.TheaterFilterActivity", "com_ss_android_ugc_aweme_lvideo_filter_TheaterFilterActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AwemeBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        Bundle bundle2;
        String name = TheaterFilterActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (!LVTheaterLargeFontAdaptationExp.LIZ()) {
            i = R.layout.__res_0x7f0d2367;
        } else {
            i = R.layout.__res_0x7f0d2368;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, i);
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.f).get(Integer.valueOf(R.id.ryu));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.ryu);
            if (viewFindViewById != null) {
                this.f.put(Integer.valueOf(R.id.ryu), viewFindViewById);
            } else {
                viewFindViewById = null;
            }
        }
        DuxNormalTitleBar duxNormalTitleBar = (DuxNormalTitleBar) viewFindViewById;
        duxNormalTitleBar.setTitle((String) this.g.getValue());
        duxNormalTitleBar.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.0Wcu
            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onEndBtnClick(View view) {
            }

            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onBackClick(View view) {
                this.a.finish();
            }
        });
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.titleBarMarginTop(R.id.ryu);
        immersionBarWith.init();
        Intent intent = getIntent();
        if (intent == null || (bundle2 = intent.getExtras()) == null) {
            bundle2 = new Bundle();
        }
        if (getSupportFragmentManager().findFragmentById(R.id.container) == null) {
            TheaterFilterFragment theaterFilterFragment = new TheaterFilterFragment();
            theaterFilterFragment.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.container, theaterFilterFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TheaterFilterActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
