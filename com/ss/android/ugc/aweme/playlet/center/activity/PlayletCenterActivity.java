package com.ss.android.ugc.aweme.playlet.center.activity;

import X.AbstractC21647719h2;
import X.C05FR;
import X.C0Y1L;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1297230jkk;
import X.C1297240jkl;
import X.C1297660jlR;
import X.C1690690tzM;
import X.C1693260u3V;
import X.C1BQP;
import X.C2024207pd;
import X.C857520Xdj;
import X.InterfaceC1135470fXq;
import X.InterfaceC1297420jl3;
import X.InterfaceC1694430u5O;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.payment.request.ApplyCouponScene;
import com.ss.android.ugc.aweme.playlet.center.activity.PlayletCenterPageFragment;
import com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMobExtension;
import com.ss.android.ugc.aweme.playlet.center.vm.PlayletCenterViewModel;
import com.ss.android.ugc.aweme.playlet.push.PlayletCustomPushUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class PlayletCenterActivity extends DetailActivity implements InterfaceC1135470fXq {
    public static final /* synthetic */ int T1 = 0;
    public InterfaceC1297420jl3 H1;
    public String L1;
    public String P1;

    public final void d5() throws JSONException {
        super.onBackPressed();
    }

    @Override // X.InterfaceC1135470fXq
    public final String getEnterMethod() {
        return this.P1;
    }

    @Override // X.InterfaceC1135470fXq
    public final String getPreviousPage() {
        return this.L1;
    }

    public final void superFinish() {
        super.finish();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC1297420jl3 interfaceC1297420jl3 = this.H1;
        if (interfaceC1297420jl3 != null) {
            interfaceC1297420jl3.LIZ();
        }
        this.H1 = null;
    }

    @Override // X.InterfaceC1135470fXq
    public final int p2() {
        return getIntent().getIntExtra("inner_page_hashcode", 0);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        InterfaceC1297420jl3 interfaceC1297420jl3 = this.H1;
        if (interfaceC1297420jl3 != null) {
            interfaceC1297420jl3.LIZJ(new InterfaceC1694430u5O() { // from class: X.0jl1
                @Override // X.InterfaceC1694430u5O
                public final void LIZIZ() {
                    this.LIZ.superFinish();
                }
            });
        } else {
            super.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() throws JSONException {
        InterfaceC1297420jl3 interfaceC1297420jl3 = this.H1;
        if (interfaceC1297420jl3 != null) {
            interfaceC1297420jl3.LIZJ(new InterfaceC1694430u5O() { // from class: X.0jl2
                @Override // X.InterfaceC1694430u5O
                public final void LIZIZ() throws JSONException {
                    this.LIZ.d5();
                }
            });
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.cen.act.PlayletCenterActivity", "com_ss_android_ugc_aweme_playlet_center_activity_PlayletCenterActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pla2.cen.act.PlayletCenterActivity", "com_ss_android_ugc_aweme_playlet_center_activity_PlayletCenterActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe
    public final void onFeedPlayletCinemaEvent(C2024207pd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == getIntent().getIntExtra("inner_page_hashcode", 0)) {
            int i = event.LIZIZ;
            C05FR.LIZ.put(Integer.valueOf(i), event.LIZ);
            int i2 = event.LIZIZ;
            C05FR.LIZIZ.put(Integer.valueOf(i2), Boolean.TRUE);
            C1297230jkk.LIZ(this, getIntent().getBooleanExtra("need_show_top_tab", false), false, 0);
            finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        String stringExtra;
        List listSplit$default;
        String str;
        String aid;
        PlayletCustomPushUtil.LIZ.getClass();
        if (PlayletCustomPushUtil.LIZ(intent)) {
            if (intent != null && (stringExtra = intent.getStringExtra("aweme_id_list")) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stringExtra, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0)) != null && str.length() != 0) {
                Aweme awemeLJJLIIIJJI = LJJLIIIJJI();
                if (awemeLJJLIIIJJI != null) {
                    aid = awemeLJJLIIIJJI.getAid();
                } else {
                    aid = null;
                }
                if (!Intrinsics.areEqual(str, aid)) {
                    C857520Xdj.LIZ.getClass();
                    PlayletCenterViewModel playletCenterViewModel = (PlayletCenterViewModel) C857520Xdj.LJ(this, null, false).get(PlayletCenterViewModel.class);
                    playletCenterViewModel.getClass();
                    Intrinsics.checkNotNullParameter(stringExtra, "<set-?>");
                    playletCenterViewModel.F = stringExtra;
                    playletCenterViewModel.qU(null);
                }
            }
            AbstractC21647719h2 abstractC21647719h2 = this.r;
            if (abstractC21647719h2 != null && !abstractC21647719h2.isCurrentPager("page_feed")) {
                abstractC21647719h2.Il1("page_feed", C1BQP.LIZ());
            }
            PlayletCustomPushUtil.LIZLLL(intent);
        }
        super.onNewIntent(intent);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String name = PlayletCenterActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        C0Y1L.LIZIZ().LIZLLL(C1690690tzM.LIZJ());
        super.onCreate(bundle);
        getIntent().putExtra(DetailFeedMobExtension.class.getCanonicalName(), PlayletCenterMobExtension.class);
        if (!getIntent().getBooleanExtra("need_show_top_tab", false) && !getIntent().getBooleanExtra("need_scale", false)) {
            overridePendingTransition(R.anim.__res_0x7f0100e7, R.anim.__res_0x7f0100e8);
        } else {
            overridePendingTransition(R.anim.__res_0x7f01049f, R.anim.__res_0x7f0104a0);
        }
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("playlet_center_page_stream");
        Bundle extras = getIntent().getExtras();
        if (extras == null || (string = extras.getString("previous_page")) == null) {
            string = "";
        }
        c1297660jlRLIZIZ.LJI(string);
        PlayletCustomPushUtil playletCustomPushUtil = PlayletCustomPushUtil.LIZ;
        Intent intent = getIntent();
        playletCustomPushUtil.getClass();
        if (PlayletCustomPushUtil.LIZ(intent)) {
            PlayletCustomPushUtil.LIZLLL(getIntent());
            PlayletCustomPushUtil.LJFF(getIntent());
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final DetailFragment h4(FeedParam param) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String str;
        String string9;
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC1297420jl3 interfaceC1297420jl3LJIILL = C1693260u3V.LIZIZ.LJIILL(null, param, this);
        this.H1 = interfaceC1297420jl3LJIILL;
        if (interfaceC1297420jl3LJIILL != null) {
            interfaceC1297420jl3LJIILL.LIZIZ(ApplyCouponScene.SeriesCenterEnter, Boolean.TRUE, ApplyCouponScene.SeriesCenterLeave);
        }
        param.setEventType("playlet_center_page_stream");
        param.setEnterFrom("playlet_center_page_stream");
        Bundle extras = getIntent().getExtras();
        String str2 = "";
        if (extras == null || (string = extras.getString("previous_page")) == null) {
            string = "";
        }
        param.setPreviousPage(string);
        HashMap<String, String> extra = param.extra;
        Intrinsics.checkNotNullExpressionValue(extra, "extra");
        Bundle extras2 = getIntent().getExtras();
        if (extras2 == null || (string2 = extras2.getString("enter_method")) == null) {
            string2 = "";
        }
        extra.put("enter_method", string2);
        HashMap<String, String> extra2 = param.extra;
        Intrinsics.checkNotNullExpressionValue(extra2, "extra");
        Bundle extras3 = getIntent().getExtras();
        if (extras3 == null || (string3 = extras3.getString("force_insert_source")) == null) {
            string3 = "";
        }
        extra2.put("force_insert_source", string3);
        HashMap<String, String> extra3 = param.extra;
        Intrinsics.checkNotNullExpressionValue(extra3, "extra");
        Bundle extras4 = getIntent().getExtras();
        if (extras4 == null || (string4 = extras4.getString("from")) == null) {
            string4 = "";
        }
        extra3.put("from", string4);
        HashMap<String, String> extra4 = param.extra;
        Intrinsics.checkNotNullExpressionValue(extra4, "extra");
        Bundle extras5 = getIntent().getExtras();
        if (extras5 == null || (string5 = extras5.getString("aweme_id_list")) == null) {
            string5 = "";
        }
        extra4.put("aweme_id_list", string5);
        HashMap<String, String> extra5 = param.extra;
        Intrinsics.checkNotNullExpressionValue(extra5, "extra");
        Bundle extras6 = getIntent().getExtras();
        if (extras6 == null || (string6 = extras6.getString("transfer_params")) == null) {
            string6 = "";
        }
        extra5.put("transfer_params", string6);
        HashMap<String, String> extra6 = param.extra;
        Intrinsics.checkNotNullExpressionValue(extra6, "extra");
        Bundle extras7 = getIntent().getExtras();
        if (extras7 == null || (string7 = extras7.getString("biz_param")) == null) {
            string7 = "";
        }
        extra6.put("biz_param", string7);
        HashMap<String, String> extra7 = param.extra;
        Intrinsics.checkNotNullExpressionValue(extra7, "extra");
        Bundle extras8 = getIntent().getExtras();
        if (extras8 == null || (string8 = extras8.getString("with_sky_view_open")) == null) {
            string8 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        extra7.put("with_sky_view_open", string8);
        HashMap<String, String> extra8 = param.extra;
        Intrinsics.checkNotNullExpressionValue(extra8, "extra");
        if (getIntent().getBooleanExtra("need_show_top_tab", false)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        extra8.put("need_show_top_tab", str);
        HashMap<String, String> extra9 = param.extra;
        Intrinsics.checkNotNullExpressionValue(extra9, "extra");
        Bundle extras9 = getIntent().getExtras();
        if (extras9 != null && (string9 = extras9.getString("install_name")) != null) {
            str2 = string9;
        }
        extra9.put("install_name", str2);
        this.P1 = param.extra.get("enter_method");
        this.L1 = param.getPreviousPage();
        Bundle bundle = new Bundle();
        bundle.putBoolean("hide_top_bar", true);
        bundle.putSerializable("feed_param", param);
        DetailFragment detailFragment = new DetailFragment() { // from class: X.0LhQ
            public static final /* synthetic */ int H = 0;

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/playlet/center/activity/PlayletCenterFragment";
            }

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "PlayletCenterFragment";
            }

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment
            public final C858730Xfg BV() {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                C2209381BSj c2209381BSj = C2209211BRs.LIZ(fragmentActivityRequireActivity).g;
                c2209381BSj.LIZIZ(0, "page_root", "page_feed", true, true);
                c2209381BSj.LIZIZ(1, "page_root", "page_profile", true, false);
                C858730Xfg c858730Xfg = new C858730Xfg();
                c858730Xfg.LIZIZ(PlayletCenterPageFragment.class, "page_feed", 0, 1.0f, getArguments());
                c858730Xfg.LIZ(null, "page_profile", C19512111Fk.LIZIZ.getProfilePageClass());
                return c858730Xfg;
            }
        };
        detailFragment.setArguments(bundle);
        return detailFragment;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PlayletCenterActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
