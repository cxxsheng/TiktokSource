package com.minigame.merge.miniapp.map;

import X.C08OJ;
import X.C08OM;
import X.C0JHA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C492520JDb;
import X.C492540JDd;
import X.C496360JRv;
import X.C496460JSf;
import X.InterfaceC1778430wGs;
import X.RunnableC1803180wun;
import X.RunnableC1803190wuo;
import X.RunnableC1803240wut;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS72S0100000_35;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Path;
import android.location.Location;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.location.BdpMapService;
import com.byted.mgl.merge.service.model.BdpCameraPosition;
import com.byted.mgl.merge.service.model.BdpLatLng;
import com.byted.mgl.merge.service.model.BdpLocatePointStyle;
import com.byted.mgl.merge.service.model.BdpLocation;
import com.byted.mgl.merge.service.model.BdpLocator;
import com.byted.mgl.merge.service.model.BdpMap;
import com.byted.mgl.merge.service.model.BdpPoiInfo;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.minigame.merge.miniapp.map.AppbrandChooseLocationActivity;
import com.minigame.merge.miniapp.map.widget.DraggableRecyclerView;
import com.minigame.merge.miniapp.view.loading.NewLoadingView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class AppbrandChooseLocationActivity extends C0JHA implements BdpLocator.ILocationListener {
    public Pair<Integer, ? extends BdpPoiInfo> A;
    public Pair<Integer, ? extends List<? extends BdpPoiInfo>> B;
    public RunnableC1803240wut G;
    public boolean H;
    public BdpMap l;

    /* renamed from: m, reason: collision with root package name */
    public BdpLocator f8306m;
    public View n;
    public BdpLatLng p;
    public Location q;
    public String r;
    public BdpLatLng s;

    /* renamed from: t, reason: collision with root package name */
    public BdpPoiInfo f8307t;
    public BdpLocator.ISearchTask v;
    public BdpLocator.ISearchTask w;
    public int z;
    public final String f = "AppbrandChooseLocationActivity";
    public final int g = 1;
    public final int h = 2;
    public final long i = 200;
    public final double j = 16.0d;
    public int k = 1;
    public boolean o = true;
    public final AnimatorSet u = new AnimatorSet();
    public final RunnableC1803190wuo x = new Runnable() { // from class: X.0wuo
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            final AppbrandChooseLocationActivity appbrandChooseLocationActivity = this.a;
            BdpLatLng bdpLatLng = appbrandChooseLocationActivity.s;
            if (bdpLatLng != null) {
                Intrinsics.checkNotNull(bdpLatLng);
                double d = bdpLatLng.latitude;
                BdpLatLng bdpLatLng2 = this.a.s;
                Intrinsics.checkNotNull(bdpLatLng2);
                double d2 = bdpLatLng2.longitude;
                BdpLocator.ISearchTask iSearchTask = appbrandChooseLocationActivity.v;
                if (iSearchTask != null) {
                    iSearchTask.cancel();
                }
                final BdpLatLng bdpLatLng3 = new BdpLatLng(d, d2);
                appbrandChooseLocationActivity.z++;
                appbrandChooseLocationActivity.setPoiListLoadingState(true, true);
                if (appbrandChooseLocationActivity.D) {
                    AppBrandLogger.d(appbrandChooseLocationActivity.f, "query current address, taskId: ", Integer.valueOf(appbrandChooseLocationActivity.z), Double.valueOf(d), Double.valueOf(d2));
                    BdpMap bdpMap = appbrandChooseLocationActivity.l;
                    Intrinsics.checkNotNull(bdpMap);
                    bdpMap.queryAddressNameByLatLng(bdpLatLng3, new BdpMap.RegeocodeSearchedListener(bdpLatLng3) { // from class: X.0wuq
                        public final int a;
                        public final /* synthetic */ BdpLatLng c;

                        {
                            this.c = bdpLatLng3;
                            this.a = this.b.z;
                        }

                        @Override // com.byted.mgl.merge.service.model.BdpMap.RegeocodeSearchedListener
                        public final void onRegeocodeSearchedListener(boolean z, String str, String str2) {
                            if (z) {
                                AppBrandLogger.d(this.b.f, "reGeocode result: ", str, str2, this.c);
                                BdpPoiInfo bdpPoiInfo = new BdpPoiInfo();
                                AppbrandChooseLocationActivity appbrandChooseLocationActivity2 = this.b;
                                bdpPoiInfo.distanceInMeter = (long) appbrandChooseLocationActivity2.W3(appbrandChooseLocationActivity2.s);
                                if (!TextUtils.isEmpty(str2)) {
                                    str = str2;
                                }
                                bdpPoiInfo.poiAddress = str;
                                bdpPoiInfo.latLng = this.c;
                                AppbrandChooseLocationActivity appbrandChooseLocationActivity3 = this.b;
                                appbrandChooseLocationActivity3.A = new Pair<>(Integer.valueOf(this.a), bdpPoiInfo);
                                appbrandChooseLocationActivity3.checkAndSubmitPoiListData();
                            }
                        }
                    });
                }
                appbrandChooseLocationActivity.D = true;
                AppBrandLogger.d(appbrandChooseLocationActivity.f, "query poi list, taskId: ", Integer.valueOf(appbrandChooseLocationActivity.z), Double.valueOf(d), Double.valueOf(d2));
                BdpLocator bdpLocator = appbrandChooseLocationActivity.f8306m;
                Intrinsics.checkNotNull(bdpLocator);
                appbrandChooseLocationActivity.v = bdpLocator.searchPoiListByLatLng(bdpLatLng3, 50, 0, 5000, new BdpLocator.PoiResultCallback() { // from class: X.0wur
                    public final int LIZ;

                    @Override // com.byted.mgl.merge.service.model.BdpLocator.PoiResultCallback
                    public final void onFailed() {
                    }

                    {
                        this.LIZ = this.LIZIZ.z;
                    }

                    @Override // com.byted.mgl.merge.service.model.BdpLocator.PoiResultCallback
                    public final void onSucceed(List<BdpPoiInfo> poiInfoList) {
                        Intrinsics.checkNotNullParameter(poiInfoList, "poiInfoList");
                        for (BdpPoiInfo bdpPoiInfo : poiInfoList) {
                            bdpPoiInfo.distanceInMeter = (long) this.LIZIZ.W3(bdpPoiInfo.latLng);
                        }
                        AppbrandChooseLocationActivity appbrandChooseLocationActivity2 = this.LIZIZ;
                        appbrandChooseLocationActivity2.B = new Pair<>(Integer.valueOf(this.LIZ), poiInfoList);
                        appbrandChooseLocationActivity2.checkAndSubmitPoiListData();
                    }
                });
            }
        }
    };
    public final RunnableC1803180wun y = new Runnable() { // from class: X.0wun
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            BdpLatLng bdpLatLng;
            final AppbrandChooseLocationActivity appbrandChooseLocationActivity = this.a;
            String string = ((EditText) appbrandChooseLocationActivity._$_findCachedViewById(R.id.nk__res_0x7f0a5b42)).getText().toString();
            BdpLocator.ISearchTask iSearchTask = appbrandChooseLocationActivity.w;
            if (iSearchTask != null) {
                iSearchTask.cancel();
            }
            BdpLocator bdpLocator = appbrandChooseLocationActivity.f8306m;
            Intrinsics.checkNotNull(bdpLocator);
            Location location = appbrandChooseLocationActivity.q;
            if (location != null) {
                Intrinsics.checkNotNull(location);
                double latitude = location.getLatitude();
                Location location2 = appbrandChooseLocationActivity.q;
                Intrinsics.checkNotNull(location2);
                bdpLatLng = new BdpLatLng(latitude, location2.getLongitude());
            } else {
                bdpLatLng = null;
            }
            appbrandChooseLocationActivity.w = bdpLocator.searchPoiListByKeyword(bdpLatLng, string, appbrandChooseLocationActivity.r, 50, 0, new BdpLocator.PoiResultCallback() { // from class: X.0wH0
                @Override // com.byted.mgl.merge.service.model.BdpLocator.PoiResultCallback
                public final void onFailed() {
                }

                @Override // com.byted.mgl.merge.service.model.BdpLocator.PoiResultCallback
                public final void onSucceed(List<BdpPoiInfo> poiInfoList) {
                    Intrinsics.checkNotNullParameter(poiInfoList, "poiInfoList");
                    appbrandChooseLocationActivity.F.setPoiInfoList(poiInfoList);
                    appbrandChooseLocationActivity._$_findCachedViewById(R.id.nlb).setVisibility(0);
                }
            });
        }
    };
    public boolean C = true;
    public boolean D = true;
    public final C08OJ E = new C08OJ(new ALambdaS919S0100000_35(this, 120));
    public final C08OM F = new C08OM(new ALambdaS919S0100000_35(this, BuildConfig.VERSION_CODE));
    public Map<Integer, View> I = new LinkedHashMap();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        BdpMap bdpMap = this.l;
        if (bdpMap != null) {
            bdpMap.onPause();
        }
        BdpMap bdpMap2 = this.l;
        if (bdpMap2 != null) {
            bdpMap2.stopLocation();
        }
    }

    @Override // X.C0JHA, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        BdpMap bdpMap = this.l;
        if (bdpMap != null) {
            bdpMap.onResume();
        }
        BdpMap bdpMap2 = this.l;
        if (bdpMap2 != null) {
            bdpMap2.startLocation();
        }
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.map.app74", "com_minigame_merge_miniapp_map_AppbrandChooseLocationActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.map.app74", "com_minigame_merge_miniapp_map_AppbrandChooseLocationActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void updateResetLocationDrawable() {
        if (W3(this.s) < 5.0f) {
            ((ImageView) _$_findCachedViewById(R.id.nk3)).setImageResource(R.drawable.__res_0x7f084800);
        } else {
            ((ImageView) _$_findCachedViewById(R.id.nk3)).setImageResource(R.drawable.__res_0x7f084801);
        }
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        BdpMap bdpMap = this.l;
        if (bdpMap != null) {
            bdpMap.stopLocation();
        }
        BdpLocator bdpLocator = this.f8306m;
        if (bdpLocator != null) {
            bdpLocator.stopLocate(this);
        }
        View view = this.n;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.G);
        }
        View view2 = this.n;
        if (view2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(view2, this.x);
        }
        TimonTransmit.android_view_View_removeCallbacks(_$_findCachedViewById(R.id.nk__res_0x7f0a5b42), this.y);
        ((NewLoadingView) _$_findCachedViewById(R.id.nk4)).LIZJ();
        this.u.cancel();
        BdpMap bdpMap2 = this.l;
        if (bdpMap2 != null) {
            bdpMap2.onDestroy();
        }
    }

    public final void checkAndSubmitPoiListData() {
        int i = this.z;
        AppBrandLogger.d(this.f, "expectTaskId: ", Integer.valueOf(i), " queryCurAddress: ", this.A, " queryPoiList: ", this.B);
        Pair<Integer, ? extends BdpPoiInfo> pair = this.A;
        if (pair != null && this.B != null) {
            Intrinsics.checkNotNull(pair);
            if (pair.getFirst().intValue() == i) {
                Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair2 = this.B;
                Intrinsics.checkNotNull(pair2);
                if (pair2.getFirst().intValue() == i) {
                    Pair<Integer, ? extends BdpPoiInfo> pair3 = this.A;
                    Intrinsics.checkNotNull(pair3);
                    BdpPoiInfo value = pair3.getSecond();
                    C08OJ c08oj = this.E;
                    c08oj.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    c08oj.g = value;
                    c08oj.checkAndAutoSelect();
                    c08oj.notifyDataSetChanged();
                    c08oj.e = true;
                    Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair4 = this.B;
                    Intrinsics.checkNotNull(pair4);
                    List<? extends BdpPoiInfo> value2 = pair4.getSecond();
                    C08OJ c08oj2 = this.E;
                    c08oj2.getClass();
                    Intrinsics.checkNotNullParameter(value2, "value");
                    c08oj2.i = value2;
                    c08oj2.checkAndAutoSelect();
                    c08oj2.notifyDataSetChanged();
                    setPoiListLoadingState(false, false);
                }
            }
        }
    }

    public final float W3(BdpLatLng bdpLatLng) {
        Location location = this.q;
        if (location != null && bdpLatLng != null) {
            float[] fArr = new float[1];
            Intrinsics.checkNotNull(location);
            double latitude = location.getLatitude();
            Location location2 = this.q;
            Intrinsics.checkNotNull(location2);
            Location.distanceBetween(latitude, location2.getLongitude(), bdpLatLng.latitude, bdpLatLng.longitude, fArr);
            return fArr[0];
        }
        return -1.0f;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.I == null) {
            this.I = new LinkedHashMap();
        }
        View viewFindViewById = this.I.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.I.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.byted.mgl.merge.service.model.BdpLocator.ILocationListener
    public final void onLocationChanged(BdpLocation bdpLocation) {
        if (bdpLocation != null) {
            AppBrandLogger.d(this.f, "onLocationChanged: ", bdpLocation);
            this.r = bdpLocation.getCity();
            if (this.p == null) {
                X3(new BdpLatLng(bdpLocation.getLatitude(), bdpLocation.getLongitude()), true, true);
            }
            BdpLocator bdpLocator = this.f8306m;
            Intrinsics.checkNotNull(bdpLocator);
            bdpLocator.stopLocate(this);
        }
    }

    public final void transitionScene(int i) {
        if (this.k == i) {
            return;
        }
        this.u.cancel();
        if (i == this.g) {
            this.u.playTogether(createTransitionAnimators(false));
            _$_findCachedViewById(R.id.nla).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.nld)).setText(R.string.__res_0x7f11596f);
            if (TextUtils.isEmpty(((EditText) _$_findCachedViewById(R.id.nk__res_0x7f0a5b42)).getText())) {
                _$_findCachedViewById(R.id.nlb).setVisibility(8);
            }
            _$_findCachedViewById(R.id.nk__res_0x7f0a5b42).clearFocus();
            C496460JSf.LIZIZ((EditText) _$_findCachedViewById(R.id.nk__res_0x7f0a5b42), this);
        } else if (i == this.h) {
            this.u.playTogether(createTransitionAnimators(true));
            _$_findCachedViewById(R.id.nla).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.nld)).setText(R.string.__res_0x7f115976);
        }
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(0.25f, 0.1f, 0.25f, 1.0f, 1.0f, 1.0f);
        this.u.setInterpolator(PathInterpolatorCompat.create(0.48f, 0.04f, 0.52f, 0.96f));
        this.u.start();
        this.k = i;
    }

    public final Collection<Animator> createTransitionAnimators(boolean z) {
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nla).getAlpha(), 1.0f).setDuration(this.i);
            duration.addUpdateListener(new AUListenerS192S0100000_4(this, 37));
            ValueAnimator duration2 = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nk__res_0x7f0a5b41).getTranslationY(), -getResources().getDimension(R.dimen.__res_0x7f0707c5)).setDuration(this.i);
            duration2.addUpdateListener(new AUListenerS192S0100000_4(this, 38));
            ValueAnimator duration3 = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nk__res_0x7f0a5b42).getWidth(), _$_findCachedViewById(R.id.nld).getLeft() - C496360JRv.LIZIZ(32.0f)).setDuration(this.i);
            duration3.addUpdateListener(new AUListenerS192S0100000_4(this, 39));
            ValueAnimator duration4 = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nk__res_0x7f0a5b42).getTranslationY(), C496360JRv.LIZIZ(4.0f)).setDuration(this.i);
            duration4.addUpdateListener(new AUListenerS192S0100000_4(this, 40));
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ValueAnimator[]{duration, duration2, duration3, duration4});
        }
        ValueAnimator duration5 = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nk__res_0x7f0a5b41).getTranslationY(), 0.0f).setDuration(this.i);
        duration5.addUpdateListener(new AUListenerS192S0100000_4(this, 41));
        ValueAnimator duration6 = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nk__res_0x7f0a5b42).getWidth(), _$_findCachedViewById(R.id.nlc).getRight() - C496360JRv.LIZIZ(32.0f)).setDuration(this.i);
        duration6.addUpdateListener(new AUListenerS192S0100000_4(this, 42));
        ValueAnimator duration7 = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nk__res_0x7f0a5b42).getTranslationY(), 0.0f).setDuration(this.i);
        duration7.addUpdateListener(new AUListenerS192S0100000_4(this, 43));
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ValueAnimator[]{duration5, duration6, duration7});
    }

    /* JADX WARN: Type inference failed for: r0v64, types: [X.0wut] */
    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        BdpAppContext appContextByUniqueId;
        String name = AppbrandChooseLocationActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2547);
        BdpMapService bdpMapService = (BdpMapService) BdpManager.getInst().getService(BdpMapService.class);
        BdpMap bdpMapCreateMapInstance = bdpMapService.createMapInstance();
        if (bdpMapCreateMapInstance != null) {
            try {
                Intent intent = getIntent();
                if (intent != null) {
                    String stringExtra = intent.getStringExtra("uniqueId");
                    if (stringExtra != null && (appContextByUniqueId = AppContextManager.getAppContextByUniqueId(stringExtra)) != null) {
                        bdpMapCreateMapInstance.setHasGrantLocatingPermission(((AuthorizationService) appContextByUniqueId.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniGamePermissions.LOCATION));
                        this.l = bdpMapCreateMapInstance;
                        Intrinsics.checkNotNull(bdpMapCreateMapInstance);
                        View viewCreateMapView = bdpMapCreateMapInstance.createMapView(this);
                        if (viewCreateMapView == null) {
                            finish();
                            return;
                        }
                        this.n = viewCreateMapView;
                        this.f8306m = bdpMapService.createLocateInstance(this);
                        BdpMap bdpMap = this.l;
                        Intrinsics.checkNotNull(bdpMap);
                        bdpMap.onActivityCreated(bundle);
                        BdpMap bdpMap2 = this.l;
                        Intrinsics.checkNotNull(bdpMap2);
                        bdpMap2.setScale(this.j);
                        ((ViewGroup) _$_findCachedViewById(R.id.nk5)).addView(this.n, 0, new RelativeLayout.LayoutParams(-1, -1));
                        C492520JDb c492520JDb = new C492520JDb();
                        c492520JDb.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#717171");
                        new C492540JDd(this, c492520JDb).LIZIZ(false);
                        ((RecyclerView) _$_findCachedViewById(R.id.nk_)).setAdapter(this.E);
                        ((RecyclerView) _$_findCachedViewById(R.id.nlb)).setAdapter(this.F);
                        int i = getResources().getDisplayMetrics().heightPixels;
                        int iLIZIZ = (int) (i - C496360JRv.LIZIZ(248.0f));
                        int i2 = (int) (i * 0.6777d);
                        final int i3 = (i2 + iLIZIZ) - i;
                        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.nk5).getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = i2;
                        }
                        ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.nk_).getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.height = iLIZIZ;
                        }
                        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.nk3), new Runnable() { // from class: X.0wGu
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((DraggableRecyclerView) this.a._$_findCachedViewById(R.id.nk_)).setDraggableVerticalDistance(i3);
                            }
                        });
                        this.E.notifyDataSetChanged();
                        if (getIntent() != null) {
                            double doubleExtra = getIntent().getDoubleExtra("latitude", Double.NaN);
                            double doubleExtra2 = getIntent().getDoubleExtra("longitude", Double.NaN);
                            if (!Double.isNaN(doubleExtra) && !Double.isNaN(doubleExtra2)) {
                                AppBrandLogger.d(this.f, "has prefer lat long", Double.valueOf(doubleExtra), Double.valueOf(doubleExtra2));
                                this.p = new BdpLatLng(doubleExtra, doubleExtra2);
                                this.G = new Runnable() { // from class: X.0wut
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        AppbrandChooseLocationActivity appbrandChooseLocationActivity = this.a;
                                        appbrandChooseLocationActivity.X3(appbrandChooseLocationActivity.p, true, true);
                                        this.a.G = null;
                                    }
                                };
                            }
                        }
                        ((TextView) _$_findCachedViewById(R.id.nk__res_0x7f0a5b42)).setImeOptions(3);
                        ((ImageView) _$_findCachedViewById(R.id.nk2)).setColorFilter(-14540254);
                        ((NewLoadingView) _$_findCachedViewById(R.id.nk4)).LIZ();
                        ((NewLoadingView) _$_findCachedViewById(R.id.nk4)).setLoadingPoint1AnimColor(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1a000000")});
                        ((NewLoadingView) _$_findCachedViewById(R.id.nk4)).setLoadingPoint2AnimColor(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1a000000")});
                        ((NewLoadingView) _$_findCachedViewById(R.id.nk4)).setLoadingPoint3AnimColor(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1a000000")});
                        BdpLocatePointStyle bdpLocatePointStyle = new BdpLocatePointStyle(BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f0847ff), Color.argb(0, 0, 0, 0), 1.0f, Color.argb(10, 42, 144, 215), true);
                        BdpMap bdpMap3 = this.l;
                        Intrinsics.checkNotNull(bdpMap3);
                        bdpMap3.setMyLocatePointStyle(bdpLocatePointStyle);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nk2), new ACListenerS40S0100000_2(this, 1232));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nld), new ACListenerS72S0100000_35(this, 20));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nk3), new ACListenerS72S0100000_35(this, 21));
                        ((TextView) _$_findCachedViewById(R.id.nk__res_0x7f0a5b42)).addTextChangedListener(new TextWatcher() { // from class: X.0wGz
                            @Override // android.text.TextWatcher
                            public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
                            }

                            @Override // android.text.TextWatcher
                            public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
                            }

                            @Override // android.text.TextWatcher
                            public final void afterTextChanged(Editable editable) {
                                C08OM c08om = this.a.F;
                                String value = String.valueOf(editable);
                                c08om.getClass();
                                Intrinsics.checkNotNullParameter(value, "value");
                                c08om.e = value;
                                if (TextUtils.isEmpty(value)) {
                                    List<? extends BdpPoiInfo> listEmptyList = Collections.emptyList();
                                    Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList()");
                                    c08om.setPoiInfoList(listEmptyList);
                                    c08om.notifyDataSetChanged();
                                }
                                TimonTransmit.android_view_View_removeCallbacks(this.a._$_findCachedViewById(R.id.nk__res_0x7f0a5b42), this.a.y);
                                TimonTransmit.android_view_View_postDelayed(this.a._$_findCachedViewById(R.id.nk__res_0x7f0a5b42), this.a.y, 500L);
                            }
                        });
                        _$_findCachedViewById(R.id.nk__res_0x7f0a5b42).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0wuu
                            @Override // android.view.View.OnFocusChangeListener
                            public final void onFocusChange(View view, boolean z) {
                                if (z) {
                                    AppbrandChooseLocationActivity appbrandChooseLocationActivity = this.a;
                                    appbrandChooseLocationActivity.transitionScene(appbrandChooseLocationActivity.h);
                                }
                            }
                        });
                        ((TextView) _$_findCachedViewById(R.id.nk__res_0x7f0a5b42)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0wlt
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                                if (i4 != 2 && i4 != 3 && i4 != 4 && i4 != 5 && i4 != 6) {
                                    return false;
                                }
                                C496460JSf.LIZIZ((EditText) this.a._$_findCachedViewById(R.id.nk__res_0x7f0a5b42), textView.getContext().getApplicationContext());
                                return true;
                            }
                        });
                        BdpMap bdpMap4 = this.l;
                        Intrinsics.checkNotNull(bdpMap4);
                        bdpMap4.setOnCameraChangeListener(new BdpMap.OnCameraChangeListener() { // from class: X.0wup
                            @Override // com.byted.mgl.merge.service.model.BdpMap.OnCameraChangeListener
                            public final void onCameraChange(BdpCameraPosition bdpCameraPosition) {
                            }

                            @Override // com.byted.mgl.merge.service.model.BdpMap.OnCameraChangeListener
                            public final void onCameraChangeFinish(BdpCameraPosition bdpCameraPosition) {
                                AppbrandChooseLocationActivity appbrandChooseLocationActivity = this.LIZ;
                                if (!appbrandChooseLocationActivity.H) {
                                    BdpMap bdpMap5 = appbrandChooseLocationActivity.l;
                                    Intrinsics.checkNotNull(bdpMap5);
                                    bdpMap5.setScale(this.LIZ.j);
                                    this.LIZ.H = true;
                                }
                                AppbrandChooseLocationActivity appbrandChooseLocationActivity2 = this.LIZ;
                                appbrandChooseLocationActivity2.getClass();
                                if (appbrandChooseLocationActivity2.G != null) {
                                    View view = appbrandChooseLocationActivity2.n;
                                    Intrinsics.checkNotNull(view);
                                    TimonTransmit.android_view_View_postDelayed(view, this.LIZ.G, 1000L);
                                    return;
                                }
                                if (bdpCameraPosition != null && bdpCameraPosition.latLng != null) {
                                    appbrandChooseLocationActivity2.s = bdpCameraPosition.latLng;
                                    appbrandChooseLocationActivity2.updateResetLocationDrawable();
                                    AppbrandChooseLocationActivity appbrandChooseLocationActivity3 = this.LIZ;
                                    if (appbrandChooseLocationActivity3.C) {
                                        View view2 = appbrandChooseLocationActivity3.n;
                                        Intrinsics.checkNotNull(view2);
                                        TimonTransmit.android_view_View_removeCallbacks(view2, this.LIZ.x);
                                        View view3 = this.LIZ.n;
                                        Intrinsics.checkNotNull(view3);
                                        TimonTransmit.android_view_View_post(view3, this.LIZ.x);
                                    }
                                }
                                this.LIZ.C = true;
                            }
                        });
                        BdpMap bdpMap5 = this.l;
                        Intrinsics.checkNotNull(bdpMap5);
                        bdpMap5.setOnLocationChangedListener(new BdpMap.OnLocateChangeListener() { // from class: X.0wus
                            @Override // com.byted.mgl.merge.service.model.BdpMap.OnLocateChangeListener
                            public final void onLocationChanged(Location location, String str) {
                                AppbrandChooseLocationActivity appbrandChooseLocationActivity = this.LIZ;
                                if (appbrandChooseLocationActivity.o && location != null) {
                                    appbrandChooseLocationActivity.X3(new BdpLatLng(location.getLatitude(), location.getLongitude()), true, true);
                                    this.LIZ.o = false;
                                }
                                AppbrandChooseLocationActivity appbrandChooseLocationActivity2 = this.LIZ;
                                appbrandChooseLocationActivity2.q = location;
                                BdpMap bdpMap6 = appbrandChooseLocationActivity2.l;
                                Intrinsics.checkNotNull(bdpMap6);
                                bdpMap6.showLocateBluePoint(location);
                                this.LIZ.updateResetLocationDrawable();
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nla), new ACListenerS40S0100000_2(this, 1233));
                        ((DraggableRecyclerView) _$_findCachedViewById(R.id.nk_)).setOffsetTopAndBottomListener(new InterfaceC1778430wGs() { // from class: X.0wGt
                            @Override // X.InterfaceC1778430wGs
                            public final void onChange() {
                                int i4;
                                this.LIZ._$_findCachedViewById(R.id.nk5).setTranslationY((-(((DraggableRecyclerView) this.LIZ._$_findCachedViewById(R.id.nk_)).getDraggableVerticalDistance() - this.LIZ._$_findCachedViewById(R.id.nk_).getTranslationY())) / 2.0f);
                                ViewGroup.LayoutParams layoutParams3 = this.LIZ._$_findCachedViewById(R.id.nk3).getLayoutParams();
                                if (layoutParams3 == null) {
                                    this.LIZ._$_findCachedViewById(R.id.nk3).requestLayout();
                                }
                                if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                                    i4 = ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin;
                                } else {
                                    i4 = 0;
                                }
                                this.LIZ._$_findCachedViewById(R.id.nk3).setTranslationY(((this.LIZ._$_findCachedViewById(R.id.nk_).getTop() + this.LIZ._$_findCachedViewById(R.id.nk_).getTranslationY()) - this.LIZ._$_findCachedViewById(R.id.nk3).getBottom()) - i4);
                                this.LIZ._$_findCachedViewById(R.id.nk4).setTranslationY(((-(this.LIZ._$_findCachedViewById(R.id.nk_).getHeight() - this.LIZ._$_findCachedViewById(R.id.nk_).getTranslationY())) / 2) + (this.LIZ._$_findCachedViewById(R.id.nk4).getHeight() / 2));
                            }
                        });
                        BdpLocator.LocateConfig locateConfig = new BdpLocator.LocateConfig();
                        locateConfig.isUseGps = true;
                        BdpLocator bdpLocator = this.f8306m;
                        Intrinsics.checkNotNull(bdpLocator);
                        bdpLocator.startLocate(locateConfig, this);
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.map.app74", "com_minigame_merge_miniapp_map_AppbrandChooseLocationActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            }
            finish();
            return;
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AppbrandChooseLocationActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void setPoiListLoadingState(boolean z, boolean z2) {
        if (z2) {
            C08OJ c08oj = this.E;
            List<? extends BdpPoiInfo> value = CollectionsKt__CollectionsKt.emptyList();
            c08oj.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            c08oj.i = value;
            c08oj.checkAndAutoSelect();
            c08oj.notifyDataSetChanged();
            this.E.e = false;
        }
        if (z) {
            ((NewLoadingView) _$_findCachedViewById(R.id.nk4)).LIZIZ();
            _$_findCachedViewById(R.id.nk4).setVisibility(0);
        } else {
            ((NewLoadingView) _$_findCachedViewById(R.id.nk4)).LIZJ();
            _$_findCachedViewById(R.id.nk4).setVisibility(4);
        }
    }

    public final void X3(BdpLatLng bdpLatLng, boolean z, boolean z2) {
        if (bdpLatLng != null) {
            this.C = z;
            this.D = z2;
            BdpMap bdpMap = this.l;
            Intrinsics.checkNotNull(bdpMap);
            bdpMap.moveCameraToLatLng(bdpLatLng);
        }
    }
}
