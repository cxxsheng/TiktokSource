package com.bytedance.android.shopping.store.home;

import X.C0NU4;
import X.C0NY4;
import X.C0NY5;
import X.C0NZY;
import X.C0NZZ;
import X.C0O0X;
import X.C337620D5h;
import X.C598120NRf;
import X.C598430NSk;
import X.C599580NWv;
import X.C600150NZa;
import X.C600160NZb;
import X.C600170NZc;
import X.C600190NZe;
import X.C600200NZf;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.store.home.ECShopFollowBasePresenter;
import com.bytedance.android.shopping.store.home.api.ECStoreApi;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECFansClubResponse;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeConfig;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeInfoResponse;
import com.bytedance.android.shopping.store.home.entity.FansClubInfo;
import com.bytedance.android.shopping.store.home.entity.FansClubScene;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.repository.dto.StoreFollowGiftConfig;
import com.bytedance.android.shopping.store.repository.dto.StoreV3DeleteCommitDTO;
import com.bytedance.android.shopping.store.repository.dto.StoreV3FollowCommitDTO;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECShopFollowBasePresenter extends ECShopBasePresenter implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int G = 0;
    public final C0NZZ A;
    public final C600160NZb B;
    public final C0NY5 C;
    public final C600150NZa D;
    public final C600170NZc E;
    public final C600200NZf F;
    public StoreFollowGiftConfig r;
    public StoreFollowGiftConfig s;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f7220t;
    public boolean u;
    public boolean v;
    public String w;
    public boolean x;
    public final C600190NZe y;
    public final C0NY4 z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        i0().getLifecycle().removeObserver(this);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.store.follow_status_update", this.z);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.fans_club.join_result", this.A);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.fans_club.exit_result", this.B);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.store.follow_status_change", this.C);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.fans_club.update_info", this.D);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.fans_club.get_all_coupon", this.E);
    }

    public final void M0() {
        Observable observableIo2main;
        ECStoreApi.LIZ.getClass();
        ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
        if (eCStoreApi != null) {
            String secShopId = d0().f.getSecShopId();
            JsonUtil jsonUtil = JsonUtil.INSTANCE;
            C599580NWv c599580NWv = ECStoreHomeConfig.Companion;
            ECStoreParam eCStoreParam = d0().f;
            c599580NWv.getClass();
            Observable<ECStoreHomeInfoResponse> homeInfo = eCStoreApi.getHomeInfo("/shop/home/info/", secShopId, jsonUtil.convert2MapOrNull(C599580NWv.LIZ(eCStoreParam)), (String) d0().f.getPassThroughParam("pass_through_api"), d0().f.getApiExtParam(), 0, ECHybridGsonUtilKt.toJSONString(ECShopABSettings.LIZ.LIZJ()));
            if (homeInfo != null && (observableIo2main = SchedulerUtilKt.io2main(homeInfo)) != null) {
                observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 277), 47), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 278), 47));
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        Observable<ECFansClubResponse> fansClubInfo;
        Observable observableIo2main;
        if (this.v) {
            ECStoreApi.LIZ.getClass();
            ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
            if (eCStoreApi != null && (fansClubInfo = eCStoreApi.getFansClubInfo(d0().f.getStoreAccountParam().getUserId(), Integer.valueOf(FansClubScene.Shop.ordinal()), Boolean.TRUE)) != null && (observableIo2main = SchedulerUtilKt.io2main(fansClubInfo)) != null) {
                observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 279), 47), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(139), 47));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0NY4] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NZZ] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0NZb] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0NY5] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0NZa] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0NZc] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0NZf] */
    public ECShopFollowBasePresenter(Fragment fragment) {
        super(fragment);
        this.x = true;
        this.y = new C600190NZe();
        this.z = new IECJsEventSubscriber() { // from class: X.0NY4
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                int iOptInt = params.optInt("follow_status");
                int iOptInt2 = params.optInt("update_from_remote");
                String strOptString = params.optString("sec_shop_id");
                String strOptString2 = params.optString("gift_data");
                if (!Intrinsics.areEqual(strOptString, this.LIZ.d0().f.getSecShopId())) {
                    return;
                }
                if (iOptInt2 == 1) {
                    this.LIZ.d0().gl1(this.LIZ.getQContext().context());
                    return;
                }
                boolean z = false;
                if (iOptInt != 0) {
                    if (iOptInt == 1) {
                        this.LIZ.d0().V0 = strOptString2;
                        ECShopFollowBasePresenter eCShopFollowBasePresenter = this.LIZ;
                        StoreFollowGiftConfig storeFollowGiftConfig = eCShopFollowBasePresenter.r;
                        if (storeFollowGiftConfig == null || !StringUtilsKt.isNonNullOrEmpty(storeFollowGiftConfig.getText())) {
                            z = true;
                        }
                        eCShopFollowBasePresenter.x = z;
                        this.LIZ.S0(null, true);
                        return;
                    }
                    return;
                }
                this.LIZ.S0(null, false);
            }
        };
        this.A = new IECJsEventSubscriber() { // from class: X.0NZZ
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                boolean zOptBoolean = params.optBoolean("success");
                String strOptString = params.optString("author_id");
                int iOptInt = params.optInt("level");
                if (Intrinsics.areEqual(strOptString, this.LIZ.d0().f.getStoreAccountParam().getUserId()) && zOptBoolean) {
                    ECShopFollowBasePresenter eCShopFollowBasePresenter = this.LIZ;
                    eCShopFollowBasePresenter.v = true;
                    eCShopFollowBasePresenter.w = String.valueOf(iOptInt);
                    ECShopFollowBasePresenter eCShopFollowBasePresenter2 = this.LIZ;
                    eCShopFollowBasePresenter2.x = true;
                    eCShopFollowBasePresenter2.S0(null, true);
                }
            }
        };
        this.B = new IECJsEventSubscriber() { // from class: X.0NZb
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                boolean zOptBoolean = params.optBoolean("success");
                if (Intrinsics.areEqual(params.optString("author_id"), this.LIZ.d0().f.getStoreAccountParam().getUserId()) && zOptBoolean) {
                    ECShopFollowBasePresenter eCShopFollowBasePresenter = this.LIZ;
                    eCShopFollowBasePresenter.v = false;
                    eCShopFollowBasePresenter.x = true;
                    eCShopFollowBasePresenter.getClass();
                    this.LIZ.Y0(null, true, false);
                }
            }
        };
        this.C = new IECJsEventSubscriber() { // from class: X.0NY5
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                StoreFollowGiftConfig storeFollowGiftConfig;
                Intrinsics.checkNotNullParameter(params, "params");
                boolean zOptBoolean = params.optBoolean("follow_status");
                if (!Intrinsics.areEqual(params.optString("sec_shop_id"), this.LIZ.d0().f.getSecShopId())) {
                    return;
                }
                if (zOptBoolean && (storeFollowGiftConfig = this.LIZ.r) != null && StringUtilsKt.isNonNullOrEmpty(storeFollowGiftConfig.getText())) {
                    this.LIZ.x = false;
                }
                this.LIZ.S0(null, zOptBoolean);
            }
        };
        this.D = new IECJsEventSubscriber() { // from class: X.0NZa
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("author_id");
                int iOptInt = params.optInt("level");
                if (Intrinsics.areEqual(strOptString, this.LIZ.d0().f.getStoreAccountParam().getUserId()) && !Intrinsics.areEqual(String.valueOf(iOptInt), this.LIZ.w)) {
                    ECShopFollowBasePresenter eCShopFollowBasePresenter = this.LIZ;
                    eCShopFollowBasePresenter.x = true;
                    eCShopFollowBasePresenter.getClass();
                    this.LIZ.Y0(String.valueOf(iOptInt), true, true);
                }
            }
        };
        this.E = new IECJsEventSubscriber() { // from class: X.0NZc
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (!Intrinsics.areEqual(params.optString("author_id"), this.LIZ.d0().f.getStoreAccountParam().getUserId())) {
                    return;
                }
                ECShopFollowBasePresenter eCShopFollowBasePresenter = this.LIZ;
                eCShopFollowBasePresenter.x = false;
                eCShopFollowBasePresenter.getClass();
                ECShopFollowBasePresenter eCShopFollowBasePresenter2 = this.LIZ;
                eCShopFollowBasePresenter2.Y0(eCShopFollowBasePresenter2.w, true, true);
            }
        };
        this.F = new C0NZY() { // from class: X.0NZf
            @Override // X.C0NZY
            public final void LIZIZ(String position) {
                Intrinsics.checkNotNullParameter(position, "position");
                this.LIZ.Q0("", position);
            }

            @Override // X.C0NZY
            public final void LIZ(String str, String position) {
                Intrinsics.checkNotNullParameter(position, "position");
                this.LIZ.R0(str, position);
            }
        };
    }

    public final void U0(int i) throws JSONException {
        JSONObject jSONObject;
        IECHostAppInfo iECHostAppInfo;
        try {
            jSONObject = new JSONObject(d0().V0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.ecs67", "noly", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("coupon_id");
        boolean zOptBoolean = jSONObject.optBoolean("continue_apply");
        Object objOpt = jSONObject.opt("status_code");
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null && (iECHostAppInfo = iECHostService.getIECHostAppInfo()) != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("eventName", "UPDATE_FOLLOW_STATUS");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("couponId", strOptString);
            jSONObject3.put("continueApply", zOptBoolean);
            jSONObject3.put("statusCode", objOpt);
            jSONObject3.put("followStatus", i);
            jSONObject2.put("data", jSONObject3);
            iECHostAppInfo.notifyRnAndH5(jSONObject2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("couponId", strOptString);
        linkedHashMap.put("continueApply", Boolean.valueOf(zOptBoolean));
        linkedHashMap.put("statusCode", objOpt);
        linkedHashMap.put("followStatus", Integer.valueOf(i));
        ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "KEY_EVENT_FOLLOW_STATE", "1003", linkedHashMap, true, false));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        i0().getLifecycle().addObserver(this);
        d0().I = this.F;
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 31), false);
        d0().L.LIZIZ(i0(), new AObjectS152S0100000_14(this, 32), false);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.store.follow_status_update", this.z);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.fans_club.join_result", this.A);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.fans_club.exit_result", this.B);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.store.follow_status_change", this.C);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.fans_club.update_info", this.D);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.fans_club.get_all_coupon", this.E);
        d0().n4.LIZJ(i0(), new AObjectS152S0100000_14(this, 33));
        d0().C1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 34), false);
    }

    public final void S0(StoreFollowGiftConfig storeFollowGiftConfig, boolean z) {
        String str;
        int i;
        JSONObject jSONObject = d0().F4;
        if (z) {
            str = "follow";
        } else {
            str = "follow_cancel";
        }
        C0NU4.LJ(str, "button", "shop_window_ad", d0().ll1(), jSONObject);
        this.r = storeFollowGiftConfig;
        d0().P0.setValue(Boolean.valueOf(z));
        d0().f.setFollowStatus(Integer.valueOf(z ? 1 : 0));
        ECStoreParam eCStoreParam = d0().f;
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        eCStoreParam.setFollowStatus(i);
        Y0(this.w, z, this.v);
        if (z) {
            U0(1);
        } else {
            if (!z) {
                U0(0);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public final void Q0(String str, String str2) {
        int i;
        Observable observableIo2main;
        String str3;
        Observable observableIo2main2;
        Integer followStatus = d0().f.getFollowStatus();
        if (followStatus != null) {
            int iIntValue = followStatus.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    ECStoreApi.LIZ.getClass();
                    ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
                    if (eCStoreApi != null) {
                        String secUserId = d0().f.getStoreAccountParam().getSecUserId();
                        Intrinsics.checkNotNull(secUserId);
                        Observable<StoreV3DeleteCommitDTO> observableDeleteFollowCommit = eCStoreApi.deleteFollowCommit(secUserId);
                        if (observableDeleteFollowCommit != null && (observableIo2main2 = SchedulerUtilKt.io2main(observableDeleteFollowCommit)) != null) {
                            observableIo2main2.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 273), 47), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 274), 47));
                        }
                    }
                }
                i = R.string.__res_0x7f11294d;
            } else {
                ECStoreApi.LIZ.getClass();
                ECStoreApi eCStoreApi2 = C598430NSk.LIZIZ;
                if (eCStoreApi2 != null) {
                    String secUserId2 = d0().f.getStoreAccountParam().getSecUserId();
                    Intrinsics.checkNotNull(secUserId2);
                    Observable<StoreV3FollowCommitDTO> observableDoFollowCommit = eCStoreApi2.doFollowCommit(secUserId2, null, null, (String) d0().f.getPassThroughParam("pass_through_api"));
                    if (observableDoFollowCommit != null && (observableIo2main = SchedulerUtilKt.io2main(observableDoFollowCommit)) != null) {
                        observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 275), 47), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 276), 47));
                    }
                }
                i = R.string.__res_0x7f112962;
            }
            String string = ResUtilKt.getString(i);
            ECStoreViewModel eCStoreViewModelD0 = d0();
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            C598120NRf c598120NRf = d0().W;
            if (c598120NRf != null && c598120NRf.LJIIIZ()) {
                str3 = "a1.b0715.c722556.d29819";
            } else {
                str3 = "a1.b6269.c5887.d3100";
            }
            PageFinder pageFinderVia = PageFinder.via(getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(str3, pageFinderVia);
            ArrayList arrayList = new ArrayList(mapCreateReportParams.size());
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                arrayList.add(TuplesKt.to(entry.getKey(), String.valueOf(entry.getValue())));
            }
            eCStoreViewModelD0.doEventAction("click_store_follow", MapsKt__MapsKt.toMap(arrayList), TuplesKt.to("position", str2), TuplesKt.to("author_id", d0().f.getStoreAccountParam().getUserId()), TuplesKt.to("entrance_location", "others_homepage"), TuplesKt.to("enter_from", "others_homepage"), TuplesKt.to("store_type", "shop"), TuplesKt.to("button_status", string), TuplesKt.to("icon_name", str));
            if (iIntValue == 0) {
                C0O0X.LIZJ("shop_follow_shop", PostActionType.DO);
            }
        }
    }

    public final void R0(String str, String str2) {
        String strRelease;
        String str3;
        StoreFollowGiftConfig storeFollowGiftConfig;
        String fansClubUrl;
        if (this.u && Intrinsics.areEqual(d0().P0.getValue(), Boolean.TRUE)) {
            FansClubInfo fansInfo = d0().f.getFansInfo();
            if (fansInfo != null && (fansClubUrl = fansInfo.getFansClubUrl()) != null) {
                ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(fansClubUrl);
                eCUrlBuilder.addParam("author_id", d0().f.getStoreAccountParam().getUserId());
                eCUrlBuilder.addParam("sec_shop_id", d0().f.getSecShopId());
                eCUrlBuilder.addParam("shop_id", d0().f.getShopId());
                String strBuild = eCUrlBuilder.build();
                ECRouterService eCRouterService = ECRouterService.INSTANCE;
                QContext qContext = getQContext();
                Context contextFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                if (!(contextFindFragmentActivity instanceof FragmentActivity) || contextFindFragmentActivity == null) {
                    contextFindFragmentActivity = qContext.context();
                    if (!(contextFindFragmentActivity instanceof FragmentActivity) || contextFindFragmentActivity == null) {
                        contextFindFragmentActivity = ECAppInfoService.INSTANCE.getApplicationContext();
                    }
                }
                eCRouterService.openSchema(contextFindFragmentActivity, strBuild);
            }
            ECStoreViewModel eCStoreViewModelD0 = d0();
            Pair<String, String>[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("fans_club_type", "ecom_fans_club");
            pairArr[1] = TuplesKt.to("position", str2);
            pairArr[2] = TuplesKt.to("fans_club_channel", "shop");
            pairArr[3] = TuplesKt.to("entrance_location", d0().f.getEntranceLocation());
            if (C337620D5h.LIZJ(this.w)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("level_");
                sb.append(this.w);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "not_in";
            }
            pairArr[4] = TuplesKt.to("ecom_fans_status", strRelease);
            pairArr[5] = TuplesKt.to("anchor_id", d0().f.getStoreAccountParam().getUserId());
            pairArr[6] = TuplesKt.to("shop_id", d0().f.getShopId());
            if (this.x && (storeFollowGiftConfig = this.s) != null && StringUtilsKt.isNonNullOrEmpty(storeFollowGiftConfig.getText())) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            pairArr[7] = TuplesKt.to("is_with_coupon", str3);
            eCStoreViewModelD0.doEventAction("livesdk_ecom_fans_club_entrance_click", pairArr);
            return;
        }
        Q0(str, str2);
    }

    public final void Y0(String str, boolean z, boolean z2) {
        if (this.u && z) {
            C600190NZe c600190NZe = this.y;
            c600190NZe.LIZJ = true;
            c600190NZe.LIZIZ = false;
            c600190NZe.LJ = true;
            c600190NZe.LJIIIIZZ = z2;
            c600190NZe.LJII = str;
            c600190NZe.LJI = this.s;
            c600190NZe.LIZLLL = this.x;
        } else {
            C600190NZe c600190NZe2 = this.y;
            c600190NZe2.LIZJ = false;
            c600190NZe2.LIZIZ = true;
            c600190NZe2.LJ = z;
            c600190NZe2.LJIIIIZZ = z2;
            c600190NZe2.LJII = str;
            c600190NZe2.LJFF = this.r;
        }
        d0().f7284J.setValue(this.y);
    }
}
