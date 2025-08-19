package com.bytedance.android.shopping.buynow.controller;

import X.C2347921Gol;
import X.C2355531H2m;
import X.C337620D5h;
import X.C350340Dhd;
import X.C350500Dht;
import X.C350710DiE;
import X.C352400Dkx;
import X.C352520Dl9;
import X.C352810Dlc;
import X.C353740Dn7;
import X.C353770DnA;
import X.C353840DnH;
import X.C353900DnN;
import X.C354080Dnf;
import X.C5804027z;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.hybrid.utils.SchemaOpenHelper;
import com.bytedance.android.ec.core.utils.RxCompatKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.api.LogPbData;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.controller.CheckPayStatusController;
import com.bytedance.android.shopping.buynow.data.remote.BuyNowApi;
import com.bytedance.android.shopping.buynow.monitor.param.BuyNowOrderNode;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS112S0101000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CheckPayStatusController {
    public final Context LIZ;
    public final BuyNowFragment LIZIZ;
    public final C352400Dkx LIZJ;
    public final IDisposableScope LIZLLL;
    public final C350500Dht LJ;
    public C354080Dnf LJFF;
    public Map<String, ? extends Object> LJI;
    public boolean LJII;
    public int LJIIIIZZ;

    public static final class QueryPayStatusException extends RuntimeException {
        public final String logId;

        public final String getLogId() {
            return this.logId;
        }

        public QueryPayStatusException(String str) {
            this.logId = str;
        }
    }

    public final void LIZJ() {
        String strLJ;
        String str;
        String strLIZIZ;
        ECLiveHybridUtil.enqueueEvent("orderSubmitCompleted", new JSONObject());
        C354080Dnf c354080Dnf = this.LJFF;
        String strLIZIZ2 = null;
        if (c354080Dnf != null) {
            strLJ = c354080Dnf.LJ();
        } else {
            strLJ = null;
        }
        if (Intrinsics.areEqual(strLJ, "xtab_mall_homepage")) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedTabPause", true);
            jSONObject.put("shouldPauseWithoutAnimation", true);
            ECLiveHybridUtil.enqueueEvent("closeInnerHalfPanel", jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("feedTabPause", true);
            jSONObject2.put("unPlay", true);
            ECLiveHybridUtil.enqueueEvent("closePDPHalfPanel", jSONObject2);
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (this.LIZIZ.xV().a.LIZ()) {
            str = "a1.b25587.c5642.d1959";
        } else {
            str = "a1.b7411.c5642.d1959";
        }
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, null);
        btmItemBuilder.withPageFinder(this.LIZIZ.xV().a.LIZLLL);
        btmItemBuilder.setTargetPagesBtm(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a1.b2298.c0.d0", "a1.b4943.c0.d0", "a1.b31.c0.d0", "a1.b32.c0.d0", "a1.b6871.c0.d0"}));
        btmSDK.willJumpToNextPage(btmItemBuilder.build());
        C354080Dnf c354080Dnf2 = this.LJFF;
        if (c354080Dnf2 != null) {
            strLIZIZ = c354080Dnf2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        FragmentActivity fragmentActivityRequireActivity = this.LIZIZ.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        SchemaOpenHelper.openLiveLynxContainer(strLIZIZ, fragmentActivityRequireActivity);
        C353740Dn7 c353740Dn7 = this.LIZIZ.xV().c;
        C354080Dnf c354080Dnf3 = this.LJFF;
        if (c354080Dnf3 != null) {
            strLIZIZ2 = c354080Dnf3.LIZIZ();
        }
        c353740Dn7.getClass();
        c353740Dn7.LIZ("trade_checkpoint", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "goto_page"), TuplesKt.to("target_schema", strLIZIZ2)));
    }

    public final void LIZIZ(final String str) throws Throwable {
        Disposable disposableSubscribe = Completable.timer(400L, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new Action() { // from class: X.0Dml
            @Override // io.reactivex.functions.Action
            public final void run() {
                CheckPayStatusController checkPayStatusController = this.a;
                C352390Dkw.LIZIZ(checkPayStatusController.LIZ, str, checkPayStatusController.LIZIZ);
            }
        }, new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 272), 51));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this.LIZLLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0229  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.controller.CheckPayStatusController.LIZLLL(int, boolean):void");
    }

    public final void LIZ(C353840DnH checkPayStatusParamsWrapper, final int i, String checkStatus, Map<String, ? extends Object> map) {
        Object obj;
        final String str;
        Object obj2;
        Map mutableMap;
        int i2;
        boolean z;
        int i3;
        List<Integer> listEmptyList;
        String queryParam;
        Long lValueOf;
        Map map2;
        C353770DnA c353770DnA;
        Intrinsics.checkNotNullParameter(checkPayStatusParamsWrapper, "checkPayStatusParamsWrapper");
        Intrinsics.checkNotNullParameter(checkStatus, "checkStatus");
        this.LJI = map;
        BuyNowViewModel buyNowViewModelXV = this.LIZIZ.xV();
        buyNowViewModelXV.getClass();
        buyNowViewModelXV.h = "Checking";
        boolean z2 = false;
        if (Intrinsics.areEqual(this.LIZIZ.xV().f, Boolean.TRUE)) {
            BuyNowLog.LIZLLL("selfPayAndCheck", "isNoPwdCombined is true, toggleLoading flag == false");
            BuyNowOrderLoadingController.LIZ(this.LIZIZ.xV().f, false, this.LIZIZ.xV().g, this.LIZJ, this.LIZ);
        }
        C352400Dkx c352400Dkx = this.LIZJ;
        if (c352400Dkx != null) {
            c352400Dkx.LIZIZ(new C352520Dl9(false, false));
        }
        C350500Dht c350500Dht = this.LJ;
        if (c350500Dht != null && (c353770DnA = c350500Dht.LIZIZ) != null) {
            c353770DnA.LIZ(BuyNowOrderNode.ORDER_CHECK_START, System.currentTimeMillis());
        }
        TTCJPayUtils.Companion.getInstance().externalBizReport("request_start", "ecommerce_pay_desk", System.currentTimeMillis(), "电商查单", null);
        Map<?, ?> map3 = checkPayStatusParamsWrapper.LIZ;
        String webcastAppId = null;
        if (map3 != null) {
            obj = map3.get("api_path");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Map<?, ?> map4 = checkPayStatusParamsWrapper.LIZ;
        if (map4 != null) {
            obj2 = map4.get("params");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(map2);
        } else {
            mutableMap = null;
        }
        int size = checkPayStatusParamsWrapper.LIZIZ;
        if (i == 0) {
            List<Integer> list = checkPayStatusParamsWrapper.LIZJ;
            if (list != null) {
                size = list.size();
            }
            i2 = size - 1;
        } else {
            i2 = 0;
        }
        if (str != null && mutableMap != null) {
            if (i == 118) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            mutableMap.put("ttpay_result", Integer.valueOf(i3));
            List<Integer> list2 = checkPayStatusParamsWrapper.LIZJ;
            if (list2 == null || list2.size() <= 1 || (listEmptyList = list2.subList(1, list2.size())) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            C2355531H2m c2355531H2m = new C2355531H2m(i2, listEmptyList, timeUnit);
            IBuyNowQuery iBuyNowQuery = this.LIZIZ.xV().a.LIZ;
            if (iBuyNowQuery != null) {
                queryParam = iBuyNowQuery.getQueryParam("enter_from_live_saas");
            } else {
                queryParam = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(String.valueOf(queryParam), ProfileManager.VERSION);
            BuyNowLog.LIZLLL("selfPayAndCheck", "check pay status api request starts");
            if (checkPayStatusParamsWrapper.LIZJ != null) {
                lValueOf = Long.valueOf(((Number) CollectionsKt___CollectionsKt.first((List) r0)).intValue());
            } else {
                lValueOf = null;
            }
            Completable completableTimer = Completable.timer(C337620D5h.LJII(lValueOf), timeUnit);
            int iLIZ = C2347921Gol.LIZ();
            int iLIZIZ = C2347921Gol.LIZIZ(zAreEqual);
            BuyNowApi.LIZ.getClass();
            BuyNowApi buyNowApi = C350710DiE.LIZJ;
            JSONObject jSONObject = ECHybridGsonUtilKt.toJSONObject(mutableMap);
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null) {
                webcastAppId = iAdapterService.getWebcastAppId();
            }
            Observable observableAndThen = completableTimer.andThen(buyNowApi.queryPayStatus(str, jSONObject, iLIZ, iLIZIZ, webcastAppId));
            Intrinsics.checkNotNullExpressionValue(observableAndThen, "andThen(...)");
            Observable observableDoOnNext = SchedulerUtilKt.io2main(observableAndThen).doOnNext(new AConsumerS95S0100000_7((Function1) new Function1<SsResponse<C353900DnN>, Unit>() { // from class: com.bytedance.android.shopping.buynow.controller.CheckPayStatusController$doRealCheck$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SsResponse<C353900DnN> ssResponse) {
                    C354080Dnf c354080DnfLIZ;
                    boolean z3;
                    String strValueOf;
                    String imprId;
                    LogPbData logPbDataLIZIZ;
                    LogPbData logPbDataLIZIZ2;
                    Integer numLIZJ;
                    Integer numLIZLLL;
                    C353770DnA c353770DnA2;
                    String strLIZIZ;
                    String strLIZ;
                    SsResponse<C353900DnN> ssResponse2 = ssResponse;
                    C353900DnN c353900DnNBody = ssResponse2.body();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    BuyNowLog.LIZLLL("selfPayAndCheck", "check pay status response received");
                    CheckPayStatusController checkPayStatusController = this.this$0;
                    int i4 = i;
                    String imprId2 = null;
                    if (c353900DnNBody != null) {
                        c354080DnfLIZ = c353900DnNBody.LIZ();
                    } else {
                        c354080DnfLIZ = null;
                    }
                    checkPayStatusController.LJFF = c354080DnfLIZ;
                    if (i4 != 116 && i4 != 118) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (c354080DnfLIZ != null) {
                        if (z3) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(c354080DnfLIZ.LIZIZ());
                            sb.append("&show_pay_form=1");
                            strLIZIZ = StringBuilderCache.release(sb);
                        } else {
                            strLIZIZ = c354080DnfLIZ.LIZIZ();
                        }
                        c354080DnfLIZ.LJFF(strLIZIZ);
                        if (c354080DnfLIZ.LIZLLL() != null) {
                            BtmSDK btmSDK = BtmSDK.INSTANCE;
                            String strLIZLLL = c354080DnfLIZ.LIZLLL();
                            PageFinder pageFinderVia = PageFinder.via((Fragment) checkPayStatusController.LIZIZ);
                            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strLIZLLL, pageFinderVia, BcmParams.Companion.fromJSON(c354080DnfLIZ.LIZJ()));
                            C354080Dnf c354080Dnf = checkPayStatusController.LJFF;
                            if (c354080Dnf != null) {
                                String strLIZIZ2 = c354080Dnf.LIZIZ();
                                if (strLIZIZ2 != null) {
                                    strLIZ = C5804027z.LIZ(strLIZIZ2, "source_btm_token", strCreateJumpSourceBtmToken);
                                } else {
                                    strLIZ = null;
                                }
                                c354080Dnf.LJFF(strLIZ);
                            }
                        }
                    }
                    CheckPayStatusController checkPayStatusController2 = this.this$0;
                    int i5 = checkPayStatusController2.LJIIIIZZ + 1;
                    checkPayStatusController2.LJIIIIZZ = i5;
                    C350500Dht c350500Dht2 = checkPayStatusController2.LJ;
                    if (c350500Dht2 != null && (c353770DnA2 = c350500Dht2.LIZIZ) != null) {
                        c353770DnA2.LIZJ(Integer.valueOf(i5), "order_check_loop_count");
                    }
                    if (c353900DnNBody != null && (((numLIZJ = c353900DnNBody.LIZJ()) != null && numLIZJ.intValue() == 0) || ((numLIZLLL = c353900DnNBody.LIZLLL()) != null && numLIZLLL.intValue() == 0))) {
                        Intrinsics.checkNotNull(ssResponse2);
                        C350340Dhd.LIZ(jCurrentTimeMillis, ssResponse2, "/order/yata/confirmOrderRender");
                        C354080Dnf c354080DnfLIZ2 = c353900DnNBody.LIZ();
                        if (c354080DnfLIZ2 != null && c354080DnfLIZ2.LIZ() == 1) {
                            BuyNowLog.LIZLLL("selfPayAndCheck", "check pay status api request successes");
                            C353740Dn7 c353740Dn7 = this.this$0.LIZIZ.xV().c;
                            c353740Dn7.getClass();
                            c353740Dn7.LIZ("wallet_cashier_ds_callback_sdk", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", 1)));
                            BuyNowViewModel buyNowViewModelXV2 = this.this$0.LIZIZ.xV();
                            buyNowViewModelXV2.getClass();
                            buyNowViewModelXV2.h = "success";
                            this.this$0.LIZLLL(i, true);
                            BuyNowViewModel buyNowViewModelXV3 = this.this$0.LIZIZ.xV();
                            buyNowViewModelXV3.getClass();
                            buyNowViewModelXV3.j = "PaySuccess";
                            return Unit.INSTANCE;
                        }
                    } else {
                        BuyNowLog.LIZLLL("selfPayAndCheck", "check pay status api request fails");
                        if (c353900DnNBody == null || (c353900DnNBody.LIZLLL() == null && (c353900DnNBody == null || c353900DnNBody.LIZJ() == null))) {
                            strValueOf = null;
                        } else {
                            strValueOf = String.valueOf(c353900DnNBody.LIZLLL());
                        }
                        C353740Dn7 c353740Dn72 = this.this$0.LIZIZ.xV().c;
                        if (c353900DnNBody != null && (logPbDataLIZIZ = c353900DnNBody.LIZIZ()) != null) {
                            imprId = logPbDataLIZIZ.getImprId();
                        } else {
                            imprId = null;
                        }
                        C352810Dlc.LIZIZ(c353740Dn72, "network error", strValueOf, C337620D5h.LJIIIZ(imprId), C337620D5h.LJIIIZ(str));
                    }
                    if (c353900DnNBody != null && (logPbDataLIZIZ2 = c353900DnNBody.LIZIZ()) != null) {
                        imprId2 = logPbDataLIZIZ2.getImprId();
                    }
                    throw new CheckPayStatusController.QueryPayStatusException(imprId2);
                }
            }, 51));
            Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
            Disposable disposableSubscribe = RxCompatKt.retryWhenCompat(observableDoOnNext, c2355531H2m).doOnError(new AConsumerS95S0100000_7((Function1) new ALambdaS112S0101000_7(this, i, 6), 51)).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(152), 51), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(153), 51));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            DisposableScopeKt.addTo(disposableSubscribe, this.LIZLLL);
            return;
        }
        BuyNowLog.LIZLLL("selfPayAndCheck", "api_path or params are both null");
        C353740Dn7 c353740Dn7 = this.LIZIZ.xV().c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url == null is ");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append(", params == null is ");
        if (mutableMap == null || mutableMap.isEmpty()) {
            z2 = true;
        }
        sb.append(z2);
        C352810Dlc.LIZ(c353740Dn7, "blank_params", StringBuilderCache.release(sb));
    }

    public CheckPayStatusController(Context context, BuyNowFragment buyNowFragment, C352400Dkx c352400Dkx, BuyNowFragment disposableScope, C350500Dht c350500Dht) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buyNowFragment, "buyNowFragment");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZ = context;
        this.LIZIZ = buyNowFragment;
        this.LIZJ = c352400Dkx;
        this.LIZLLL = disposableScope;
        this.LJ = c350500Dht;
    }
}
