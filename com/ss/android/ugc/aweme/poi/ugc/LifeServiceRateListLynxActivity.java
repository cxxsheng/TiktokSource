package com.ss.android.ugc.aweme.poi.ugc;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1490330omC;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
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
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.utils.ScreenShotHelper;
import com.ss.android.ugc.aweme.routercheck.SchemaCheckUtil;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;

/* loaded from: classes22.dex */
public final class LifeServiceRateListLynxActivity extends AmeSSActivity {
    public PoiBundle a;
    public Long b;
    public String c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 561));

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        String[] strArr = ScreenShotHelper.LIZ;
        ScreenShotHelper.LJ((C1490330omC) this.d.getValue());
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.LifeServiceRateListLynxActivity", "com_ss_android_ugc_aweme_poi_ugc_LifeServiceRateListLynxActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.u.LifeServiceRateListLynxActivity", "com_ss_android_ugc_aweme_poi_ugc_LifeServiceRateListLynxActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        PoiBundle poiBundle;
        long jElapsedRealtime;
        String name = LifeServiceRateListLynxActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2970);
        Serializable serializableExtra = getIntent().getSerializableExtra("poi_bundle");
        String str = null;
        if (serializableExtra instanceof PoiBundle) {
            poiBundle = (PoiBundle) serializableExtra;
        } else {
            poiBundle = null;
        }
        this.a = poiBundle;
        this.b = Long.valueOf(getIntent().getLongExtra("activity_create_timestamp", SystemClock.elapsedRealtime()));
        String stringExtra = getIntent().getStringExtra("life_service_rate_list_router_url");
        if (stringExtra != null) {
            SchemaCheckUtil.LIZ(stringExtra);
            str = stringExtra;
        }
        this.c = str;
        if (getSupportFragmentManager().findFragmentByTag("LIFE_SERVICE_RATE_LIST_LYNX_FRAGMENT") == null) {
            Bundle bundle2 = new Bundle();
            Long l = this.b;
            if (l != null) {
                jElapsedRealtime = l.longValue();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            bundle2.putLong("activity_create_timestamp", jElapsedRealtime);
            bundle2.putString("life_service_rate_list_router_url", this.c);
            bundle2.putSerializable("poi_bundle", this.a);
            LifeServiceRateListLynxFragment.Companion.getClass();
            LifeServiceRateListLynxFragment lifeServiceRateListLynxFragment = new LifeServiceRateListLynxFragment();
            lifeServiceRateListLynxFragment.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id._3qu_res_0x7f0ac104, lifeServiceRateListLynxFragment, "LIFE_SERVICE_RATE_LIST_LYNX_FRAGMENT");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.Transparent);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
        String[] strArr = ScreenShotHelper.LIZ;
        ScreenShotHelper.LIZ((C1490330omC) this.d.getValue());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LifeServiceRateListLynxActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
