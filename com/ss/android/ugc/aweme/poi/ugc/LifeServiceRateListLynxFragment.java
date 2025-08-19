package com.ss.android.ugc.aweme.poi.ugc;

import X.AnonymousClass0979;
import X.C028K;
import X.C0H2R;
import X.C1002310c54;
import X.C1297030jkQ;
import X.C1541590q6s;
import X.C167H;
import X.C16KL;
import X.C1903390zWQ;
import X.C1906320zb9;
import X.C1907590zdC;
import X.C1908570zem;
import X.C1916800zs3;
import X.C1917040zsR;
import X.C2263108n4;
import Y.ACListenerS43S0100000_6;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.event.UpdateDataEvent;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeServiceImpl;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment;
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
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class LifeServiceRateListLynxFragment extends Fragment implements SceneInterface {
    public static final C1297030jkQ Companion = new Object() { // from class: X.0jkQ
    };
    public static boolean isFirstOpen = true;
    public Long activityCreateTime;
    public BulletContainerView bulletContainer;
    public final IBulletLifeCycle.Base bulletLifeCycle;
    public Disposable disposable;
    public PoiChainDurationMonitor durationMonitor;
    public JsonObject firstRequestResponse;
    public C1907590zdC fmpCalculator;
    public boolean hasResumed;
    public C2263108n4 loadingView;
    public boolean lynxLoadSuccess;
    public boolean mIsMobBounce;
    public String monitorUUID;
    public PoiBundle poiBundle;
    public String routerUrl;
    public DmtStatusView statusView;
    public final String ratePageId = C167H.LIZJ();
    public final AtomicInteger loadRequestResult = new AtomicInteger(0);

    public void clientResponseLoaded() {
    }

    public String getDefaultLynxUrl() {
        return "aweme://lynxview/?surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Flife%2Fmc%2Flynx%2Flife_mc_lynx_rate_list_page%2Frate_list_page%2Ftemplate.js&hide_nav_bar=1&trans_status_bar=1&loading_bgcolor=ffffff&status_bar_color=ffffff&status_font_dark=1&status_font_mode=3&status_bar_bg_color=FFFFFFFF&container_bg_color=FFFFFF&use_bdx=1&enable_code_cache=1&dynamic=3";
    }

    public String getPageName() {
        return "poi_ugc_rate_list";
    }

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/ugc/LifeServiceRateListLynxFragment";
    }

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
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.monitorUUID = string;
        this.bulletLifeCycle = new IBulletLifeCycle.Base() { // from class: X.0zsQ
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
            C1906320zb9.LIZIZ(poiChainDurationMonitor, ProfileManager.VERSION);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "LifeServiceRateListLynxFragment_mobBounce");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0zWd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    C1906320zb9.LIZIZ(poiChainDurationMonitor, "2");
                } else {
                    C1906320zb9.LIZIZ(poiChainDurationMonitor, "0");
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
                C1906320zb9.LJ(poiChainDurationMonitor);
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
        C1907590zdC c1907590zdC = this.fmpCalculator;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
        C1916800zs3.LIZIZ();
        C1916800zs3.LIZLLL();
        ABManager aBManager = ABManager.getInstance();
        if (aBManager != null && (aBManager.getIntValue(true, "poi_ugc_rate_list_optimize", 31744, 63) & 8) != 0) {
            C1917040zsR.LIZ();
        }
    }

    private final void mobLifeSloganShow() {
        boolean z;
        String str;
        HashMap<? extends String, ? extends String> mapHashMapOf;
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
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(mapHashMapOf);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_slogan_show", mapBuilder);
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

    private final Uri appendAdapterParams(Uri uri) {
        String queryParameter = uri.getQueryParameter("enable_font_scale");
        boolean zLIZ = AnonymousClass0979.LIZ();
        if (queryParameter == null) {
            uri = C028K.LIZ(false, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enable_font_scale", String.valueOf(zLIZ ? 1 : 0))), uri);
        }
        return adapterPad(uri);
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

    public Uri adapterPad(Uri result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (ABManager.getInstance().getIntValue(true, "life_rate_big_screen_mode_compat", 31744, 0) == 1) {
            return C028K.LIZ(false, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hide_status_bar", ProfileManager.VERSION)), C028K.LIZ(false, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pad_adapter", "width_percent")), result));
        }
        return result;
    }

    public final void fetchData(final String routerUrl) {
        Intrinsics.checkNotNullParameter(routerUrl, "routerUrl");
        showLoading();
        PoiChainDurationMonitor poiChainDurationMonitor = this.durationMonitor;
        if (poiChainDurationMonitor != null) {
            C1906320zb9.LJIIL(poiChainDurationMonitor);
            synchronized (C1903390zWQ.LIZ) {
                String str = poiChainDurationMonitor.LIZ;
                Map<String, C0H2R> map = C1903390zWQ.LIZLLL;
                if (map.containsKey(str)) {
                    C1903390zWQ.LIZJ(poiChainDurationMonitor, (C0H2R) ((LinkedHashMap) map).get(str));
                } else {
                    C1903390zWQ.LIZJ.put(str, poiChainDurationMonitor);
                }
            }
        }
        C1908570zem c1908570zem = LifeServiceRateApi.LIZ;
        String str2 = this.monitorUUID;
        c1908570zem.getClass();
        C1908570zem.LIZ(str2, false).getRateList(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0, routerUrl).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SsResponse<JsonObject>>() { // from class: X.0zsL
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
                    C1906320zb9.LJIIJJI(durationMonitor, ProfileManager.VERSION, "");
                }
                this.a.firstRequestResponse = response.body();
                this.a.incrementLoadRequestResult();
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                String str3;
                String str4;
                Intrinsics.checkNotNullParameter(e, "e");
                DmtStatusView dmtStatusView = this.a.statusView;
                if (dmtStatusView != null) {
                    dmtStatusView.showError();
                }
                PoiChainDurationMonitor durationMonitor = this.a.getDurationMonitor();
                String str5 = "";
                if (durationMonitor != null) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    C1906320zb9.LJIIJJI(durationMonitor, "0", message);
                }
                if ((e instanceof ApiServerException) && ((ApiException) e).getErrorCode() == 8) {
                    FragmentActivity fragmentActivityRequireActivity = this.a.requireActivity();
                    PoiBundle poiBundle = this.a.getPoiBundle();
                    if (poiBundle == null || (str3 = poiBundle.from) == null) {
                        str3 = "";
                    }
                    PoiBundle poiBundle2 = this.a.getPoiBundle();
                    if (poiBundle2 != null && (str4 = poiBundle2.enterMethod) != null) {
                        str5 = str4;
                    }
                    final LifeServiceRateListLynxFragment lifeServiceRateListLynxFragment = this.a;
                    final String str6 = routerUrl;
                    AccountProxyService.showLogin(fragmentActivityRequireActivity, str3, str5, null, new AccountProxyService.OnLoginCallback() { // from class: X.0zsU
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                            AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            lifeServiceRateListLynxFragment.fetchData(str6);
                        }
                    });
                }
            }
        });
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
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS43S0100000_6(this, 547));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            this.loadingView = new C2263108n4(context, PoiLoadingMode.LOCAL_LIFE_FULL_SCREEN, PoiSkinMode.FORCE_WHITE);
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

    public final void initFmp(View view) {
        long jElapsedRealtime;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        String strLIZIZ = C1903390zWQ.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "toString(...)");
        }
        this.monitorUUID = strLIZIZ;
        C1903390zWQ.LIZ();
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
            concurrentHashMap.put("is_location_permission_open", String.valueOf(SimpleLocationHelper.Companion.isLocationEnabled()));
            concurrentHashMap.put("is_first_open", String.valueOf(isFirstOpen ? 1 : 0));
            PoiBundle poiBundle = this.poiBundle;
            if (poiBundle != null) {
                numValueOf = Integer.valueOf(poiBundle.ugcSceneType);
            } else {
                numValueOf = null;
            }
            concurrentHashMap.put("scene_type", String.valueOf(numValueOf));
            PoiChainDurationMonitor poiChainDurationMonitor = new PoiChainDurationMonitor(pageName, str, jElapsedRealtime, concurrentHashMap, 16);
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
            C1907590zdC c1907590zdC = new C1907590zdC(pageName2, view, window, l2.longValue(), 0, 0.0f, false, null, false, 2032);
            this.fmpCalculator = c1907590zdC;
            c1907590zdC.LIZIZ();
            PoiChainDurationMonitor poiChainDurationMonitor2 = this.durationMonitor;
            if (poiChainDurationMonitor2 != null) {
                C1906320zb9.LIZ(poiChainDurationMonitor2);
            }
            C1907590zdC c1907590zdC2 = this.fmpCalculator;
            if (c1907590zdC2 != null) {
                c1907590zdC2.LIZ(new FmpCallback() { // from class: X.0zbr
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
                            C1906320zb9.LJI(durationMonitor, j2, true, type.ordinal(), metrics.LIZ, metrics.LIZIZ, null);
                        }
                        C1916800zs3.LIZIZ();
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

    public final void sendEventToFe(final String eventName, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IEvent iEvent = new IEvent() { // from class: X.0zsW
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
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return str;
    }

    public Map<String, Object> getLynxParams(boolean z, String str) {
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

    public final void loadUrl(String url, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        BulletContainerView bulletContainerView = this.bulletContainer;
        if (bulletContainerView != null) {
            Context context = bulletContainerView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            bulletContainerView.setActivityWrapper(new C1541590q6s((Activity) context));
            Uri uri = Uri.parse(appendContainerParams(url, this.routerUrl));
            Intrinsics.checkNotNull(uri);
            Uri uriAppendAdapterParams = appendAdapterParams(uri);
            BulletContext orCreateContext = BulletContextManager.Companion.getInstance().getOrCreateContext(bulletContainerView.getBid(), uriAppendAdapterParams, null, false, null);
            ICubeService iCubeServiceCreateICubeServicebyMonsterPlugin = CubeServiceImpl.createICubeServicebyMonsterPlugin(false);
            if (map == null) {
                map = new LinkedHashMap<>();
            }
            bulletContainerView.loadUri(uriAppendAdapterParams, null, orCreateContext, iCubeServiceCreateICubeServicebyMonsterPlugin.getContextProviderFactory(map), this.bulletLifeCycle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String strLJIIL;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2971, viewGroup, false);
        parseData();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initFmp(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initStatusView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        String str = this.routerUrl;
        if (str == null) {
            str = "";
        }
        fetchData(str);
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        if (poiSettingLIZ == null || (strLJIIL = poiSettingLIZ.LJIIL()) == null) {
            strLJIIL = "";
        }
        loadUrl(strLJIIL, getLynxParams(true, ""));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
