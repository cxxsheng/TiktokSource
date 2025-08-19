package com.bytedance.android.shopping.buynow.starter;

import X.C0DV5;
import X.C2347921Gol;
import X.C280700Asb;
import X.C337620D5h;
import X.C347310Dck;
import X.C347850Ddc;
import X.C349570DgO;
import X.C349730Dge;
import X.C349770Dgi;
import X.C350100DhF;
import X.C350120DhH;
import X.C350130DhI;
import X.C350200DhP;
import X.C350220DhR;
import X.C350250DhU;
import X.C350270DhW;
import X.C350280DhX;
import X.C350400Dhj;
import X.C350410Dhk;
import X.C350460Dhp;
import X.C350500Dht;
import X.C350530Dhw;
import X.C350560Dhz;
import X.C350670DiA;
import X.C350680DiB;
import X.C350700DiD;
import X.C352510Dl8;
import X.C352630DlK;
import X.C362870E4k;
import X.C363220E5t;
import X.C507801rd;
import X.InterfaceC335580Cyv;
import X.InterfaceC352450Dl2;
import X.InterfaceC362410E2q;
import Y.AFunctionS441S0100000_7;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.buynow.BuyNowBizCode;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyOrderExParams;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyParams;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyStyleParams;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.buynow.container.BuyNowHalfScreenDialogFragment;
import com.bytedance.android.shopping.buynow.data.remote.ContinuePayApi;
import com.bytedance.android.shopping.buynow.data.remote.LogPB;
import com.bytedance.android.shopping.buynow.data.repo.BuyNowRepository;
import com.bytedance.android.shopping.buynow.monitor.param.BuyNowFirstScreenNode;
import com.bytedance.android.shopping.buynow.slice.BuyNowTemplateMgr;
import com.bytedance.android.shopping.buynow.starter.BuyNowStarter;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.sku.common.utils.SkuBuyNowPanelHeightHelper;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class BuyNowStarter implements InterfaceC352450Dl2, InterfaceC362410E2q {
    public static final /* synthetic */ int v = 0;
    public final /* synthetic */ C0DV5 a;
    public final String b;
    public final Uri c;
    public final IChainMonitor d;
    public final UltimateBuyParams e;
    public final UltimateBuyStyleParams f;
    public final C349770Dgi g;
    public final String h;
    public final boolean i;
    public final C363220E5t j;
    public final C350500Dht k;
    public final C350220DhR l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, ? extends Object> f7081m;
    public C349570DgO n;
    public final Lazy o;
    public final SlcDisplayMetrics p;
    public C352510Dl8 q;
    public Function1<? super C352510Dl8, Unit> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Function0<Unit> f7082t;
    public WeakReference<Object> u;

    static {
        new C349730Dge();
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
        return this.s;
    }

    @Override // X.InterfaceC352450Dl2
    public final C352510Dl8 LJ() {
        return this.q;
    }

    @Override // X.InterfaceC352450Dl2
    public final Map<String, Object> LJI() {
        return this.f7081m;
    }

    @Override // X.InterfaceC352450Dl2
    public final C349570DgO LJIIIIZZ() {
        return this.n;
    }

    public final String LJIILLIIL() {
        return this.b;
    }

    @Override // X.InterfaceC352450Dl2
    public final IBuyNowQuery getOrderSchema() {
        return this.l;
    }

    @Override // X.InterfaceC352450Dl2
    public final C363220E5t getPageInfo() {
        return this.j;
    }

    @Override // X.InterfaceC352450Dl2
    public final String getSourceBtmToken() {
        return this.h;
    }

    public final UltimateBuyCacheQueryHelper LJIILIIL() {
        return (UltimateBuyCacheQueryHelper) this.o.getValue();
    }

    @Override // X.InterfaceC352450Dl2
    public final boolean LJIIIZ() {
        String host;
        Uri uri = this.c;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return Intrinsics.areEqual(host, "continue_pay");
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
        if (this.e != null && (disposable = LJIILIIL().LIZLLL) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC352450Dl2
    public final void LIZJ(Function1<? super C352510Dl8, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.r = callback;
    }

    @Override // X.InterfaceC352450Dl2
    public final void LJII(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f7082t = callback;
    }

    @Override // X.InterfaceC352450Dl2
    public final void LIZIZ(Object btmNode) {
        Intrinsics.checkNotNullParameter(btmNode, "btmNode");
        this.u = new WeakReference<>(btmNode);
    }

    public final void LJIJJ(C352510Dl8 c352510Dl8) {
        Function1<? super C352510Dl8, Unit> function1;
        this.q = c352510Dl8;
        if (c352510Dl8 != null && (function1 = this.r) != null) {
            function1.invoke(c352510Dl8);
        }
    }

    public static JSONObject LJIIJ(JSONObject jSONObject) {
        if (BuyNowPerformanceOpt.LJII()) {
            if (jSONObject != null) {
                jSONObject = C280700Asb.LIZ(jSONObject);
                if (jSONObject != null) {
                    jSONObject.remove("log_data");
                    jSONObject.remove("entrance_info");
                }
            } else {
                return null;
            }
        }
        return jSONObject;
    }

    public final void LJIJI(Context context) {
        Object obj;
        BuyNowBizCode buyNowBizCode;
        Map<String, String> map;
        String str;
        C350460Dhp c350460Dhp;
        IVideoFloatWindowAdapter liveWindowService;
        C350460Dhp c350460Dhp2;
        C350460Dhp c350460Dhp3;
        C350460Dhp c350460Dhp4;
        C350460Dhp c350460Dhp5;
        InterfaceC335580Cyv interfaceC335580CyvLIZJ;
        String queryParameter;
        JSONObject jSONObjectOrNull;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = BuyNowLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openDirectly, schema is ");
        sb.append(this.c);
        BuyNowLog.LIZLLL("BuyNowStarter", StringBuilderCache.release(sb));
        ECSdk eCSdk = ECSdk.INSTANCE;
        IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) eCSdk.getService(IShoppingPerfOptService.class);
        if (iShoppingPerfOptService != null) {
            iShoppingPerfOptService.requestBlockGc(context, 1000L);
        }
        EventActionImpl eventActionImpl = new EventActionImpl();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C350220DhR c350220DhR = this.l;
        if (c350220DhR != null && (map2 = c350220DhR.a) != null) {
            linkedHashMap.putAll(map2);
        }
        linkedHashMap.put("buynow_session_id", this.b);
        linkedHashMap.put("EVENT_PAGE_TECHNOLOGY", C347310Dck.LIZ(this.c));
        Uri uri = this.c;
        Float fValueOf = null;
        if (uri != null && (queryParameter = uri.getQueryParameter("eztf_sdk_extra")) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(queryParameter)) != null) {
            obj = jSONObjectOrNull.get("source_page");
        } else {
            obj = null;
        }
        linkedHashMap.put("eztf_source_page", obj);
        eventActionImpl.LIZJ("enter_buynow_page", linkedHashMap);
        if (this.e != null) {
            Map<String, ECParamTracker> map3 = ECParamTrackerCenter.LIZ;
            ECParamTrackerCenter.LIZLLL("UltimateBuy", this.b);
        } else {
            Map<String, ECParamTracker> map4 = ECParamTrackerCenter.LIZ;
            ECParamTrackerCenter.LIZLLL("BuyNow", this.b);
        }
        Uri uri2 = this.c;
        if (uri2 != null && (interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(this.b)) != null) {
            interfaceC335580CyvLIZJ.LIZ(uri2);
        }
        InterfaceC335580Cyv interfaceC335580CyvLIZJ2 = ECParamTrackerCenter.LIZJ(this.b);
        if (interfaceC335580CyvLIZJ2 != null) {
            interfaceC335580CyvLIZJ2.LJFF(new ALambdaS838S0100000_7(this, 509));
        }
        C350500Dht c350500Dht = this.k;
        if (c350500Dht != null && (c350460Dhp5 = c350500Dht.LIZ) != null) {
            MonitorScenes scene = MonitorScenes.EC_PERF_PAGE_START_BUY_NOW;
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (!c350460Dhp5.LJIIIIZZ) {
                c350460Dhp5.LJIIIIZZ = true;
            }
        }
        C350500Dht c350500Dht2 = this.k;
        if (c350500Dht2 != null && (c350460Dhp4 = c350500Dht2.LIZ) != null) {
            c350460Dhp4.LIZ(BuyNowFirstScreenNode.INITIAL, System.currentTimeMillis());
        }
        C350500Dht c350500Dht3 = this.k;
        if (c350500Dht3 != null && (c350460Dhp3 = c350500Dht3.LIZ) != null) {
            c350460Dhp3.LIZ(BuyNowFirstScreenNode.PRELOAD_TEMPLATE_START, System.currentTimeMillis());
        }
        C350500Dht c350500Dht4 = this.k;
        if (c350500Dht4 != null && (c350460Dhp2 = c350500Dht4.LIZ) != null) {
            c350460Dhp2.LIZ(BuyNowFirstScreenNode.PRELOAD_TEMPLATE_END, System.currentTimeMillis());
        }
        LJFF(context, true);
        if (this.e != null) {
            buyNowBizCode = BuyNowBizCode.YATA_SKUBUY;
        } else if (C350670DiA.LIZIZ(this.c)) {
            buyNowBizCode = BuyNowBizCode.CONTINUE_PAY;
        } else {
            buyNowBizCode = BuyNowBizCode.BUY;
        }
        BuyNowTemplateMgr.LIZ(context, buyNowBizCode, true);
        if (C350670DiA.LIZJ(this.l)) {
            C350680DiB.LIZ(context);
        }
        C350220DhR c350220DhR2 = this.l;
        BuyNowLog.LIZ("BuyNowStarter", "presentNativeBuyNow");
        IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloatInNextLifecycle();
        }
        C350500Dht c350500Dht5 = this.k;
        if (c350500Dht5 != null && (c350460Dhp = c350500Dht5.LIZ) != null) {
            c350460Dhp.LIZ(BuyNowFirstScreenNode.CONTAINER_INIT_START, System.currentTimeMillis());
        }
        UltimateBuyParams ultimateBuyParams = this.e;
        if (ultimateBuyParams != null) {
            C350530Dhw.LIZIZ(BuyNowHalfScreenDialogFragment.Companion, context, ultimateBuyParams, this.b, this.f, this.g, this.h, this.c, null, 0, 384);
            return;
        }
        if (C350670DiA.LIZJ(c350220DhR2)) {
            C350530Dhw c350530Dhw = BuyNowHalfScreenDialogFragment.Companion;
            String str2 = this.b;
            Uri uri3 = this.c;
            if (c350220DhR2 != null && (map = c350220DhR2.a) != null && (str = map.get("mask_alpha")) != null) {
                fValueOf = Float.valueOf(Float.parseFloat(str));
            }
            float fLJIILJJIL = LJIILJJIL(context, c350220DhR2);
            String str3 = this.h;
            c350530Dhw.getClass();
            C350530Dhw.LIZ(context, str2, uri3, fValueOf, null, fLJIILJJIL, str3);
            return;
        }
        C350560Dhz.LIZ(context, this.b, this.c, null, this.h);
    }

    @Override // X.InterfaceC352450Dl2
    public final void LIZ(Context context, C350250DhU nextData) {
        String str;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nextData, "nextData");
        if (this.e != null) {
            C350220DhR c350220DhR = this.l;
            if (c350220DhR != null && (map = c350220DhR.a) != null) {
                str = map.get("enter_from_live_saas");
            } else {
                str = null;
            }
            LJIILIIL().LIZIZ(Intrinsics.areEqual(String.valueOf(str), ProfileManager.VERSION), nextData, C350670DiA.LIZ(this.l), new ALambdaS891S0100000_7(this, 284));
        }
    }

    public final float LJIILJJIL(Context context, C350220DhR c350220DhR) {
        String str;
        float fLJIIL;
        Map<String, String> map;
        String str2;
        Map<String, String> map2;
        String str3 = null;
        if (C350670DiA.LIZIZ(this.c)) {
            if (c350220DhR != null && (map2 = c350220DhR.a) != null) {
                str2 = map2.get("height");
            } else {
                str2 = null;
            }
            if (str2 instanceof String) {
                str3 = str2;
            }
            fLJIIL = ((C337620D5h.LJIIL(470.0f, str3) * context.getResources().getDisplayMetrics().density) / C350200DhP.LIZ(context).LIZ) * 100;
        } else {
            if (c350220DhR != null && (map = c350220DhR.a) != null) {
                str = map.get("height_percent");
            } else {
                str = null;
            }
            if (str instanceof String) {
                str3 = str;
            }
            fLJIIL = C337620D5h.LJIIL(73.0f, str3);
        }
        return fLJIIL / 100.0f;
    }

    public final String LJIIL(Context context, String str) throws JSONException {
        Integer intOrNull;
        Object objCreateFailure;
        Integer intOrNull2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("user_id", ECUserService.INSTANCE.getCurrentUserId());
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        jSONObject.put("device_id", eCAppInfoService.getServerDeviceId());
        jSONObject.put(Constants.APP_ID, eCAppInfoService.getAppId());
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, eCAppInfoService.getAppVersionName());
        String appVersion = eCAppInfoService.getAppVersion();
        Integer numValueOf = null;
        if (appVersion != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(appVersion);
        } else {
            intOrNull = null;
        }
        jSONObject.put("version_code", intOrNull);
        jSONObject.put("os", "android");
        jSONObject.put("page_type", "yata_android");
        jSONObject.put("hide_pwd_confirm", C337620D5h.LJIIJJI(C362870E4k.LIZ(context, "HIDE_NO_PWD_CONFIRM"), false));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("bottom_offset", 0);
        jSONObject2.put("system_navigation_bar_height", Float.valueOf(SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(ScreenUtils.getNavigationBarBackgroundHeight(context)), this.p)));
        jSONObject2.put("iesec_buy_now_opt_footer_margin", ECSettingKeys.getIESEC_BUY_NOW_OPT_FOOTER_MARGIN());
        try {
            objCreateFailure = Integer.valueOf(StatusBarUtils.getStatusBarHeight(context));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.buy.sta17.buy6", "geexi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1872isFailureimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 0;
        }
        jSONObject2.put("status_bar_height", Float.valueOf(SlcDimensExtensionsKt.slcPxToDpFloat((Number) objCreateFailure, this.p)));
        jSONObject2.put("bottom_bar_height", 0);
        jSONObject.put("client_params", jSONObject2);
        if (str != null) {
            jSONObject.put("entrance_info", str);
        }
        jSONObject.put("buynow_session_id", this.b);
        ECAppInfoService eCAppInfoService2 = ECAppInfoService.INSTANCE;
        jSONObject.put("is_accessible", C352630DlK.LIZIZ(eCAppInfoService2.getApplicationContext()));
        jSONObject.put("systemFontScale", eCAppInfoService2.getCurrentFontScale());
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("page_type", "YATA_Android");
        String appVersion2 = eCAppInfoService2.getAppVersion();
        if (appVersion2 != null) {
            intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(appVersion2);
        } else {
            intOrNull2 = null;
        }
        jSONObject3.put("version_code", intOrNull2);
        jSONObject3.put(Constants.APP_ID, eCAppInfoService2.getAppId());
        jSONObject3.put("yata_version", "1.21.0");
        jSONObject3.put("slice_version", "2.24");
        jSONObject.put("client_version", jSONObject3);
        if (this.e != null) {
            UltimateBuyStyleParams ultimateBuyStyleParams = this.f;
            if (ultimateBuyStyleParams != null) {
                numValueOf = Integer.valueOf(ultimateBuyStyleParams.getHeightPercent());
            }
            jSONObject.put("height_percent", numValueOf);
            jSONObject.put("sub_height_percent", SkuBuyNowPanelHeightHelper.LIZIZ().getSubHeightPercent());
        } else {
            jSONObject.put("height_percent", Float.valueOf(LJIILJJIL(context, this.l)));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // X.InterfaceC352450Dl2
    public final void LJFF(Context context, final boolean z) throws JSONException {
        String str;
        String str2;
        Map<String, String> map;
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str3;
        C350460Dhp c350460Dhp;
        C350460Dhp c350460Dhp2;
        C350460Dhp c350460Dhp3;
        Map<String, String> map2;
        C350460Dhp c350460Dhp4;
        Map<String, String> map3;
        C350460Dhp c350460Dhp5;
        String str4;
        String str5;
        Map<String, String> map4;
        C350460Dhp c350460Dhp6;
        C350460Dhp c350460Dhp7;
        C350460Dhp c350460Dhp8;
        Map<String, String> map5;
        C350460Dhp c350460Dhp9;
        Map<String, String> map6;
        C350460Dhp c350460Dhp10;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.e != null) {
            LJIJ(context, z, false);
            return;
        }
        if (C350670DiA.LIZIZ(this.c)) {
            Lazy lazy = BuyNowLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadContinuePayRenderData ");
            sb.append(z);
            BuyNowLog.LIZ("BuyNowStarter", StringBuilderCache.release(sb));
            C350500Dht c350500Dht = this.k;
            if (c350500Dht != null && (c350460Dhp10 = c350500Dht.LIZ) != null) {
                c350460Dhp10.LIZ(BuyNowFirstScreenNode.REQUEST_START, System.currentTimeMillis());
            }
            C350220DhR c350220DhR = this.l;
            if (c350220DhR != null && (map6 = c350220DhR.a) != null) {
                str4 = map6.get("enter_from_live_saas");
            } else {
                str4 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(String.valueOf(str4), ProfileManager.VERSION);
            C350500Dht c350500Dht2 = this.k;
            if (c350500Dht2 != null && (c350460Dhp9 = c350500Dht2.LIZ) != null) {
                c350460Dhp9.LIZ(BuyNowFirstScreenNode.QUERY_PARAM_START, System.currentTimeMillis());
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("biometric_params", ProfileManager.VERSION);
            TTCJPayUtils.Companion companion = TTCJPayUtils.Companion;
            jSONObject2.put("is_jailbreak", companion.getInstance().getJailBreak());
            jSONObject2.put("cj_sdk", companion.getInstance().getSDKVersion());
            jSONObject2.put("bio_type", companion.getInstance().getBioType());
            jSONObject2.put("installed_union_pay_app", C347850Ddc.LJ());
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("buy_now_page_type", "continuePay");
            C350220DhR c350220DhR2 = this.l;
            if (c350220DhR2 != null && (map5 = c350220DhR2.a) != null) {
                str5 = map5.get("eztf_sdk_extra");
            } else {
                str5 = null;
            }
            pairArr[1] = TuplesKt.to("eztf_source_page", C337620D5h.LJIIIZ(str5));
            jSONObject2.put("finance_risk", C347850Ddc.LIZIZ(MapsKt__MapsKt.mapOf(pairArr)));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            C350220DhR c350220DhR3 = this.l;
            if (c350220DhR3 != null) {
                map4 = c350220DhR3.a;
            } else {
                map4 = null;
            }
            C350270DhW c350270DhW = new C350270DhW(C337620D5h.LJIJJ(LJIIJJI(map4, false, false)), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, null, null, null, LJIIL(context, null));
            int iLIZ = C2347921Gol.LIZ();
            int iLIZIZ = C2347921Gol.LIZIZ(zAreEqual);
            C350500Dht c350500Dht3 = this.k;
            if (c350500Dht3 != null && (c350460Dhp8 = c350500Dht3.LIZ) != null) {
                c350460Dhp8.LIZ(BuyNowFirstScreenNode.QUERY_PARAM_END, System.currentTimeMillis());
            }
            C350500Dht c350500Dht4 = this.k;
            if (c350500Dht4 != null && (c350460Dhp7 = c350500Dht4.LIZ) != null) {
                c350460Dhp7.LIZ(BuyNowFirstScreenNode.FETCH_START, System.currentTimeMillis());
            }
            C350500Dht c350500Dht5 = this.k;
            if (c350500Dht5 != null && (c350460Dhp6 = c350500Dht5.LIZ) != null) {
                c350460Dhp6.LIZ(BuyNowFirstScreenNode.NATIVE_NET_START, System.currentTimeMillis());
            }
            ContinuePayApi.LIZ.getClass();
            C350700DiD.LIZIZ.getContinuePayQuery(c350270DhW, iLIZ, iLIZIZ).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SsResponse<String>>() { // from class: X.0Dhc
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
                    BuyNowStarter buyNowStarter = this.a;
                    buyNowStarter.LJIJJ(new C352510Dl8(buyNowStarter.LJIILLIIL(), null, new C350410Dhk(null, null, null), z, e, C0HNX.LIZ(e), 0, false, false, 384));
                }

                @Override // io.reactivex.Observer
                public final void onNext(SsResponse<String> ssResponse) throws JSONException {
                    C350460Dhp c350460Dhp11;
                    C350460Dhp c350460Dhp12;
                    C350460Dhp c350460Dhp13;
                    C350460Dhp c350460Dhp14;
                    Map<String, Long> serverTiming;
                    C350460Dhp c350460Dhp15;
                    C350460Dhp c350460Dhp16;
                    C350460Dhp c350460Dhp17;
                    C350460Dhp c350460Dhp18;
                    SsResponse<String> retrofitResponse = ssResponse;
                    Intrinsics.checkNotNullParameter(retrofitResponse, "retrofitResponse");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C350500Dht c350500Dht6 = this.a.k;
                    if (c350500Dht6 != null && (c350460Dhp18 = c350500Dht6.LIZ) != null) {
                        c350460Dhp18.LIZ(BuyNowFirstScreenNode.NATIVE_NET_END, jCurrentTimeMillis);
                    }
                    C350500Dht c350500Dht7 = this.a.k;
                    if (c350500Dht7 != null && (c350460Dhp17 = c350500Dht7.LIZ) != null) {
                        c350460Dhp17.LIZ(BuyNowFirstScreenNode.PARSE_RESPONSE_START, System.currentTimeMillis());
                    }
                    C350410Dhk c350410Dhk = (C350410Dhk) GsonProtectorUtils.fromJson(GsonUtil.LIZ(), retrofitResponse.body(), C350410Dhk.class);
                    C350500Dht c350500Dht8 = this.a.k;
                    if (c350500Dht8 != null && (c350460Dhp16 = c350500Dht8.LIZ) != null) {
                        c350460Dhp16.LIZ(BuyNowFirstScreenNode.PARSE_RESPONSE_END, System.currentTimeMillis());
                    }
                    LogPB logPBLIZJ = c350410Dhk.LIZJ();
                    if (logPBLIZJ != null && (serverTiming = logPBLIZJ.getServerTiming()) != null) {
                        BuyNowStarter buyNowStarter = this.a;
                        for (Map.Entry<String, Long> entry : serverTiming.entrySet()) {
                            C350500Dht c350500Dht9 = buyNowStarter.k;
                            if (c350500Dht9 != null && (c350460Dhp15 = c350500Dht9.LIZ) != null) {
                                String node = entry.getKey();
                                long jLJII = C337620D5h.LJII(entry.getValue());
                                Intrinsics.checkNotNullParameter(node, "node");
                                c350460Dhp15.LIZJ(jLJII, node);
                            }
                        }
                    }
                    if (c350410Dhk.isSuccess()) {
                        C350340Dhd.LIZ(jCurrentTimeMillis, retrofitResponse, "/order/yata/getPayMethod");
                    }
                    String strLIZ = C357760Dtb.LIZ(retrofitResponse);
                    C350500Dht c350500Dht10 = this.a.k;
                    if (c350500Dht10 != null && (c350460Dhp14 = c350500Dht10.LIZ) != null) {
                        c350460Dhp14.LIZ(BuyNowFirstScreenNode.REQUEST_END, System.currentTimeMillis());
                    }
                    C350500Dht c350500Dht11 = this.a.k;
                    if (c350500Dht11 != null && (c350460Dhp13 = c350500Dht11.LIZ) != null) {
                        c350460Dhp13.LIZ(BuyNowFirstScreenNode.RENDER_START, System.currentTimeMillis());
                    }
                    C350500Dht c350500Dht12 = this.a.k;
                    if (c350500Dht12 != null && (c350460Dhp12 = c350500Dht12.LIZ) != null) {
                        c350460Dhp12.LIZ(BuyNowFirstScreenNode.STANDARD_RENDER_START, System.currentTimeMillis());
                    }
                    BuyNowStarter buyNowStarter2 = this.a;
                    buyNowStarter2.LJIJJ(new C352510Dl8(buyNowStarter2.LJIILLIIL(), strLIZ, c350410Dhk, z, null, null, retrofitResponse.body().length(), false, false, 400));
                    C350500Dht c350500Dht13 = this.a.k;
                    if (c350500Dht13 != null && (c350460Dhp11 = c350500Dht13.LIZ) != null) {
                        c350460Dhp11.LIZ(BuyNowFirstScreenNode.FETCH_END, System.currentTimeMillis());
                    }
                }
            });
            return;
        }
        C350500Dht c350500Dht6 = this.k;
        if (c350500Dht6 != null && (c350460Dhp5 = c350500Dht6.LIZ) != null) {
            c350460Dhp5.LIZ(BuyNowFirstScreenNode.REQUEST_START, System.currentTimeMillis());
        }
        C350220DhR c350220DhR4 = this.l;
        if (c350220DhR4 != null && (map3 = c350220DhR4.a) != null) {
            str = map3.get("enter_from_live_saas");
        } else {
            str = null;
        }
        boolean zAreEqual2 = Intrinsics.areEqual(String.valueOf(str), ProfileManager.VERSION);
        C350500Dht c350500Dht7 = this.k;
        if (c350500Dht7 != null && (c350460Dhp4 = c350500Dht7.LIZ) != null) {
            c350460Dhp4.LIZ(BuyNowFirstScreenNode.QUERY_PARAM_START, System.currentTimeMillis());
        }
        C350220DhR c350220DhR5 = this.l;
        if (c350220DhR5 != null) {
            str2 = c350220DhR5.c;
        } else {
            str2 = null;
        }
        String strLJIIL = LJIIL(context, str2);
        C350220DhR c350220DhR6 = this.l;
        if (c350220DhR6 != null) {
            map = c350220DhR6.a;
        } else {
            map = null;
        }
        String strLJIJJ = C337620D5h.LJIJJ(LJIIJJI(map, true, false));
        C350220DhR c350220DhR7 = this.l;
        if (c350220DhR7 != null) {
            jSONObject = c350220DhR7.b;
        } else {
            jSONObject = null;
        }
        JSONObject jSONObjectLJIIJ = LJIIJ(jSONObject);
        if (jSONObjectLJIIJ != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIJ);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("biometric_params", ProfileManager.VERSION);
        TTCJPayUtils.Companion companion2 = TTCJPayUtils.Companion;
        jSONObject3.put("is_jailbreak", companion2.getInstance().getJailBreak());
        jSONObject3.put("cj_sdk", companion2.getInstance().getSDKVersion());
        jSONObject3.put("bio_type", companion2.getInstance().getBioType());
        jSONObject3.put("installed_union_pay_app", C347850Ddc.LJ());
        Pair[] pairArr2 = new Pair[2];
        pairArr2[0] = TuplesKt.to("buy_now_page_type", "buyNow");
        C350220DhR c350220DhR8 = this.l;
        if (c350220DhR8 != null && (map2 = c350220DhR8.a) != null) {
            str3 = map2.get("eztf_sdk_extra");
        } else {
            str3 = null;
        }
        pairArr2[1] = TuplesKt.to("eztf_source_page", C337620D5h.LJIIIZ(str3));
        jSONObject3.put("finance_risk", C347850Ddc.LIZIZ(MapsKt__MapsKt.mapOf(pairArr2)));
        C350130DhI c350130DhI = new C350130DhI(new C350100DhF(strLJIIL, strLJIJJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)), "1.21.0", this.j.LIZ());
        int iLIZ2 = C2347921Gol.LIZ();
        int iLIZIZ2 = C2347921Gol.LIZIZ(zAreEqual2);
        int iLIZ3 = C350670DiA.LIZ(this.l);
        C350500Dht c350500Dht8 = this.k;
        if (c350500Dht8 != null && (c350460Dhp3 = c350500Dht8.LIZ) != null) {
            c350460Dhp3.LIZ(BuyNowFirstScreenNode.QUERY_PARAM_END, System.currentTimeMillis());
        }
        C350500Dht c350500Dht9 = this.k;
        if (c350500Dht9 != null && (c350460Dhp2 = c350500Dht9.LIZ) != null) {
            c350460Dhp2.LIZ(BuyNowFirstScreenNode.FETCH_START, System.currentTimeMillis());
        }
        C350500Dht c350500Dht10 = this.k;
        if (c350500Dht10 != null && (c350460Dhp = c350500Dht10.LIZ) != null) {
            c350460Dhp.LIZ(BuyNowFirstScreenNode.NATIVE_NET_START, System.currentTimeMillis());
        }
        BuyNowRepository.LIZJ(c350130DhI, iLIZ2, iLIZIZ2, Integer.valueOf(iLIZ3)).subscribeOn(Schedulers.newThread()).map(new AFunctionS441S0100000_7((Function1) new ALambdaS891S0100000_7(this, 282), 14)).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SsResponse<String>>() { // from class: X.0Dhb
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
                BuyNowStarter buyNowStarter = this.a;
                buyNowStarter.LJIJJ(new C352510Dl8(buyNowStarter.LJIILLIIL(), null, new C350410Dhk(null, null, null), z, e, C0HNX.LIZ(e), 0, false, false, 384));
            }

            @Override // io.reactivex.Observer
            public final void onNext(SsResponse<String> ssResponse) throws JSONException {
                C350460Dhp c350460Dhp11;
                C350460Dhp c350460Dhp12;
                C350460Dhp c350460Dhp13;
                C350460Dhp c350460Dhp14;
                Map<String, Long> serverTiming;
                C350460Dhp c350460Dhp15;
                C350460Dhp c350460Dhp16;
                C350460Dhp c350460Dhp17;
                C350460Dhp c350460Dhp18;
                SsResponse<String> retrofitResponse = ssResponse;
                Intrinsics.checkNotNullParameter(retrofitResponse, "retrofitResponse");
                long jCurrentTimeMillis = System.currentTimeMillis();
                C350500Dht c350500Dht11 = this.a.k;
                if (c350500Dht11 != null && (c350460Dhp18 = c350500Dht11.LIZ) != null) {
                    c350460Dhp18.LIZ(BuyNowFirstScreenNode.NATIVE_NET_END, jCurrentTimeMillis);
                }
                C350500Dht c350500Dht12 = this.a.k;
                if (c350500Dht12 != null && (c350460Dhp17 = c350500Dht12.LIZ) != null) {
                    c350460Dhp17.LIZ(BuyNowFirstScreenNode.PARSE_RESPONSE_START, System.currentTimeMillis());
                }
                C350410Dhk c350410Dhk = (C350410Dhk) GsonProtectorUtils.fromJson(GsonUtil.LIZ(), retrofitResponse.body(), C350410Dhk.class);
                C350500Dht c350500Dht13 = this.a.k;
                if (c350500Dht13 != null && (c350460Dhp16 = c350500Dht13.LIZ) != null) {
                    c350460Dhp16.LIZ(BuyNowFirstScreenNode.PARSE_RESPONSE_END, System.currentTimeMillis());
                }
                LogPB logPBLIZJ = c350410Dhk.LIZJ();
                if (logPBLIZJ != null && (serverTiming = logPBLIZJ.getServerTiming()) != null) {
                    BuyNowStarter buyNowStarter = this.a;
                    for (Map.Entry<String, Long> entry : serverTiming.entrySet()) {
                        C350500Dht c350500Dht14 = buyNowStarter.k;
                        if (c350500Dht14 != null && (c350460Dhp15 = c350500Dht14.LIZ) != null) {
                            String node = entry.getKey();
                            long jLJII = C337620D5h.LJII(entry.getValue());
                            Intrinsics.checkNotNullParameter(node, "node");
                            c350460Dhp15.LIZJ(jLJII, node);
                        }
                    }
                }
                if (c350410Dhk.isSuccess()) {
                    C350340Dhd.LIZ(jCurrentTimeMillis, retrofitResponse, "/order/yata/confirmOrderRender");
                }
                String strLIZ = C357760Dtb.LIZ(retrofitResponse);
                C350500Dht c350500Dht15 = this.a.k;
                if (c350500Dht15 != null && (c350460Dhp14 = c350500Dht15.LIZ) != null) {
                    c350460Dhp14.LIZ(BuyNowFirstScreenNode.REQUEST_END, System.currentTimeMillis());
                }
                C350500Dht c350500Dht16 = this.a.k;
                if (c350500Dht16 != null && (c350460Dhp13 = c350500Dht16.LIZ) != null) {
                    c350460Dhp13.LIZ(BuyNowFirstScreenNode.RENDER_START, System.currentTimeMillis());
                }
                C350500Dht c350500Dht17 = this.a.k;
                if (c350500Dht17 != null && (c350460Dhp12 = c350500Dht17.LIZ) != null) {
                    c350460Dhp12.LIZ(BuyNowFirstScreenNode.STANDARD_RENDER_START, System.currentTimeMillis());
                }
                BuyNowStarter buyNowStarter2 = this.a;
                buyNowStarter2.LJIJJ(new C352510Dl8(buyNowStarter2.LJIILLIIL(), strLIZ, c350410Dhk, z, null, null, retrofitResponse.body().length(), false, false, 400));
                C350500Dht c350500Dht18 = this.a.k;
                if (c350500Dht18 != null && (c350460Dhp11 = c350500Dht18.LIZ) != null) {
                    c350460Dhp11.LIZ(BuyNowFirstScreenNode.FETCH_END, System.currentTimeMillis());
                }
                Map<String, ECParamTracker> map7 = ECParamTrackerCenter.LIZ;
                InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(this.a.LJIILLIIL());
                if (interfaceC335580CyvLIZJ != null) {
                    interfaceC335580CyvLIZJ.LJ("/order/yata/confirmOrderRender", new ALambdaS105S1000000_7(strLIZ, 61));
                }
            }
        });
    }

    public final Map<String, String> LJIIJJI(Map<String, String> map, boolean z, boolean z2) {
        Map<String, String> linkedHashMap;
        IAddressService iAddressService;
        Object obj;
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (BuyNowPerformanceOpt.LJII()) {
            if (map != null && (map = MapsKt__MapsKt.toMutableMap(map)) != null) {
                map.remove("mega_object");
                map.remove("buynow_time");
                map.remove("log_data");
                map.remove("entrance_info");
            } else {
                map = null;
            }
        }
        if (!TypeIntrinsics.isMutableMap(map) || (linkedHashMap = map) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (!Intrinsics.areEqual(linkedHashMap, map) && map != null) {
            linkedHashMap.putAll(map);
        }
        if (z2) {
            linkedHashMap.put("sku_unique_id", this.b);
        }
        if (z && (iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class)) != null) {
            WeakReference<Object> weakReference = this.u;
            if (weakReference != null) {
                obj = weakReference.get();
            } else {
                obj = null;
            }
            AddressResult address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, obj, "a1.b7411.c0.d0", 0, 4, null);
            if (address$default != null && (jSONObject = address$default.toJSONObject(true, null, null)) != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null) {
                linkedHashMap.put("ec_address_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
        return linkedHashMap;
    }

    public final Pair<C350120DhH, Map<String, String>> LJIIZILJ(Context context, String str, boolean z) throws JSONException {
        Map<String, String> map;
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str2;
        Integer numValueOf;
        Integer ultimateBuyVersion;
        Map<String, String> map2;
        C350220DhR c350220DhR = this.l;
        Integer numValueOf2 = null;
        if (c350220DhR != null) {
            map = c350220DhR.a;
        } else {
            map = null;
        }
        Map<String, String> mapLJIIJJI = LJIIJJI(map, true, true);
        if (z) {
            mapLJIIJJI.put("has_used_client_cache", "true");
        }
        String strLJIIL = LJIIL(context, str);
        String strLJIJJ = C337620D5h.LJIJJ(mapLJIIJJI);
        C350220DhR c350220DhR2 = this.l;
        if (c350220DhR2 != null) {
            jSONObject = c350220DhR2.b;
        } else {
            jSONObject = null;
        }
        JSONObject jSONObjectLJIIJ = LJIIJ(jSONObject);
        if (jSONObjectLJIIJ != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIJ);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("biometric_params", ProfileManager.VERSION);
        TTCJPayUtils.Companion companion = TTCJPayUtils.Companion;
        jSONObject2.put("is_jailbreak", companion.getInstance().getJailBreak());
        jSONObject2.put("cj_sdk", companion.getInstance().getSDKVersion());
        jSONObject2.put("bio_type", companion.getInstance().getBioType());
        jSONObject2.put("installed_union_pay_app", C347850Ddc.LJ());
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("buy_now_page_type", "ultimateBuyNow");
        C350220DhR c350220DhR3 = this.l;
        if (c350220DhR3 != null && (map2 = c350220DhR3.a) != null) {
            str2 = map2.get("eztf_sdk_extra");
        } else {
            str2 = null;
        }
        pairArr[1] = TuplesKt.to("eztf_source_page", C337620D5h.LJIIIZ(str2));
        jSONObject2.put("finance_risk", C347850Ddc.LIZIZ(MapsKt__MapsKt.mapOf(pairArr)));
        C350100DhF c350100DhF = new C350100DhF(strLJIIL, strLJIJJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        UltimateBuyParams ultimateBuyParams = this.e;
        if (ultimateBuyParams != null) {
            numValueOf = Integer.valueOf(ultimateBuyParams.getUltimateBuyType());
        } else {
            numValueOf = null;
        }
        UltimateBuyParams ultimateBuyParams2 = this.e;
        if (ultimateBuyParams2 != null) {
            ultimateBuyVersion = ultimateBuyParams2.getUltimateBuyVersion();
        } else {
            ultimateBuyVersion = null;
        }
        UltimateBuyParams ultimateBuyParams3 = this.e;
        if (ultimateBuyParams3 != null) {
            numValueOf2 = Integer.valueOf(ultimateBuyParams3.isSingleSku());
        }
        return TuplesKt.to(new C350120DhH(c350100DhF, null, null, numValueOf, ultimateBuyVersion, numValueOf2, "1.21.0", this.j.LIZ()), mapLJIIJJI);
    }

    public final Pair<C350120DhH, Map<String, String>> LJIILL(Context context, String str, boolean z) throws JSONException {
        Object obj;
        Map map;
        Object obj2;
        Map<String, String> map2;
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String cjInfo;
        Map<String, Object> skuExParams;
        Map<String, Object> linkedHashMap;
        Integer numValueOf;
        Object obj3;
        JSONObject jSONObject2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        UltimateBuyOrderExParams orderExParams;
        Object obj4;
        Object obj5;
        Map map3;
        Map map4;
        Map<String, Object> skuExParams2;
        Map map5;
        Map<String, Object> skuExParams3;
        UltimateBuyParams ultimateBuyParams = this.e;
        Integer numValueOf2 = null;
        if (ultimateBuyParams != null && (skuExParams3 = ultimateBuyParams.getSkuExParams()) != null) {
            obj = skuExParams3.get("sku_schema_param");
        } else {
            obj = null;
        }
        if (TypeIntrinsics.isMutableMap(obj)) {
            map = (Map) obj;
        } else {
            map = null;
        }
        String strLJIIL = LJIIL(context, str);
        if (map != null) {
            obj2 = map.get("order_params");
        } else {
            obj2 = null;
        }
        if (TypeIntrinsics.isMutableMap(obj2) && (map5 = (Map) obj2) != null) {
            map5.put("extra_info", strLJIIL);
            strLJIIL = null;
        }
        if (z) {
            UltimateBuyParams ultimateBuyParams2 = this.e;
            if (ultimateBuyParams2 != null && (skuExParams2 = ultimateBuyParams2.getSkuExParams()) != null) {
                obj4 = skuExParams2.get("sku_schema_param");
            } else {
                obj4 = null;
            }
            if (TypeIntrinsics.isMutableMap(obj4) && (map4 = (Map) obj4) != null) {
                obj5 = map4.get("client_params");
            } else {
                obj5 = null;
            }
            if (TypeIntrinsics.isMutableMap(obj5) && (map3 = (Map) obj5) != null) {
                map3.put("has_used_client_cache", Boolean.TRUE);
            }
        }
        C350220DhR c350220DhR = this.l;
        if (c350220DhR != null) {
            map2 = c350220DhR.a;
        } else {
            map2 = null;
        }
        Map<String, String> mapLJIIJJI = LJIIJJI(map2, true, false);
        String strLJIJJ = C337620D5h.LJIJJ(mapLJIIJJI);
        C350220DhR c350220DhR2 = this.l;
        if (c350220DhR2 != null) {
            jSONObject = c350220DhR2.b;
        } else {
            jSONObject = null;
        }
        JSONObject jSONObjectLJIIJ = LJIIJ(jSONObject);
        if (jSONObjectLJIIJ != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIJ);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        UltimateBuyParams ultimateBuyParams3 = this.e;
        if (ultimateBuyParams3 != null && (orderExParams = ultimateBuyParams3.getOrderExParams()) != null) {
            cjInfo = orderExParams.getCjInfo();
        } else {
            cjInfo = null;
        }
        C350100DhF c350100DhF = new C350100DhF(strLJIIL, strLJIJJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, cjInfo);
        UltimateBuyParams ultimateBuyParams4 = this.e;
        if (ultimateBuyParams4 != null) {
            skuExParams = ultimateBuyParams4.getSkuExParams();
        } else {
            skuExParams = null;
        }
        if (!TypeIntrinsics.isMutableMap(skuExParams) || (linkedHashMap = skuExParams) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (!Intrinsics.areEqual(linkedHashMap, skuExParams) && skuExParams != null) {
            linkedHashMap.putAll(skuExParams);
        }
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        if (iAddressService != null) {
            WeakReference<Object> weakReference = this.u;
            if (weakReference != null) {
                obj3 = weakReference.get();
            } else {
                obj3 = null;
            }
            AddressResult address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, obj3, "a1.b7411.c0.d0", 0, 4, null);
            if (address$default != null && (jSONObject2 = address$default.toJSONObject(true, null, null)) != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) != null) {
                linkedHashMap.put("address_detail", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            }
        }
        linkedHashMap.put("sku_unique_id", this.b);
        UltimateBuyParams ultimateBuyParams5 = this.e;
        if (ultimateBuyParams5 != null) {
            numValueOf = Integer.valueOf(ultimateBuyParams5.getUltimateBuyType());
        } else {
            numValueOf = null;
        }
        UltimateBuyParams ultimateBuyParams6 = this.e;
        if (ultimateBuyParams6 != null) {
            numValueOf2 = Integer.valueOf(ultimateBuyParams6.isSingleSku());
        }
        return TuplesKt.to(new C350120DhH(c350100DhF, linkedHashMap, null, numValueOf, 0, numValueOf2, "1.21.0", this.j.LIZ()), mapLJIIJJI);
    }

    public final C350120DhH LJIJ(Context context, final boolean z, final boolean z2) {
        String str;
        final C350400Dhj c350400Dhj;
        String str2;
        Pair<C350120DhH, Map<String, String>> pairLJIIZILJ;
        Integer intOrNull;
        String queryParam;
        C350460Dhp c350460Dhp;
        C350460Dhp c350460Dhp2;
        C350460Dhp c350460Dhp3;
        String str3;
        String str4;
        Pair<C350120DhH, Map<String, String>> pairLJIIZILJ2;
        String str5;
        C350460Dhp c350460Dhp4;
        Map<String, String> map;
        C350460Dhp c350460Dhp5;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = BuyNowLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFirstRequest:");
        sb.append(z);
        sb.append(", forDiff: ");
        sb.append(this.i);
        sb.append(", forPrefetch: ");
        sb.append(z2);
        BuyNowLog.LIZLLL("BuyNowStarter", StringBuilderCache.release(sb));
        C350500Dht c350500Dht = this.k;
        if (c350500Dht != null && (c350460Dhp5 = c350500Dht.LIZ) != null) {
            c350460Dhp5.LIZ(BuyNowFirstScreenNode.REQUEST_START, System.currentTimeMillis());
        }
        C350220DhR c350220DhR = this.l;
        if (c350220DhR != null && (map = c350220DhR.a) != null) {
            str = map.get("enter_from_live_saas");
        } else {
            str = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(String.valueOf(str), ProfileManager.VERSION);
        C350500Dht c350500Dht2 = this.k;
        if (c350500Dht2 != null && (c350460Dhp4 = c350500Dht2.LIZ) != null) {
            c350460Dhp4.LIZ(BuyNowFirstScreenNode.QUERY_PARAM_START, System.currentTimeMillis());
        }
        boolean z3 = false;
        if (this.i) {
            if (this.c == null) {
                C350220DhR c350220DhR2 = this.l;
                if (c350220DhR2 != null) {
                    str5 = c350220DhR2.c;
                } else {
                    str5 = null;
                }
                pairLJIIZILJ2 = LJIILL(context, str5, false);
            } else {
                C350220DhR c350220DhR3 = this.l;
                if (c350220DhR3 != null) {
                    str4 = c350220DhR3.c;
                } else {
                    str4 = null;
                }
                pairLJIIZILJ2 = LJIIZILJ(context, str4, false);
            }
            BuyNowLog.LIZ("BuyNowStarter", "forDiff so return");
            C507801rd.LIZJ(this.b);
            return pairLJIIZILJ2.getFirst();
        }
        int iLIZ = C2347921Gol.LIZ();
        int iLIZIZ = C2347921Gol.LIZIZ(zAreEqual);
        C350220DhR c350220DhR4 = this.l;
        if (c350220DhR4 != null) {
            c350400Dhj = c350220DhR4.d;
        } else {
            c350400Dhj = null;
        }
        if (!z2 && z) {
            try {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BuyNowPrefetcher");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("queryBuyNow cache key ");
                sb2.append(c350400Dhj);
                eCLoggerTag.d(StringBuilderCache.release(sb2));
                Map<String, UltimateBuyCacheQueryHelper> map2 = UltimateBuyCacheHelper.LIZIZ;
                C350280DhX c350280DhXLIZJ = UltimateBuyCacheHelper.LIZJ(c350400Dhj);
                if (c350280DhXLIZJ != null) {
                    z3 = true;
                    this.s = true;
                    Function0<Unit> function0 = this.f7082t;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    LJIJJ(new C352510Dl8(this.b, c350280DhXLIZJ.LIZIZ, c350280DhXLIZJ.LIZ, true, null, null, c350280DhXLIZJ.LIZLLL, true, c350280DhXLIZJ.LJ, 16));
                    LJIILIIL().LJ = this.q;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("hitCache = ");
                sb3.append(z3);
                BuyNowLog.LIZLLL("BuyNowPrefetcher", StringBuilderCache.release(sb3));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.sta17.buy6", "loulbuyrend", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        if (this.c == null) {
            C350220DhR c350220DhR5 = this.l;
            if (c350220DhR5 != null) {
                str3 = c350220DhR5.c;
            } else {
                str3 = null;
            }
            pairLJIIZILJ = LJIILL(context, str3, z3);
        } else {
            C350220DhR c350220DhR6 = this.l;
            if (c350220DhR6 != null) {
                str2 = c350220DhR6.c;
            } else {
                str2 = null;
            }
            pairLJIIZILJ = LJIIZILJ(context, str2, z3);
        }
        C350120DhH first = pairLJIIZILJ.getFirst();
        UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelperLJIILIIL = LJIILIIL();
        ultimateBuyCacheQueryHelperLJIILIIL.getClass();
        ultimateBuyCacheQueryHelperLJIILIIL.LIZJ = c350400Dhj;
        ultimateBuyCacheQueryHelperLJIILIIL.LIZIZ = pairLJIIZILJ;
        if (z2) {
            Map<String, UltimateBuyCacheQueryHelper> map3 = UltimateBuyCacheHelper.LIZIZ;
            EventActionImpl eventActionImpl = new EventActionImpl();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", "ultimate_buy_prefetch");
            eventActionImpl.LIZJ("sku_cache_monitor", linkedHashMap);
        }
        C350500Dht c350500Dht3 = this.k;
        if (c350500Dht3 != null && (c350460Dhp3 = c350500Dht3.LIZ) != null) {
            c350460Dhp3.LIZ(BuyNowFirstScreenNode.QUERY_PARAM_END, System.currentTimeMillis());
        }
        C350500Dht c350500Dht4 = this.k;
        if (c350500Dht4 != null && (c350460Dhp2 = c350500Dht4.LIZ) != null) {
            c350460Dhp2.LIZ(BuyNowFirstScreenNode.FETCH_START, System.currentTimeMillis());
        }
        C350500Dht c350500Dht5 = this.k;
        if (c350500Dht5 != null && (c350460Dhp = c350500Dht5.LIZ) != null) {
            c350460Dhp.LIZ(BuyNowFirstScreenNode.NATIVE_NET_START, System.currentTimeMillis());
        }
        Map<String, ECParamTracker> map4 = ECParamTrackerCenter.LIZ;
        InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(this.b);
        if (interfaceC335580CyvLIZJ != null) {
            interfaceC335580CyvLIZJ.LJ("/order/component/confirmOrder/", new ALambdaS838S0100000_7(first, 508));
        }
        C350220DhR c350220DhR7 = this.l;
        if (c350220DhR7 != null && (queryParam = c350220DhR7.getQueryParam("shape")) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParam);
        } else {
            intOrNull = null;
        }
        BuyNowRepository.LIZLLL(first, iLIZ, iLIZIZ, intOrNull, z2).subscribeOn(Schedulers.newThread()).map(new AFunctionS441S0100000_7((Function1) new ALambdaS891S0100000_7(this, 283), 14)).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SsResponse<String>>() { // from class: X.0DhZ
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e2) {
                Intrinsics.checkNotNullParameter(e2, "e");
                if (this.a.LJIILIIL().LJI) {
                    return;
                }
                BuyNowStarter buyNowStarter = this.a;
                String strLJIILLIIL = buyNowStarter.LJIILLIIL();
                C350410Dhk c350410Dhk = new C350410Dhk(null, null, null);
                c350410Dhk.setStatusCode(1);
                buyNowStarter.LJIJJ(new C352510Dl8(strLJIILLIIL, null, c350410Dhk, z, e2, C0HNX.LIZ(e2), 0, false, false, 384));
                if (z2) {
                    SkuCommonToast.LIZ("商详预取极致提单Fail");
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(SsResponse<String> ssResponse) throws JSONException {
                Boolean boolValueOf;
                C350460Dhp c350460Dhp6;
                C350460Dhp c350460Dhp7;
                C350460Dhp c350460Dhp8;
                C350460Dhp c350460Dhp9;
                String str6;
                Map<String, Long> serverTiming;
                C350460Dhp c350460Dhp10;
                C350460Dhp c350460Dhp11;
                C350460Dhp c350460Dhp12;
                C350460Dhp c350460Dhp13;
                final SsResponse<String> retrofitResponse = ssResponse;
                Intrinsics.checkNotNullParameter(retrofitResponse, "retrofitResponse");
                if (this.a.LJIILIIL().LJI) {
                    Lazy lazy2 = BuyNowLog.LIZ;
                    BuyNowLog.LIZIZ("BuyNowStarter", AFLambdaS303S0000000_7.get$arr$(341));
                    return;
                }
                Lazy lazy3 = BuyNowLog.LIZ;
                BuyNowLog.LIZIZ("BuyNowStarter", AFLambdaS303S0000000_7.get$arr$(342));
                long jCurrentTimeMillis = System.currentTimeMillis();
                C350500Dht c350500Dht6 = this.a.k;
                if (c350500Dht6 != null && (c350460Dhp13 = c350500Dht6.LIZ) != null) {
                    c350460Dhp13.LIZ(BuyNowFirstScreenNode.NATIVE_NET_END, jCurrentTimeMillis);
                }
                C350500Dht c350500Dht7 = this.a.k;
                if (c350500Dht7 != null && (c350460Dhp12 = c350500Dht7.LIZ) != null) {
                    c350460Dhp12.LIZ(BuyNowFirstScreenNode.PARSE_RESPONSE_START, System.currentTimeMillis());
                }
                C350410Dhk c350410Dhk = (C350410Dhk) GsonProtectorUtils.fromJson(GsonUtil.LIZ(), retrofitResponse.body(), C350410Dhk.class);
                C350500Dht c350500Dht8 = this.a.k;
                if (c350500Dht8 != null && (c350460Dhp11 = c350500Dht8.LIZ) != null) {
                    c350460Dhp11.LIZ(BuyNowFirstScreenNode.PARSE_RESPONSE_END, System.currentTimeMillis());
                }
                if (c350410Dhk != null) {
                    LogPB logPBLIZJ = c350410Dhk.LIZJ();
                    if (logPBLIZJ != null && (serverTiming = logPBLIZJ.getServerTiming()) != null) {
                        BuyNowStarter buyNowStarter = this.a;
                        for (Map.Entry<String, Long> entry : serverTiming.entrySet()) {
                            C350500Dht c350500Dht9 = buyNowStarter.k;
                            if (c350500Dht9 != null && (c350460Dhp10 = c350500Dht9.LIZ) != null) {
                                String node = entry.getKey();
                                long jLJII = C337620D5h.LJII(entry.getValue());
                                Intrinsics.checkNotNullParameter(node, "node");
                                c350460Dhp10.LIZJ(jLJII, node);
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(c350410Dhk.isSuccess());
                } else {
                    boolValueOf = null;
                }
                if (C337620D5h.LJIIIIZZ(boolValueOf)) {
                    if (!z2) {
                        str6 = "/order/component/confirmOrder/";
                    } else {
                        str6 = "/order/component/confirmOrderPrefetch/";
                    }
                    C350340Dhd.LIZ(jCurrentTimeMillis, retrofitResponse, str6);
                    this.a.LJIILIIL().LIZ();
                    if (z2) {
                        SkuCommonToast.LIZ("商详预取极致提单Success");
                    }
                } else if (z2) {
                    SkuCommonToast.LIZ("商详预取极致提单Fail");
                }
                final String strLIZ = C357760Dtb.LIZ(retrofitResponse);
                C350500Dht c350500Dht10 = this.a.k;
                if (c350500Dht10 != null && (c350460Dhp9 = c350500Dht10.LIZ) != null) {
                    c350460Dhp9.LIZ(BuyNowFirstScreenNode.REQUEST_END, System.currentTimeMillis());
                }
                C350500Dht c350500Dht11 = this.a.k;
                if (c350500Dht11 != null && (c350460Dhp8 = c350500Dht11.LIZ) != null) {
                    c350460Dhp8.LIZ(BuyNowFirstScreenNode.RENDER_START, System.currentTimeMillis());
                }
                C350500Dht c350500Dht12 = this.a.k;
                if (c350500Dht12 != null && (c350460Dhp7 = c350500Dht12.LIZ) != null) {
                    c350460Dhp7.LIZ(BuyNowFirstScreenNode.STANDARD_RENDER_START, System.currentTimeMillis());
                }
                final int length = retrofitResponse.body().length();
                BuyNowStarter buyNowStarter2 = this.a;
                buyNowStarter2.LJIJJ(new C352510Dl8(buyNowStarter2.LJIILLIIL(), strLIZ, c350410Dhk, z, null, null, length, false, false, 400));
                C350500Dht c350500Dht13 = this.a.k;
                if (c350500Dht13 != null && (c350460Dhp6 = c350500Dht13.LIZ) != null) {
                    c350460Dhp6.LIZ(BuyNowFirstScreenNode.FETCH_END, System.currentTimeMillis());
                }
                Map<String, ECParamTracker> map5 = ECParamTrackerCenter.LIZ;
                InterfaceC335580Cyv interfaceC335580CyvLIZJ2 = ECParamTrackerCenter.LIZJ(this.a.LJIILLIIL());
                if (interfaceC335580CyvLIZJ2 != null) {
                    interfaceC335580CyvLIZJ2.LJ("/order/component/confirmOrder/", new ALambdaS105S1000000_7(strLIZ, 62));
                }
                final C350400Dhj c350400Dhj2 = c350400Dhj;
                final boolean z4 = z2;
                ThreadUtilKt.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.shopping.buynow.starter.BuyNowStarter$loadUltimateBuyRenderData$4$onNext$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        Map<String, UltimateBuyCacheQueryHelper> map6 = UltimateBuyCacheHelper.LIZIZ;
                        C350400Dhj c350400Dhj3 = c350400Dhj2;
                        Object objFromJson = GsonProtectorUtils.fromJson(GsonUtil.LIZ(), retrofitResponse.body(), (Class<Object>) C350410Dhk.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        boolean zLJFF = UltimateBuyCacheHelper.LJFF(c350400Dhj3, new C350280DhX((C350410Dhk) objFromJson, strLIZ, SystemClock.elapsedRealtime(), length, z4), z4, false, 8);
                        if (z4 && zLJFF) {
                            EventActionImpl eventActionImpl2 = new EventActionImpl();
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.put("type", "ultimate_buy_prefetch_success");
                            eventActionImpl2.LIZJ("sku_cache_monitor", linkedHashMap2);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        return first;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02bf  */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BuyNowStarter(java.lang.String r19, final android.net.Uri r20, X.C349650DgW r21, com.bytedance.android.shopping.api.ultimate.UltimateBuyParams r22, com.bytedance.android.shopping.api.ultimate.UltimateBuyStyleParams r23, X.C349770Dgi r24, java.lang.String r25, boolean r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.starter.BuyNowStarter.<init>(java.lang.String, android.net.Uri, X.0DgW, com.bytedance.android.shopping.api.ultimate.UltimateBuyParams, com.bytedance.android.shopping.api.ultimate.UltimateBuyStyleParams, X.0Dgi, java.lang.String, boolean):void");
    }
}
