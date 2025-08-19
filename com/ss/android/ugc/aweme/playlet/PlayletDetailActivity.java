package com.ss.android.ugc.aweme.playlet;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1298800jnH;
import X.C1697100u9h;
import X.InterfaceC1697150u9m;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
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
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.SeriesMobParams;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesDetailFragment;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PlayletDetailActivity extends AmeSSActivity {
    public static final /* synthetic */ int b = 0;
    public boolean a;

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        this.a = true;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.Transparent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        MobTracker.INSTANCE.removeMobContext("playlet_detail");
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

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        int i;
        Resources resources = super.getResources();
        if (this.a) {
            if (TiktokSkinHelper.isNightMode()) {
                i = -419430401;
            } else {
                i = -15329245;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextPrimary) != i) {
                this.a = false;
                TiktokSkinHelper.supportResourceNightMode(resources, true);
            }
        }
        Intrinsics.checkNotNull(resources);
        return resources;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.PlayletDetailActivity", "com_ss_android_ugc_aweme_playlet_PlayletDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pla2.PlayletDetailActivity", "com_ss_android_ugc_aweme_playlet_PlayletDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String stringExtra;
        IEntertainApiMobService iEntertainApiMobService;
        Bundle extras;
        String name = PlayletDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        Bundle extras2 = null;
        if (intent != null && (extras = intent.getExtras()) != null) {
            string = extras.getString("playlet_id");
        } else {
            string = null;
        }
        C1298800jnH.LIZIZ(string, "series_detail_page").LIZIZ();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2825);
        if (MobExp.LIZ()) {
            Intent intent2 = getIntent();
            C1697100u9h c1697100u9h = EnterData.Companion;
            if (intent2 != null) {
                stringExtra = intent2.getStringExtra("initial_data");
            } else {
                stringExtra = null;
            }
            if (!(stringExtra instanceof String)) {
                stringExtra = null;
            }
            c1697100u9h.getClass();
            EnterData enterDataLIZ = C1697100u9h.LIZ(stringExtra);
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
                iEntertainApiMobService.LJIL("playlet_detail", enterDataLIZ);
            }
        } else {
            MobTracker.INSTANCE.getClass();
            Iterator<T> it = MobTracker.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((InterfaceC1697150u9m) it.next()).key(), "general_search")) {
                        SeriesMobParams seriesMobParams = new SeriesMobParams("playlet_detail");
                        MobTracker.INSTANCE.getClass();
                        MobTracker.LIZIZ(seriesMobParams);
                        break;
                    }
                } else {
                    MobTracker mobTracker = MobTracker.INSTANCE;
                    AFLambdaS386S0000000_28 aFLambdaS386S0000000_28 = AFLambdaS386S0000000_28.get$arr$(BuildConfig.VERSION_CODE);
                    mobTracker.getClass();
                    MobTracker.LJIIIZ("playlet_detail", aFLambdaS386S0000000_28);
                    break;
                }
            }
        }
        Intent intent3 = getIntent();
        if (intent3 != null) {
            extras2 = intent3.getExtras();
        }
        SeriesDetailFragment seriesDetailFragment = new SeriesDetailFragment();
        seriesDetailFragment.setArguments(extras2);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.tn6, seriesDetailFragment);
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PlayletDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
