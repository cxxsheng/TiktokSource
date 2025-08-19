package com.ss.android.ugc.aweme.poi.player.ui;

import X.AbstractActivityC1509105ok;
import X.C1002310c54;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C15X5;
import X.C15X9;
import X.C15XA;
import X.C15XE;
import X.C15XF;
import X.C20577015Wz;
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
import com.google.gson.JsonObject;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;

/* loaded from: classes38.dex */
public final class PoiDetailPlayerActivity extends AbstractActivityC1509105ok {
    public C15XE b;
    public long c;
    public int e;
    public boolean f;
    public final Set<Integer> d = new LinkedHashSet();
    public final Map<String, String> g = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.slide_out_right);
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

    @Override // X.AbstractActivityC1509105ok, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pl.ui.poi143", "com_ss_android_ugc_aweme_poi_player_ui_PoiDetailPlayerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.pl.ui.poi143", "com_ss_android_ugc_aweme_poi_player_ui_PoiDetailPlayerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        C15XF c15xfLIZLLL;
        List<C15X9> listLIZLLL;
        ImmersionBar.with(this).destroy();
        super.onDestroy();
        Pair[] pairArr = new Pair[3];
        int size = 0;
        pairArr[0] = TuplesKt.to("stay_duration", String.valueOf(System.currentTimeMillis() - this.c));
        pairArr[1] = TuplesKt.to("watch_cnt", String.valueOf(this.d.size()));
        C15XE c15xe = this.b;
        if (c15xe != null && (c15xfLIZLLL = c15xe.LIZLLL()) != null && (listLIZLLL = c15xfLIZLLL.LIZLLL()) != null) {
            size = listLIZLLL.size();
        }
        pairArr[2] = TuplesKt.to("total_cnt", String.valueOf(size));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(this.g);
        C1002310c54.LIZJ("poi_player_exit", mapMutableMapOf);
        this.d.clear();
    }

    public final void X3(long j) {
        if (!this.f) {
            this.f = true;
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(j - this.c)));
            mapMutableMapOf.putAll(this.g);
            C1002310c54.LIZJ("poi_player_fmp", mapMutableMapOf);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int iLIZIZ;
        C15XF c15xfLIZLLL;
        List<C15X9> listLIZLLL;
        C15X9 c15x9;
        C20577015Wz c20577015WzLIZLLL;
        C15XF c15xfLIZLLL2;
        List<C15X9> listLIZLLL2;
        String str;
        String name = PoiDetailPlayerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d286b);
        this.c = System.currentTimeMillis();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        int size = 0;
        immersionBarWith.autoNavigationBarDarkModeEnable(false);
        immersionBarWith.navigationBarColor(R.color.__res_0x7f0603d9);
        immersionBarWith.fitsSystemWindows(true);
        immersionBarWith.statusBarColor(R.color.Transparent);
        immersionBarWith.statusBarDarkFont(false);
        immersionBarWith.init();
        Serializable serializableExtra = getIntent().getSerializableExtra("extra_poi_detail_player_data");
        if ((serializableExtra instanceof String) && (str = (String) serializableExtra) != null) {
            try {
                C15XE c15xe = (C15XE) GsonUtil.fromJson(str, C15XE.class);
                if (c15xe != null) {
                    if (getSupportFragmentManager().findFragmentByTag("detail_player_fragment_tag") == null) {
                        C15XA c15xa = new C15XA();
                        c15xa.e = c15xe;
                        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.add(R.id.t7k, c15xa, "detail_player_fragment_tag");
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    }
                    ((LinkedHashMap) this.g).clear();
                    JsonObject jsonObjectLJII = c15xe.LJII();
                    if (jsonObjectLJII != null) {
                        C15X5 c15x5 = C15X5.LIZ;
                        Map<String, String> map = this.g;
                        AFLambdaS401S0000000_42 aFLambdaS401S0000000_42 = AFLambdaS401S0000000_42.get$arr$(96);
                        c15x5.getClass();
                        C15X5.LIZ(jsonObjectLJII, map, aFLambdaS401S0000000_42);
                    }
                } else {
                    c15xe = null;
                }
                this.b = c15xe;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.ui.poi143", "com_ss_android_ugc_aweme_poi_player_ui_PoiDetailPlayerActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("PoiPlayer", "Gson OpenMediaData error", e);
                C15X5.LIZ.getClass();
                C15X5.LIZLLL(e);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.g);
        C15XE c15xe2 = this.b;
        if (c15xe2 != null) {
            iLIZIZ = c15xe2.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        C15XE c15xe3 = this.b;
        if (c15xe3 != null && (c15xfLIZLLL2 = c15xe3.LIZLLL()) != null && (listLIZLLL2 = c15xfLIZLLL2.LIZLLL()) != null) {
            size = listLIZLLL2.size();
        }
        if (iLIZIZ < size) {
            C15XE c15xe4 = this.b;
            if (c15xe4 != null && (c15xfLIZLLL = c15xe4.LIZLLL()) != null && (listLIZLLL = c15xfLIZLLL.LIZLLL()) != null && (c15x9 = listLIZLLL.get(iLIZIZ)) != null && (c20577015WzLIZLLL = c15x9.LIZLLL()) != null) {
                String strLIZJ = c20577015WzLIZLLL.LIZJ();
                if (strLIZJ != null) {
                    linkedHashMap.put("create_source", strLIZJ);
                }
                String strLJFF = c20577015WzLIZLLL.LJFF();
                if (strLJFF != null) {
                    linkedHashMap.put("update_source", strLJFF);
                }
            }
            C1002310c54.LIZJ("enter_inner_detail_page", linkedHashMap);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PoiDetailPlayerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
