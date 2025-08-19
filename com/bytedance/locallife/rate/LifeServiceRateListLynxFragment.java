package com.bytedance.locallife.rate;

import X.C028O;
import X.C1014760cP9;
import X.C1015280cPz;
import X.C1276160jCl;
import X.C1297970jlw;
import X.C1490370omG;
import X.C1541590q6s;
import X.C1903440zWV;
import X.C1903450zWW;
import X.C1903470zWY;
import X.C1903540zWf;
import X.C1906330zbA;
import X.C1907580zdB;
import X.C1917010zsO;
import X.InterfaceC835740Wjh;
import Y.ACListenerS57S0100000_20;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.event.UpdateDataEvent;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.host.ILifeBulletService;
import com.bytedance.locallife.model.response.exceptions.ApiException;
import com.bytedance.locallife.model.response.exceptions.ApiServerException;
import com.bytedance.locallife.rate.LifeServiceRateListLynxFragment;
import com.bytedance.locallife.rate.net.LifeServiceRateApi;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class LifeServiceRateListLynxFragment extends Fragment implements SceneInterface {
    public static final C1297970jlw Companion = new Object() { // from class: X.0jlw
    };
    public static boolean isFirstOpen = true;
    public Long activityCreateTime;
    public BulletContainerView bulletContainer;
    public final IBulletLifeCycle.Base bulletLifeCycle;
    public Disposable disposable;
    public PoiChainDurationMonitor durationMonitor;
    public JsonObject firstRequestResponse;
    public C1907580zdB fmpCalculator;
    public boolean hasResumed;
    public View loadingView;
    public boolean lynxLoadSuccess;
    public boolean mIsMobBounce;
    public String monitorUUID;
    public PoiBundle poiBundle;
    public String routerUrl;
    public DmtStatusView statusView;
    public final String ratePageId = HostServiceUtilsKt.LJJJJL().LIZ();
    public final AtomicInteger loadRequestResult = new AtomicInteger(0);

    public void clientResponseLoaded() {
    }

    public String getDefaultLynxUrl() {
        return "aweme://lynxview/?surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Flife%2Fmc%2Flynx%2Flife_mc_lynx_rate_list_page%2Frate_list_page%2Ftemplate.js&hide_nav_bar=1&trans_status_bar=1&loading_bgcolor=ffffff&status_bar_color=ffffff&status_font_dark=1&status_font_mode=3&status_bar_bg_color=FFFFFFFF&container_bg_color=FFFFFF&use_bdx=1&enable_code_cache=1&dynamic=3";
    }

    public String getPageName() {
        return "poi_ugc_rate_list";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/locallife/rate/LifeServiceRateListLynxFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LifeServiceRateListLynxFragment";
    }

    public boolean isDarkMode() {
        return false;
    }

    public final Long getActivityCreateTime() {
        return this.activityCreateTime;
    }

    public final BulletContainerView getBulletContainer() {
        return this.bulletContainer;
    }

    public final IBulletLifeCycle.Base getBulletLifeCycle() {
        return this.bulletLifeCycle;
    }

    public final PoiChainDurationMonitor getDurationMonitor() {
        return this.durationMonitor;
    }

    public final AtomicInteger getLoadRequestResult() {
        return this.loadRequestResult;
    }

    public final PoiBundle getPoiBundle() {
        return this.poiBundle;
    }

    public final String getRouterUrl() {
        return this.routerUrl;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        mobBounce();
    }

    private final void showLoading() {
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        mobLifeSloganShow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        sendEventToFe("viewDisappeared", new JSONObject());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.hasResumed) {
            sendEventToFe("viewAppeared", new JSONObject());
        }
        this.hasResumed = true;
    }

    public LifeServiceRateListLynxFragment() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.monitorUUID = string;
        this.bulletLifeCycle = new IBulletLifeCycle.Base() { // from class: X.0zsP
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                this.a.incrementLoadRequestResult();
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                LifeServiceRateListLynxFragment lifeServiceRateListLynxFragment = this.a;
                lifeServiceRateListLynxFragment.lynxLoadSuccess = true;
                lifeServiceRateListLynxFragment.incrementLoadRequestResult();
            }
        };
    }

    private final void mobBounce() {
        if (this.mIsMobBounce) {
            return;
        }
        this.mIsMobBounce = true;
        final PoiChainDurationMonitor poiChainDurationMonitor = this.durationMonitor;
        if (poiChainDurationMonitor == null) {
            return;
        }
        if (isFragmentFinishing()) {
            C1906330zbA.LIZJ(poiChainDurationMonitor, ProfileManager.VERSION, null);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "LifeServiceRateListLynxFragment_mobBounce");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0zWb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    C1906330zbA.LIZJ(poiChainDurationMonitor, "2", null);
                } else {
                    C1906330zbA.LIZJ(poiChainDurationMonitor, "0", null);
                }
            }
        }, 700L);
    }

    public final boolean isFragmentFinishing() {
        FragmentActivity activity = getActivity();
        if ((activity != null && activity.isFinishing()) || isRemoving() || isDetached()) {
            return true;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            while (!parentFragment.isRemoving() && !parentFragment.isDetached()) {
                parentFragment = parentFragment.getParentFragment();
                if (parentFragment == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        BulletContainerView bulletContainerView = this.bulletContainer;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        Disposable disposable2 = this.disposable;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.disposable) != null) {
            disposable.dispose();
        }
        C1907580zdB c1907580zdB = this.fmpCalculator;
        if (c1907580zdB != null) {
            c1907580zdB.LIZLLL();
        }
        HostServiceUtilsKt.LJJIII().LIZLLL("poi_ugc_jato_gc_block");
        HostServiceUtilsKt.LJJIII().LJFF();
        HostServiceUtilsKt.LJJIII().LJI();
    }

    public void parseData() {
        PoiBundle poiBundle;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.activityCreateTime = Long.valueOf(arguments.getLong("activity_create_timestamp"));
            Serializable serializable = arguments.getSerializable("poi_bundle");
            if (serializable instanceof PoiBundle) {
                poiBundle = (PoiBundle) serializable;
            } else {
                poiBundle = null;
            }
            this.poiBundle = poiBundle;
            this.routerUrl = arguments.getString("life_service_rate_list_router_url");
        }
    }

    public final void incrementLoadRequestResult() throws JSONException {
        String defaultLynxUrl;
        JsonObject jsonObject;
        JsonElement jsonElement;
        if (this.loadRequestResult.incrementAndGet() == 2) {
            PoiChainDurationMonitor poiChainDurationMonitor = this.durationMonitor;
            if (poiChainDurationMonitor != null) {
                C1906330zbA.LJ(poiChainDurationMonitor);
            }
            String string = null;
            if (this.lynxLoadSuccess) {
                JsonObject jsonObject2 = this.firstRequestResponse;
                if (jsonObject2 != null) {
                    string = jsonObject2.toString();
                }
                updateData(getLynxParams(false, string));
                clientResponseLoaded();
            } else {
                JsonObject jsonObject3 = this.firstRequestResponse;
                if (jsonObject3 == null || !jsonObject3.has("lynx_url") || (jsonObject = this.firstRequestResponse) == null || (jsonElement = jsonObject.get("lynx_url")) == null || (defaultLynxUrl = jsonElement.getAsString()) == null || defaultLynxUrl.length() == 0) {
                    defaultLynxUrl = getDefaultLynxUrl();
                }
                JsonObject jsonObject4 = this.firstRequestResponse;
                if (jsonObject4 != null) {
                    string = jsonObject4.toString();
                }
                loadUrl(defaultLynxUrl, getLynxParams(false, string));
                clientResponseLoaded();
            }
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
        }
    }

    private final void mobLifeSloganShow() {
        boolean z;
        String str;
        HashMap mapHashMapOf;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        String str2;
        PoiBundle poiBundle = this.poiBundle;
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.SPU_UGC_LIST.getValue()) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "poi_page";
        if (z) {
            PoiBundle poiBundle2 = this.poiBundle;
            if (poiBundle2 != null && (map2 = poiBundle2.ugcMobParams) != null && (str2 = map2.get("detail_enter_page")) != null) {
                str3 = str2;
            }
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("detail_enter_page", str3), TuplesKt.to("enter_method", "project_detail_rate"));
        } else {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("enter_from", "poi_page");
            PoiBundle poiBundle3 = this.poiBundle;
            if (poiBundle3 == null || (map = poiBundle3.ugcMobParams) == null || (str = map.get("enter_from")) == null) {
                str = "";
            }
            pairArr[1] = TuplesKt.to("poi_enter_page", str);
            pairArr[2] = TuplesKt.to("enter_method", "poi_rate_all");
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        }
        C1490370omG c1490370omG = new C1490370omG();
        if (mapHashMapOf != null) {
            ((HashMap) c1490370omG.LIZ).putAll(mapHashMapOf);
        }
        Map<String, String> map3 = c1490370omG.LIZ;
        Intrinsics.checkNotNullExpressionValue(map3, "newBuilder()\n           …               .builder()");
        C1015280cPz.LIZJ("life_slogan_show", map3);
    }

    public final void setActivityCreateTime(Long l) {
        this.activityCreateTime = l;
    }

    public final void setBulletContainer(BulletContainerView bulletContainerView) {
        this.bulletContainer = bulletContainerView;
    }

    public final void setDurationMonitor(PoiChainDurationMonitor poiChainDurationMonitor) {
        this.durationMonitor = poiChainDurationMonitor;
    }

    public final void setPoiBundle(PoiBundle poiBundle) {
        this.poiBundle = poiBundle;
    }

    public final void setRouterUrl(String str) {
        this.routerUrl = str;
    }

    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.bulletContainer = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_p_res_0x7f0a12b7);
    }

    private final void updateData(Map<String, Object> map) throws JSONException {
        BulletContainerView bulletContainerView = this.bulletContainer;
        if (bulletContainerView != null) {
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            bulletContainerView.onEvent(new UpdateDataEvent(jSONObject));
        }
    }

    private final Uri appendAdapterParams(Uri uri) {
        int i;
        boolean z;
        String queryParameter = uri.getQueryParameter("enable_font_scale");
        if (HostServiceUtilsKt.LJIJJ().LIZ("life_large_mode_compat_v2", 0) == 1) {
            i = 1;
        } else {
            i = 0;
        }
        if (queryParameter == null) {
            uri = C028O.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enable_font_scale", String.valueOf(i))), uri);
        }
        if (HostServiceUtilsKt.LJIJJ().LIZ("life_rate_big_screen_mode_compat", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            uri = C028O.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hide_status_bar", ProfileManager.VERSION)), C028O.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pad_adapter", "width_percent")), uri));
        }
        InterfaceC835740Wjh interfaceC835740WjhLJJJJIZL = HostServiceUtilsKt.LJJJJIZL();
        if (interfaceC835740WjhLJJJJIZL != null && interfaceC835740WjhLJJJJIZL.LJIIZILJ()) {
            return C028O.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_life_poi", ProfileManager.VERSION)), uri);
        }
        return uri;
    }

    public final void fetchData(final String routerUrl) {
        Intrinsics.checkNotNullParameter(routerUrl, "routerUrl");
        showLoading();
        PoiChainDurationMonitor poiChainDurationMonitor = this.durationMonitor;
        if (poiChainDurationMonitor != null) {
            C1906330zbA.LJIIJ(poiChainDurationMonitor);
            synchronized (C1903440zWV.LIZ) {
                String str = poiChainDurationMonitor.LIZ;
                Map<String, C1014760cP9> map = C1903440zWV.LIZLLL;
                if (map.containsKey(str)) {
                    C1903440zWV.LIZJ(poiChainDurationMonitor, (C1014760cP9) ((LinkedHashMap) map).get(str));
                } else {
                    C1903440zWV.LIZJ.put(str, poiChainDurationMonitor);
                }
            }
        }
        String uuid = this.monitorUUID;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        ((LifeServiceRateApi) HostServiceUtilsKt.LJJIJLIJ().LJIIIIZZ(HostServiceUtilsKt.LJJIJLIJ().LIZIZ(), false, LifeServiceRateApi.class, CollectionsKt__CollectionsKt.listOf((Object[]) new Interceptor[]{new C1903470zWY(uuid), new C1903540zWf(new C1903450zWW())}), "poi_ugc_rate_list", null, uuid)).getRateList(HostServiceUtilsKt.LJJIIZI().LJFF() ? 1 : 0, routerUrl).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SsResponse<JsonObject>>() { // from class: X.0zsJ
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.disposable = d;
            }

            @Override // io.reactivex.Observer
            public final void onNext(SsResponse<JsonObject> ssResponse) throws JSONException {
                SsResponse<JsonObject> response = ssResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                PoiChainDurationMonitor durationMonitor = this.a.getDurationMonitor();
                if (durationMonitor != null) {
                    C1906330zbA.LJIIIZ(durationMonitor, ProfileManager.VERSION, "");
                }
                this.a.firstRequestResponse = response.body();
                this.a.incrementLoadRequestResult();
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                String str2;
                String str3;
                Intrinsics.checkNotNullParameter(e, "e");
                DmtStatusView dmtStatusView = this.a.statusView;
                if (dmtStatusView != null) {
                    dmtStatusView.showError();
                }
                PoiChainDurationMonitor durationMonitor = this.a.getDurationMonitor();
                String str4 = "";
                if (durationMonitor != null) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    C1906330zbA.LJIIIZ(durationMonitor, "0", message);
                }
                if ((e instanceof ApiServerException) && ((ApiException) e).getErrorCode() == 8) {
                    C166J c166jLJI = HostServiceUtilsKt.LJI();
                    FragmentActivity fragmentActivityRequireActivity = this.a.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
                    PoiBundle poiBundle = this.a.getPoiBundle();
                    if (poiBundle == null || (str2 = poiBundle.from) == null) {
                        str2 = "";
                    }
                    PoiBundle poiBundle2 = this.a.getPoiBundle();
                    if (poiBundle2 != null && (str3 = poiBundle2.enterMethod) != null) {
                        str4 = str3;
                    }
                    final LifeServiceRateListLynxFragment lifeServiceRateListLynxFragment = this.a;
                    final String str5 = routerUrl;
                    c166jLJI.LIZ(fragmentActivityRequireActivity, str2, str4, new C161Z() { // from class: X.0zsK
                        @Override // X.C161Z
                        public final void LIZ() {
                        }

                        @Override // X.C161Z
                        public final void onResultOK() {
                            lifeServiceRateListLynxFragment.fetchData(str5);
                        }
                    });
                }
            }
        });
    }

    public final void initFmp(View view) {
        long jElapsedRealtime;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        String strLIZIZ = C1903440zWV.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "randomUUID().toString()");
        }
        this.monitorUUID = strLIZIZ;
        C1903440zWV.LIZ();
        FragmentActivity activity = getActivity();
        Window window = null;
        if (activity != null && activity.getWindow() != null && this.activityCreateTime != null) {
            String pageName = getPageName();
            String str = this.monitorUUID;
            Long l = this.activityCreateTime;
            if (l != null) {
                jElapsedRealtime = l.longValue();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            concurrentHashMap.put("is_location_permission_open", String.valueOf(HostServiceUtilsKt.LJJIIZI().isLocationEnabled()));
            concurrentHashMap.put("is_first_open", String.valueOf(isFirstOpen ? 1 : 0));
            PoiBundle poiBundle = this.poiBundle;
            if (poiBundle != null) {
                numValueOf = Integer.valueOf(poiBundle.ugcSceneType);
            } else {
                numValueOf = null;
            }
            concurrentHashMap.put("scene_type", String.valueOf(numValueOf));
            PoiChainDurationMonitor poiChainDurationMonitor = new PoiChainDurationMonitor(pageName, str, jElapsedRealtime, concurrentHashMap);
            isFirstOpen = false;
            this.durationMonitor = poiChainDurationMonitor;
            String pageName2 = getPageName();
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                window = activity2.getWindow();
            }
            Intrinsics.checkNotNull(window);
            Long l2 = this.activityCreateTime;
            Intrinsics.checkNotNull(l2);
            C1907580zdB c1907580zdB = new C1907580zdB(pageName2, view, window, l2.longValue(), 0.0f, false, null, false, 2032);
            HostServiceUtilsKt.LJJJIL().LIZJ();
            this.fmpCalculator = c1907580zdB;
            c1907580zdB.LIZJ();
            PoiChainDurationMonitor poiChainDurationMonitor2 = this.durationMonitor;
            if (poiChainDurationMonitor2 != null) {
                C1906330zbA.LIZIZ(poiChainDurationMonitor2);
            }
            C1907580zdB c1907580zdB2 = this.fmpCalculator;
            if (c1907580zdB2 != null) {
                c1907580zdB2.LIZIZ(new FmpCallback() { // from class: X.0zbs
                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final boolean canStartCalculate() {
                        if (this.LIZ.firstRequestResponse != null) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final String getViewGroupName(View view2) {
                        return FmpCallback.DefaultImpls.getViewGroupName(this, view2);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
                    public final boolean isViewValid(View view2) {
                        return FmpCallback.DefaultImpls.isViewValid(this, view2);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final boolean needCalculateCardFmp(View view2) {
                        return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view2);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(metrics, "metrics");
                        PoiChainDurationMonitor durationMonitor = this.LIZ.getDurationMonitor();
                        if (durationMonitor != null) {
                            C1906330zbA.LJI(durationMonitor, j2, true, type.ordinal(), metrics.LIZ, metrics.LIZIZ, null);
                        }
                        HostServiceUtilsKt.LJJIII().LIZLLL("poi_ugc_jato_gc_block");
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onCardStateChange(View view2, boolean z, boolean z2, long j, long j2) {
                        FmpCallback.DefaultImpls.onCardStateChange(this, view2, z, z2, j, j2);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                        FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z, DiffResult diffResult) {
                        FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z, diffResult);
                    }
                });
            }
        }
    }

    public final void initStatusView(View view) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(view, "view");
        this.statusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        Context context = getContext();
        if (context != null) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.LIZLLL(R.drawable.__res_0x7f0840bf);
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS57S0100000_20(this, 52));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            this.loadingView = HostServiceUtilsKt.LJJJJ().LIZIZ(context, PoiLoadingMode.LOCAL_LIFE_FULL_SCREEN, PoiSkinMode.FORCE_WHITE);
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView != null) {
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
                builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
                builderCreateDefaultBuilder.LJIIIZ(this.loadingView);
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
            DmtStatusView dmtStatusView2 = this.statusView;
            if (dmtStatusView2 != null) {
                if (isDarkMode()) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060229);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060226);
                }
                dmtStatusView2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
        }
    }

    public final void sendEventToFe(final String eventName, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IEvent iEvent = new IEvent() { // from class: X.0zsV
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return eventName;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    return new JSONObject();
                }
                return jSONObject2;
            }
        };
        BulletContainerView bulletContainerView = this.bulletContainer;
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(iEvent);
        }
    }

    private final String appendContainerParams(String str, String str2) {
        if (str.length() != 0 && str2 != null && str2.length() != 0) {
            Uri uri = Uri.parse(str2);
            if (uri.isOpaque()) {
                return str;
            }
            String queryParameter = uri.getQueryParameter("params_for_container");
            StringBuilder sb = new StringBuilder(str);
            if (queryParameter != null) {
                sb.append(queryParameter);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "strBuilder.toString()");
            return string;
        }
        return str;
    }

    public final Map<String, Object> getLynxParams(boolean z, String str) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("rate_page_id", this.ratePageId);
        String str3 = this.routerUrl;
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("router_url", str3);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("is_preload", str2);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("raw_response", str);
        return linkedHashMap;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            C1917010zsO c1917010zsO = C1917010zsO.LIZ;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            c1917010zsO.getClass();
            C1917010zsO.LIZ(contextRequireContext, window, "SaaS 评价二级页");
        }
    }

    public final void loadUrl(String url, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        BulletContainerView bulletContainerView = this.bulletContainer;
        if (bulletContainerView != null) {
            Context context = bulletContainerView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            bulletContainerView.setActivityWrapper(new C1541590q6s((Activity) context));
            Uri uri = Uri.parse(appendContainerParams(url, this.routerUrl));
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            Uri uri2 = appendAdapterParams(uri);
            InterfaceC835740Wjh interfaceC835740WjhLJJJJIZL = HostServiceUtilsKt.LJJJJIZL();
            if (interfaceC835740WjhLJJJJIZL != null && interfaceC835740WjhLJJJJIZL.LJIIZILJ()) {
                ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
                String bid = ((ILifeBulletService) LifeServiceManager.LIZ(ILifeBulletService.class)).getBid();
                if (bid != null && bid.length() != 0) {
                    Intrinsics.checkNotNull(bid);
                    bulletContainerView.bind(bid);
                }
            }
            BulletContextManager companion = BulletContextManager.Companion.getInstance();
            String bid2 = bulletContainerView.getBid();
            Intrinsics.checkNotNullExpressionValue(uri2, "uri");
            BulletContext orCreateContext = companion.getOrCreateContext(bid2, uri2, null, false, null);
            C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
            if (map == null) {
                map = new LinkedHashMap<>();
            }
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            LynxInitDataWrapper.Companion.getClass();
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, LynxInitDataWrapper.Companion.LIZ(map));
            bulletContainerView.loadUri(uri2, null, orCreateContext, contextProviderFactory, this.bulletLifeCycle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d3f, viewGroup, false);
        parseData();
        Intrinsics.checkNotNullExpressionValue(view, "view");
        initFmp(view);
        initView(view);
        initStatusView(view);
        String str = this.routerUrl;
        if (str == null) {
            str = "";
        }
        fetchData(str);
        String strLJIILJJIL = HostServiceUtilsKt.LJJJJ().LJIILJJIL();
        if (strLJIILJJIL == null) {
            strLJIILJJIL = "";
        }
        loadUrl(strLJIILJJIL, getLynxParams(true, ""));
        return view;
    }
}
