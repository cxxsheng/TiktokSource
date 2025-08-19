package com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.ui;

import X.AbstractActivityC336610D1k;
import X.AbstractC817160Vup;
import X.C1002310c54;
import X.C1006140cBF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C16EO;
import X.C16KV;
import X.C1EAQ;
import X.C21629419e5;
import X.C2258008mF;
import X.C2282451EFk;
import X.C290930BLs;
import X.InterfaceC1477705jg;
import X.InterfaceC1512505pI;
import X.InterfaceC817150Vuo;
import Y.ACListenerS46S0100000_9;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.viewmodel.PoiStreetFeedsState;
import com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.viewmodel.PoiStreetFeedsViewModel;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS460S0000000_46;
import kotlin.jvm.internal.ALambdaS163S0400000_46;
import kotlin.jvm.internal.ALambdaS271S0300000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.ALambdaS985S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;

@Deprecated(message = "Useless, marked on 2021/1/28")
/* loaded from: classes46.dex */
public final class PoiStreetFeedActivity extends AbstractActivityC336610D1k implements InterfaceC1477705jg {
    public Map<Integer, View> b = new LinkedHashMap();
    public final lifecycleAwareLazy c;
    public final C2282451EFk d;
    public final C16KV e;
    public long f;
    public boolean g;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    public final PoiStreetFeedsViewModel X3() {
        return (PoiStreetFeedsViewModel) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        this.f = System.currentTimeMillis();
        super.onStart();
    }

    public PoiStreetFeedActivity() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PoiStreetFeedsViewModel.class);
        this.c = new lifecycleAwareLazy(this, new ALambdaS163S0400000_46(this, orCreateKotlinClass, AFLambdaS460S0000000_46.get$arr$(9), orCreateKotlinClass, 19));
        this.d = new C2282451EFk(0);
        this.e = new C16KV(this);
    }

    @Override // X.AbstractActivityC336610D1k, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        JediView.DefaultImpls.withState(this, X3(), new ALambdaS933S0100000_49(this, 214));
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_dual_card");
        eventMapBuilderNewBuilder.appendParam("poi_channel", "");
        eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("stay_time", mapBuilder);
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not1.sta9.nea.ui.PoiStreetFeedActivity", "com_ss_android_ugc_aweme_notmaintenance_staggered_nearby_ui_PoiStreetFeedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.not1.sta9.nea.ui.PoiStreetFeedActivity", "com_ss_android_ugc_aweme_notmaintenance_staggered_nearby_ui_PoiStreetFeedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewFindViewById = this.b.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.b.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Subscribe
    public final void onAnchorEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != 21) {
            return;
        }
        Aweme aweme = (Aweme) event.LIZIZ;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        JediView.DefaultImpls.withState(this, X3(), new ALambdaS271S0300000_49(aweme, intRef, this, 13));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String strLJIIJJI;
        String name = PoiStreetFeedActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        SharkMobHelper.LIZJ("unexpected_reach", "PoiStreetFeedActivity#onCreate", "", null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2667);
        ((RecyclerView) _$_findCachedViewById(R.id.ox0)).setHasFixedSize(true);
        ((RecyclerView) _$_findCachedViewById(R.id.ox0)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        ((RecyclerView) _$_findCachedViewById(R.id.ox0)).addItemDecoration(new C290930BLs());
        ((RecyclerView) _$_findCachedViewById(R.id.ox0)).setAdapter(this.e);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.title(R.string.__res_0x7f116952);
        builder.desc(R.string.__res_0x7f1169b3);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS46S0100000_9(this, 9));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(this, new ACListenerS46S0100000_9(this, 10));
        DmtStatusView.Builder builder2 = new DmtStatusView.Builder(this);
        builder2.useDefaultLoadingView();
        builder2.setEmptyViewStatus(dmtDefaultStatusBuild);
        builder2.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).setBuilder(builder2);
        Intent intent = getIntent();
        if (intent != null) {
            String str = "";
            if (intent.getStringExtra("city_code") != null) {
                C2282451EFk c2282451EFk = this.d;
                String stringExtra = intent.getStringExtra("city_code");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                c2282451EFk.getClass();
                c2282451EFk.LIZ = stringExtra;
            }
            if (intent.getStringExtra("poi_street_id") != null) {
                C2282451EFk c2282451EFk2 = this.d;
                String stringExtra2 = intent.getStringExtra("poi_street_id");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                c2282451EFk2.getClass();
                c2282451EFk2.LIZIZ = stringExtra2;
            }
            if (intent.getStringExtra("poi_street_name") != null) {
                C2282451EFk c2282451EFk3 = this.d;
                String stringExtra3 = intent.getStringExtra("poi_street_name");
                if (stringExtra3 != null) {
                    str = stringExtra3;
                }
                c2282451EFk3.getClass();
                c2282451EFk3.LIZJ = str;
            }
            this.d.LJI = intent.getDoubleExtra("poi_street_latidute", 0.0d);
            this.d.LJFF = intent.getDoubleExtra("poi_street_longitude", 0.0d);
            this.d.LIZLLL = intent.getLongExtra("poi_cover_aweme_id", 0L);
        }
        if (TextUtils.isEmpty(this.d.LIZ)) {
            C2282451EFk c2282451EFk4 = this.d;
            if (C1006140cBF.LJIIJJI().length() == 0) {
                strLJIIJJI = C1006140cBF.LIZJ();
            } else {
                strLJIIJJI = C1006140cBF.LJIIJJI();
            }
            Intrinsics.checkNotNull(strLJIIJJI);
            c2282451EFk4.getClass();
            Intrinsics.checkNotNullParameter(strLJIIJJI, "<set-?>");
            c2282451EFk4.LIZ = strLJIIJJI;
        }
        ((AbstractC817160Vup) _$_findCachedViewById(R.id.v3q)).setTitle(this.d.LIZJ);
        C16KV c16kv = this.e;
        c16kv.A = this;
        c16kv.o = new InterfaceC1512505pI() { // from class: X.1EFi
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                this.a.e.showLoadMoreLoading();
                this.a.X3().Zk1(this.a.d, null);
            }
        };
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.vt7)).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.1EFj
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                this.a.X3().al1(this.a.d, false, null);
                this.a.g = true;
            }
        });
        ((NormalTitleBar) _$_findCachedViewById(R.id.v3q)).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.1EFl
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.finish();
            }
        });
        ISubscriber.DefaultImpls.selectSubscribe$default(this, X3(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.ui.PoiStreetFeedActivity$initEvent$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((PoiStreetFeedsState) obj).getAwemeList();
            }
        }, null, new ALambdaS985S0100000_49(this, 10), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, X3(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.ui.PoiStreetFeedActivity$initEvent$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((PoiStreetFeedsState) obj).getHasMore());
            }
        }, null, new ALambdaS985S0100000_49(this, 11), 2, null);
        ISubscriber.DefaultImpls.asyncSubscribe$default(this, X3(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.ui.PoiStreetFeedActivity$initEvent$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((PoiStreetFeedsState) obj).getRefreshListener();
            }
        }, null, new ALambdaS985S0100000_49(this, 12), new ALambdaS933S0100000_49(this, 208), new ALambdaS985S0100000_49(this, 7), 2, null);
        ISubscriber.DefaultImpls.asyncSubscribe$default(this, X3(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.ui.PoiStreetFeedActivity$initEvent$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((PoiStreetFeedsState) obj).getLoadMoreListener();
            }
        }, null, new ALambdaS985S0100000_49(this, 8), new ALambdaS933S0100000_49(this, 210), new ALambdaS985S0100000_49(this, 9), 2, null);
        X3().al1(this.d, true, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PoiStreetFeedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        String aid;
        JediView.DefaultImpls.withState(this, X3(), new ALambdaS933S0100000_49(this, 213));
        Bundle bundle = new Bundle();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        bundle.putString("id", aid);
        bundle.putString("video_from", "poi_street");
        bundle.putString("enter_from", "poi_street");
        bundle.putString("refer", "homepage_fresh_feed");
        bundle.putString("poi_street_id", this.d.LIZIZ);
        bundle.putString("poi_street_name", this.d.LIZJ);
        bundle.putString("city_code", this.d.LIZ);
        bundle.putDouble("poi_street_latidute", this.d.LJI);
        bundle.putDouble("poi_street_longitude", this.d.LJFF);
        bundle.putLong("poi_cover_aweme_id", this.d.LIZLLL);
        bundle.putString("card_type", "local_area");
        bundle.putString("object_id", this.d.LIZIZ);
        if (aweme != null) {
            bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
        }
        bundle.putInt("page_type", 0);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "aweme://aweme/detail/");
        smartRouteBuildRoute.withParam(bundle);
        if (view != null) {
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
            smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
        }
        smartRouteBuildRoute.open();
    }
}
