package com.bytedance.android.shopping.buynow.starter;

import X.C0D8O;
import X.C0DV5;
import X.C337620D5h;
import X.C349570DgO;
import X.C349650DgW;
import X.C349740Dgf;
import X.C349770Dgi;
import X.C349960Dh1;
import X.C350060DhB;
import X.C350090DhE;
import X.C350120DhH;
import X.C350170DhM;
import X.C350190DhO;
import X.C350230DhS;
import X.C350240DhT;
import X.C350250DhU;
import X.C350260DhV;
import X.C350280DhX;
import X.C350400Dhj;
import X.C350460Dhp;
import X.C350490Dhs;
import X.C350500Dht;
import X.C350530Dhw;
import X.C350560Dhz;
import X.C350670DiA;
import X.C350680DiB;
import X.C352510Dl8;
import X.C363220E5t;
import X.C507801rd;
import X.InterfaceC349950Dh0;
import X.InterfaceC352450Dl2;
import X.InterfaceC362410E2q;
import Y.ACallableS46S0300000_7;
import Y.AOSubscribeS16S0500000_7;
import android.content.Context;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.buynow.BuyNowBizCode;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyStyleParams;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.buynow.container.BuyNowHalfScreenDialogFragment;
import com.bytedance.android.shopping.buynow.data.model.BuyNowOrderSchema;
import com.bytedance.android.shopping.buynow.monitor.param.BuyNowFirstScreenNode;
import com.bytedance.android.shopping.buynow.opt.BuyNowPrefetcher;
import com.bytedance.android.shopping.buynow.slice.BuyNowTemplateMgr;
import com.bytedance.android.shopping.buynow.starter.BuyNowStarterOpt;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.sku.common.utils.SkuBuyNowPanelHeightHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class BuyNowStarterOpt implements InterfaceC352450Dl2, InterfaceC362410E2q {
    public static final /* synthetic */ int p = 0;
    public final /* synthetic */ C0DV5 a;
    public final String b;
    public final IOrderSchema c;
    public final IChainMonitor d;
    public final C349770Dgi e;
    public final String f;
    public final C350170DhM g;
    public final C363220E5t h;
    public C349570DgO i;
    public final C350500Dht j;
    public final Map<String, ? extends Object> k;
    public C352510Dl8 l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super C352510Dl8, Unit> f7083m;
    public boolean n;
    public Function0<Unit> o;

    static {
        new C349740Dgf();
    }

    @Override // X.InterfaceC362410E2q
    public final void LJLLILLLL() {
        this.a.LJLLILLLL();
    }

    @Override // X.InterfaceC362410E2q
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // X.InterfaceC352450Dl2
    public final boolean LIZLLL() {
        return this.n;
    }

    @Override // X.InterfaceC352450Dl2
    public final C352510Dl8 LJ() {
        return this.l;
    }

    @Override // X.InterfaceC352450Dl2
    public final Map<String, Object> LJI() {
        return this.k;
    }

    @Override // X.InterfaceC352450Dl2
    public final C349570DgO LJIIIIZZ() {
        return this.i;
    }

    public final String LJIIJ() {
        return this.b;
    }

    @Override // X.InterfaceC352450Dl2
    public final IBuyNowQuery getOrderSchema() {
        return this.c;
    }

    @Override // X.InterfaceC352450Dl2
    public final C363220E5t getPageInfo() {
        return this.h;
    }

    @Override // X.InterfaceC352450Dl2
    public final String getSourceBtmToken() {
        return this.f;
    }

    @Override // X.InterfaceC352450Dl2
    public final boolean LJIIIZ() {
        return Intrinsics.areEqual(this.c.getHost(), "continue_pay");
    }

    @Override // X.InterfaceC352450Dl2
    public final void release() {
        Disposable disposable;
        Lazy lazy = BuyNowLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyNowStarter release ");
        sb.append(this.b);
        BuyNowLog.LIZ("BuyNowStarter", StringBuilderCache.release(sb));
        LJLLILLLL();
        Map<String, UltimateBuyCacheQueryHelper> map = UltimateBuyCacheHelper.LIZIZ;
        String sessionId = this.b;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Map<String, UltimateBuyCacheQueryHelper> map2 = UltimateBuyCacheHelper.LIZIZ;
        UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelper = (UltimateBuyCacheQueryHelper) ((LinkedHashMap) map2).get(sessionId);
        if (ultimateBuyCacheQueryHelper != null && (disposable = ultimateBuyCacheQueryHelper.LIZLLL) != null) {
            disposable.dispose();
        }
        map2.remove(sessionId);
    }

    @Override // X.InterfaceC352450Dl2
    public final void LIZJ(Function1<? super C352510Dl8, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f7083m = callback;
    }

    @Override // X.InterfaceC352450Dl2
    public final void LJII(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.o = callback;
    }

    @Override // X.InterfaceC352450Dl2
    public final void LIZIZ(Object btmNode) {
        Intrinsics.checkNotNullParameter(btmNode, "btmNode");
        this.g.LIZJ = new WeakReference<>(btmNode);
    }

    public final void LJIIJJI(Context context) {
        JSONObject entranceInfoJsonObject;
        BuyNowBizCode buyNowBizCode;
        Float fValueOf;
        String queryParam;
        String queryParam2;
        String str;
        Boolean boolValueOf;
        String queryParam3;
        JSONObject jSONObjectOrNull;
        Boolean boolValueOf2;
        Map<String, String> allQueryParams;
        C350460Dhp c350460Dhp;
        IVideoFloatWindowAdapter liveWindowService;
        String string;
        C350460Dhp c350460Dhp2;
        C350460Dhp c350460Dhp3;
        C350460Dhp c350460Dhp4;
        C350460Dhp c350460Dhp5;
        Intrinsics.checkNotNullParameter(context, "context");
        if (BuyNowPerformanceOpt.LJ()) {
            return;
        }
        ECSdk eCSdk = ECSdk.INSTANCE;
        IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) eCSdk.getService(IShoppingPerfOptService.class);
        if (iShoppingPerfOptService != null) {
            iShoppingPerfOptService.requestBlockGc(context, 1000L);
        }
        C350500Dht c350500Dht = this.j;
        if (c350500Dht != null && (c350460Dhp5 = c350500Dht.LIZ) != null) {
            MonitorScenes scene = MonitorScenes.EC_PERF_PAGE_START_BUY_NOW;
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (!c350460Dhp5.LJIIIIZZ) {
                c350460Dhp5.LJIIIIZZ = true;
            }
        }
        C350500Dht c350500Dht2 = this.j;
        if (c350500Dht2 != null && (c350460Dhp4 = c350500Dht2.LIZ) != null) {
            c350460Dhp4.LIZ(BuyNowFirstScreenNode.INITIAL, System.currentTimeMillis());
        }
        C350500Dht c350500Dht3 = this.j;
        if (c350500Dht3 != null && (c350460Dhp3 = c350500Dht3.LIZ) != null) {
            c350460Dhp3.LIZ(BuyNowFirstScreenNode.PRELOAD_TEMPLATE_START, System.currentTimeMillis());
        }
        C350500Dht c350500Dht4 = this.j;
        if (c350500Dht4 != null && (c350460Dhp2 = c350500Dht4.LIZ) != null) {
            c350460Dhp2.LIZ(BuyNowFirstScreenNode.PRELOAD_TEMPLATE_END, System.currentTimeMillis());
        }
        IEntranceInfo iEntranceInfoEntranceInfoInMega = this.c.entranceInfoInMega();
        if (iEntranceInfoEntranceInfoInMega == null) {
            iEntranceInfoEntranceInfoInMega = this.c.entranceInfoInUrl();
        }
        Object obj = null;
        if (BuyNowPerformanceOpt.LIZIZ() && this.c.LIZIZ()) {
            if (this.i == null) {
                this.i = new C349570DgO();
            }
            C349570DgO c349570DgO = this.i;
            if (c349570DgO != null) {
                if (iEntranceInfoEntranceInfoInMega != null) {
                    string = iEntranceInfoEntranceInfoInMega.getString("recommend_info");
                } else {
                    string = null;
                }
                c349570DgO.LIZIZ = string;
                if (iEntranceInfoEntranceInfoInMega != null) {
                    iEntranceInfoEntranceInfoInMega.delete("recommend_info");
                }
            }
        }
        String str2 = this.f;
        if (iEntranceInfoEntranceInfoInMega != null) {
            entranceInfoJsonObject = iEntranceInfoEntranceInfoInMega.getEntranceInfoJsonObject();
        } else {
            entranceInfoJsonObject = null;
        }
        this.c.LIZJ(C349960Dh1.LIZ(str2, "buyNow", entranceInfoJsonObject));
        LJFF(context, true);
        if (this.c.LIZIZ()) {
            buyNowBizCode = BuyNowBizCode.YATA_SKUBUY;
        } else if (LJIIIZ()) {
            buyNowBizCode = BuyNowBizCode.CONTINUE_PAY;
        } else {
            buyNowBizCode = BuyNowBizCode.BUY;
        }
        BuyNowTemplateMgr.LIZ(context, buyNowBizCode, true);
        if (C350670DiA.LIZJ(this.c)) {
            C350680DiB.LIZ(context);
        }
        IOrderSchema iOrderSchema = this.c;
        BuyNowLog.LIZ("BuyNowStarter", "presentNativeBuyNow");
        IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloatInNextLifecycle();
        }
        C350500Dht c350500Dht5 = this.j;
        if (c350500Dht5 != null && (c350460Dhp = c350500Dht5.LIZ) != null) {
            c350460Dhp.LIZ(BuyNowFirstScreenNode.CONTAINER_INIT_START, System.currentTimeMillis());
        }
        if (this.c.LIZIZ()) {
            C350530Dhw c350530Dhw = BuyNowHalfScreenDialogFragment.Companion;
            String str3 = this.b;
            int iLJIILJJIL = C337620D5h.LJIILJJIL(this.c.getQueryParam("height_percent"), 0);
            String queryParam4 = this.c.getQueryParam("scene_type");
            float fLJIIL = C337620D5h.LJIIL(0.5f, this.c.getQueryParam("mask_alpha"));
            Lazy lazy = SkuBuyNowPanelHeightHelper.LIZ;
            C350530Dhw.LIZIZ(c350530Dhw, context, null, str3, new UltimateBuyStyleParams(SkuBuyNowPanelHeightHelper.LIZ(Integer.valueOf(iLJIILJJIL), queryParam4), Float.valueOf(fLJIIL)), this.e, this.f, null, C350260DhV.LIZ(this.c), C337620D5h.LJIILJJIL(this.c.getQueryParam("ultimate_buy_ab"), 0), 2);
        } else if (C350670DiA.LIZJ(iOrderSchema)) {
            C350530Dhw c350530Dhw2 = BuyNowHalfScreenDialogFragment.Companion;
            String str4 = this.b;
            if (iOrderSchema != null && (queryParam2 = iOrderSchema.getQueryParam("mask_alpha")) != null) {
                fValueOf = Float.valueOf(Float.parseFloat(queryParam2));
            } else {
                fValueOf = null;
            }
            BuyNowOrderSchema buyNowOrderSchemaLIZ = C350260DhV.LIZ(this.c);
            if (iOrderSchema != null) {
                queryParam = iOrderSchema.getQueryParam("height_percent");
            } else {
                queryParam = null;
            }
            if (!(queryParam instanceof String)) {
                queryParam = null;
            }
            float fLJIIL2 = C337620D5h.LJIIL(73.0f, queryParam) / 100.0f;
            String str5 = this.f;
            c350530Dhw2.getClass();
            C350530Dhw.LIZ(context, str4, null, fValueOf, buyNowOrderSchemaLIZ, fLJIIL2, str5);
        } else {
            C350560Dhz.LIZ(context, this.b, null, C350260DhV.LIZ(this.c), this.f);
        }
        Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
        if (this.c.LIZIZ()) {
            str = "UltimateBuy";
        } else {
            str = "BuyNow";
        }
        ECParamTrackerCenter.LIZLLL(str, this.b);
        String str6 = this.b;
        IOrderSchema iOrderSchema2 = this.c;
        iOrderSchema2.LIZ();
        C0D8O.LIZ(iOrderSchema2, str6);
        EventActionImpl eventActionImpl = new EventActionImpl();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IOrderSchema iOrderSchema3 = this.c;
        if (iOrderSchema3 != null && (allQueryParams = iOrderSchema3.getAllQueryParams()) != null) {
            linkedHashMap.putAll(allQueryParams);
        }
        linkedHashMap.put("buynow_session_id", this.b);
        IOrderSchema iOrderSchema4 = this.c;
        if (iOrderSchema4 != null) {
            boolValueOf = Boolean.valueOf(iOrderSchema4.isH5BuyNow());
        } else {
            boolValueOf = null;
        }
        if (!C337620D5h.LJIIIIZZ(boolValueOf)) {
            if (iOrderSchema4 != null) {
                boolValueOf2 = Boolean.valueOf(iOrderSchema4.isNativeBuyNow());
            } else {
                boolValueOf2 = null;
            }
            C337620D5h.LJIIIIZZ(boolValueOf2);
        }
        linkedHashMap.put("EVENT_PAGE_TECHNOLOGY", null);
        IOrderSchema iOrderSchema5 = this.c;
        if (iOrderSchema5 != null && (queryParam3 = iOrderSchema5.getQueryParam("eztf_sdk_extra")) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(queryParam3)) != null) {
            obj = jSONObjectOrNull.get("source_page");
        }
        linkedHashMap.put("eztf_source_page", obj);
        eventActionImpl.LIZJ("enter_buynow_page", linkedHashMap);
        if (this.c.LIZIZ()) {
            new EventActionImpl().LIZJ("enter_submit_orders", MapsKt__MapsKt.mapOf(TuplesKt.to("page_scene", ProfileManager.VERSION), TuplesKt.to("scene_type", this.c.getQueryParam("scene_type"))));
        }
    }

    @Override // X.InterfaceC352450Dl2
    public final void LIZ(Context context, C350250DhU nextData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nextData, "nextData");
        if (this.c.LIZIZ()) {
            boolean zAreEqual = Intrinsics.areEqual(String.valueOf(this.c.getQueryParam("enter_from_live_saas")), ProfileManager.VERSION);
            int iLIZ = C350670DiA.LIZ(this.c);
            Map<String, UltimateBuyCacheQueryHelper> map = UltimateBuyCacheHelper.LIZIZ;
            UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelperLIZLLL = UltimateBuyCacheHelper.LIZLLL(this.c, this.b);
            if (ultimateBuyCacheQueryHelperLIZLLL != null) {
                ultimateBuyCacheQueryHelperLIZLLL.LIZIZ(zAreEqual, nextData, iLIZ, new ALambdaS891S0100000_7(this, 285));
            }
        }
    }

    @Override // X.InterfaceC352450Dl2
    public final void LJFF(Context context, final boolean z) {
        String str;
        C350460Dhp c350460Dhp;
        C350460Dhp c350460Dhp2;
        Intrinsics.checkNotNullParameter(context, "context");
        C350500Dht c350500Dht = this.j;
        if (c350500Dht != null && (c350460Dhp2 = c350500Dht.LIZ) != null) {
            c350460Dhp2.LIZ(BuyNowFirstScreenNode.REQUEST_START, System.currentTimeMillis());
        }
        C350090DhE c350090DhE = new C350090DhE(this.c, this.g);
        C350500Dht c350500Dht2 = this.j;
        if (c350500Dht2 != null && (c350460Dhp = c350500Dht2.LIZ) != null) {
            c350460Dhp.LIZ(BuyNowFirstScreenNode.QUERY_PARAM_START, System.currentTimeMillis());
        }
        C350400Dhj c350400DhjLIZ = BuyNowPrefetcher.LIZ(c350090DhE.LIZ);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BuyNowPrefetcher");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryBuyNow cache key ");
        sb.append(c350400DhjLIZ);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        Map<String, UltimateBuyCacheQueryHelper> map = UltimateBuyCacheHelper.LIZIZ;
        IOrderSchema iOrderSchema = c350090DhE.LIZ;
        C350170DhM c350170DhM = c350090DhE.LIZIZ;
        C350400Dhj c350400Dhj = null;
        if (c350170DhM == null || (str = c350170DhM.LIZ) == null) {
            str = "";
        }
        UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelperLIZLLL = UltimateBuyCacheHelper.LIZLLL(iOrderSchema, str);
        C350280DhX c350280DhXLIZJ = UltimateBuyCacheHelper.LIZJ(c350400DhjLIZ);
        if (c350280DhXLIZJ != null) {
            c350090DhE.LIZ.replaceOrAppendParam("has_used_client_cache", "true");
        }
        C350230DhS c350230DhSLIZ = c350090DhE.LIZ(false);
        InterfaceC349950Dh0 interfaceC349950Dh0 = c350090DhE.LIZJ;
        if ((interfaceC349950Dh0 instanceof C350120DhH) && interfaceC349950Dh0 != null && ultimateBuyCacheQueryHelperLIZLLL != null) {
            if (c350400DhjLIZ instanceof C350400Dhj) {
                c350400Dhj = c350400DhjLIZ;
            }
            Object linkedHashMap = c350090DhE.LIZLLL;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            Pair<C350120DhH, ? extends Map<String, String>> pair = new Pair<>(interfaceC349950Dh0, linkedHashMap);
            ultimateBuyCacheQueryHelperLIZLLL.LIZJ = c350400Dhj;
            ultimateBuyCacheQueryHelperLIZLLL.LIZIZ = pair;
        }
        if (c350500Dht2 != null) {
            C350460Dhp c350460Dhp3 = c350500Dht2.LIZ;
            if (c350460Dhp3 != null) {
                c350460Dhp3.LIZ(BuyNowFirstScreenNode.QUERY_PARAM_END, System.currentTimeMillis());
            }
            C350460Dhp c350460Dhp4 = c350500Dht2.LIZ;
            if (c350460Dhp4 != null) {
                c350460Dhp4.LIZ(BuyNowFirstScreenNode.FETCH_START, System.currentTimeMillis());
            }
            C350460Dhp c350460Dhp5 = c350500Dht2.LIZ;
            if (c350460Dhp5 != null) {
                c350460Dhp5.LIZ(BuyNowFirstScreenNode.NATIVE_NET_START, System.currentTimeMillis());
            }
        }
        Observable observableCreate = Observable.create(new AOSubscribeS16S0500000_7(c350230DhSLIZ, c350400DhjLIZ, ultimateBuyCacheQueryHelperLIZLLL, c350500Dht2, c350090DhE, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableDefer = Observable.defer(new ACallableS46S0300000_7(c350280DhXLIZJ, ultimateBuyCacheQueryHelperLIZLLL, c350090DhE, 3));
        Intrinsics.checkNotNullExpressionValue(observableDefer, "defer(...)");
        Observable observableMerge = Observable.merge(observableCreate, observableDefer);
        Intrinsics.checkNotNullExpressionValue(observableMerge, "merge(...)");
        observableMerge.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C350240DhT>() { // from class: X.0DhQ
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                BuyNowStarterOpt buyNowStarterOpt = this.a;
                C352510Dl8 c352510Dl8 = new C352510Dl8(buyNowStarterOpt.LJIIJ(), null, new C350410Dhk(null, null, null), z, e, C0HNX.LIZ(e), 0, false, false, 384);
                buyNowStarterOpt.l = c352510Dl8;
                Function1<? super C352510Dl8, Unit> function1 = buyNowStarterOpt.f7083m;
                if (function1 != null) {
                    function1.invoke(c352510Dl8);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
            /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
            @Override // io.reactivex.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onNext(X.C350240DhT r14) {
                /*
                    r13 = this;
                    X.0DhT r14 = (X.C350240DhT) r14
                    java.lang.String r0 = "t"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    com.bytedance.android.shopping.buynow.starter.BuyNowStarterOpt r0 = r13.a
                    r11 = 1
                    r0.n = r11
                    kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.o
                    if (r0 == 0) goto L13
                    r0.invoke()
                L13:
                    com.bytedance.android.shopping.buynow.starter.BuyNowStarterOpt r1 = r13.a
                    X.0Dl8 r2 = new X.0Dl8
                    java.lang.String r3 = r1.LJIIJ()
                    java.lang.String r4 = r14.LIZIZ
                    X.0Dhk r5 = r14.LIZ
                    boolean r6 = r2
                    r7 = 0
                    int r9 = r14.LIZJ
                    int r0 = r14.LIZLLL
                    if (r0 == 0) goto L5b
                    r10 = 1
                    if (r0 != r11) goto L5c
                L2b:
                    r12 = 16
                    r8 = r7
                    r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                    r1.l = r2
                    kotlin.jvm.functions.Function1<? super X.0Dl8, kotlin.Unit> r0 = r1.f7083m
                    if (r0 == 0) goto L3a
                    r0.invoke(r2)
                L3a:
                    java.util.Map<java.lang.String, com.bytedance.android.ec.core.monitor.param.ECParamTracker> r0 = com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter.LIZ
                    com.bytedance.android.shopping.buynow.starter.BuyNowStarterOpt r0 = r13.a
                    java.lang.String r0 = r0.LJIIJ()
                    X.0Cyv r3 = com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter.LIZJ(r0)
                    if (r3 == 0) goto L5a
                    com.bytedance.android.shopping.buynow.starter.BuyNowStarterOpt r0 = r13.a
                    com.bytedance.android.ec.model.order.IOrderSchema r0 = r0.c
                    java.lang.String r2 = com.bytedance.android.shopping.buynow.data.repo.BuyNowRepository.LIZ(r0)
                    kotlin.jvm.internal.ALambdaS838S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS838S0100000_7
                    r0 = 510(0x1fe, float:7.15E-43)
                    r1.<init>(r14, r0)
                    r3.LJ(r2, r1)
                L5a:
                    return
                L5b:
                    r10 = 0
                L5c:
                    r11 = 0
                    goto L2b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C350210DhQ.onNext(java.lang.Object):void");
            }
        });
    }

    public BuyNowStarterOpt(String sessionId, IOrderSchema orderSchema, C349650DgW c349650DgW, C349770Dgi c349770Dgi, String str) throws JSONException {
        BuyNowBizCode buyNowBizCode;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
        this.a = new C0DV5();
        this.b = sessionId;
        this.c = orderSchema;
        this.d = c349650DgW;
        this.e = c349770Dgi;
        this.f = str;
        C350170DhM c350170DhM = new C350170DhM(sessionId, new C363220E5t(ECSettingKeys.getBUYNOW_SUPPORT_LONG_LINK(), sessionId));
        this.g = c350170DhM;
        this.h = c350170DhM.LIZIZ;
        new C350060DhB(!orderSchema.LIZIZ(), 2).LIZ();
        C507801rd.LIZIZ(this.b, this);
        orderSchema.replaceOrAppendParam("use_new_self_event", String.valueOf(ECSettingKeys.getECOM_BUYNOW_SELF_EVENT_REFACTOR()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.k = C350190DhO.LIZ(sessionId, orderSchema.LIZIZ(), LJIIIZ(), orderSchema, null);
        if (BuyNowPerformanceOpt.LJIIIIZZ() && orderSchema.LIZIZ()) {
            C349570DgO c349570DgO = new C349570DgO();
            this.i = c349570DgO;
            c349570DgO.LIZ(orderSchema);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C350490Dhs c350490Dhs = C350500Dht.LIZJ;
        if (orderSchema.LIZIZ()) {
            buyNowBizCode = BuyNowBizCode.YATA_SKUBUY;
        } else if (LJIIIZ()) {
            buyNowBizCode = BuyNowBizCode.CONTINUE_PAY;
        } else {
            buyNowBizCode = BuyNowBizCode.BUY;
        }
        C350500Dht c350500DhtLIZIZ = c350490Dhs.LIZIZ(sessionId, buyNowBizCode.getValue(), orderSchema, c349650DgW);
        this.j = c350500DhtLIZIZ;
        C350460Dhp c350460Dhp = c350500DhtLIZIZ.LIZ;
        if (c350460Dhp != null) {
            c350460Dhp.LIZ(BuyNowFirstScreenNode.PARSE_SCHEMA_START, jCurrentTimeMillis);
        }
        C350460Dhp c350460Dhp2 = c350500DhtLIZIZ.LIZ;
        if (c350460Dhp2 != null) {
            c350460Dhp2.LIZ(BuyNowFirstScreenNode.PARSE_SCHEMA_END, jCurrentTimeMillis2);
        }
    }
}
