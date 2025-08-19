package com.bytedance.android.shopping.new_cart.router;

import X.C0D25;
import X.C0DZ4;
import X.C0E5M;
import X.C1886380z4z;
import X.C356140Dqz;
import X.C360220DxZ;
import X.C360320Dxj;
import X.C360400Dxr;
import X.C361010Dyq;
import X.C617002Mb;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup.SlcECTagGroupElementViewManager;
import com.bytedance.android.shopping.new_cart.container.CartFragment;
import com.bytedance.android.shopping.new_cart.container.CartTemplateMgr;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import com.bytedance.android.shopping.new_cart.monitor.ECCartMonitorReporter;
import com.bytedance.android.shopping.new_cart.params.CartParams;
import com.bytedance.android.shopping.new_cart.repo.CartRepository;
import com.bytedance.android.shopping.new_cart.utils.CartCommonLog;
import com.bytedance.android.shopping.new_cart.yata.abilities.CartYataLogImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.imagepipeline.common.Priority;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes53.dex */
public final class NewCartStarter {
    public static DownLinkDataResponse LJIJI;
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public final String LJIILIIL;
    public final CartYataLogImpl LJIILJJIL;
    public final int LJIILL;
    public final List<String> LJIILLIIL;
    public final boolean LJIIZILJ;
    public final Lazy LJIJ;

    public final void LJFF() {
        int i = ECCartMonitorReporter.LIZJ;
        C360320Dxj.LIZ().getClass();
        CommerceMonitorManager.INSTANCE.createAndReportMonitor(MonitorScenes.EC_PERF_PAGE_START_CART, null, new LinkedHashMap(), null);
        C360320Dxj.LIZ().getClass();
        ECCartMonitorReporter.LJ.LIZ = 0L;
        SlcECTagGroupElementViewManager.d5.getClass();
        if (SlcECTagGroupElementViewManager.c5 == null) {
            SlcECTagGroupElementViewManager.c5 = ECCartMonitorReporter.LJFF;
        }
        this.LJIIJJI = C0E5M.LIZ.create("ec_perf_duration_cart");
        ECCartMonitorReporter eCCartMonitorReporterLIZ = C360320Dxj.LIZ();
        String str = this.LJIIJJI;
        eCCartMonitorReporterLIZ.getClass();
        ECCartMonitorReporter.LIZ(str, "initial");
        ECCartMonitorReporter eCCartMonitorReporterLIZ2 = C360320Dxj.LIZ();
        String str2 = this.LJIIJJI;
        eCCartMonitorReporterLIZ2.getClass();
        ECCartMonitorReporter.LIZ(str2, "request_start");
        ECCartMonitorReporter eCCartMonitorReporterLIZ3 = C360320Dxj.LIZ();
        eCCartMonitorReporterLIZ3.getClass();
        YataRefreshPerfMonitor yataRefreshPerfMonitor = new YataRefreshPerfMonitor(System.currentTimeMillis(), "biz_first_enter");
        String strValueOf = String.valueOf(yataRefreshPerfMonitor.hashCode());
        eCCartMonitorReporterLIZ3.LIZIZ.put(strValueOf, yataRefreshPerfMonitor);
        this.LJIIL = strValueOf;
        C360320Dxj.LIZ().LIZJ(this.LJIIL, NewCartActivity.x);
    }

    public NewCartStarter(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = sessionId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("YATA-CartStarter-");
        sb.append(sessionId);
        this.LJIILIIL = StringBuilderCache.release(sb);
        this.LJIILJJIL = new CartYataLogImpl();
        this.LJIILL = 6;
        ECSettingKeys eCSettingKeys = ECSettingKeys.INSTANCE;
        this.LJIILLIIL = eCSettingKeys.getCART_ENTER_PERF_OPT_V1().LIZ();
        this.LJIIZILJ = eCSettingKeys.getCART_ENTER_PERF_OPT_V1().LJ();
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 722));
    }

    public final void LIZ(String str) {
        if (LJIJI != null && ((Boolean) this.LJIJ.getValue()).booleanValue()) {
            int i = ECCartMonitorReporter.LIZJ;
            ECCartMonitorReporter eCCartMonitorReporterLIZ = C360320Dxj.LIZ();
            String str2 = this.LJIIJJI;
            eCCartMonitorReporterLIZ.getClass();
            ECCartMonitorReporter.LIZ(str2, "request_end");
            ECCartMonitorReporter eCCartMonitorReporterLIZ2 = C360320Dxj.LIZ();
            String str3 = this.LJIIJJI;
            eCCartMonitorReporterLIZ2.getClass();
            ECCartMonitorReporter.LIZ(str3, "render_start");
            LIZLLL(LJIJI);
            return;
        }
        C360220DxZ.LIZ(this.LIZ, "GetCartCacheResponse");
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        Lazy lazy = CartCommonLog.LIZ;
        CartCommonLog.LIZ("NewCartStarter", (NewCartStarter$getCartCacheResponse$1) new Function0<String>() { // from class: com.bytedance.android.shopping.new_cart.router.NewCartStarter$getCartCacheResponse$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCartCacheResponse thread = ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                return StringBuilderCache.release(sb);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new NewCartStarter$getCartCacheResponse$2(this, str, null), 3, null);
    }

    public final void LIZIZ(Throwable th) {
        String message;
        String str = this.LIZ;
        DownLinkDataResponse downLinkDataResponse = new DownLinkDataResponse(null);
        downLinkDataResponse.setStatusCode(1);
        EventBusWrapper.postSticky(new C361010Dyq(str, downLinkDataResponse));
        int i = ECCartMonitorReporter.LIZJ;
        ECCartMonitorReporter eCCartMonitorReporterLIZ = C360320Dxj.LIZ();
        String str2 = this.LJIIJJI;
        eCCartMonitorReporterLIZ.getClass();
        ECCartMonitorReporter.LIZ(str2, "request_end");
        String message2 = th.getMessage();
        String str3 = "";
        if (message2 == null) {
            message2 = "";
        }
        if (message2.length() == 0) {
            EnsureManager.ensureNotReachHere(th);
            message2 = C617002Mb.LIZ(th);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(message2);
        sb.append("; cause: ");
        Throwable cause = th.getCause();
        if (cause != null) {
            message = cause.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        C360400Dxr.LJIIIIZZ("PREFETCH-ON-Error", strRelease, null, MapsKt__MapsKt.emptyMap());
        String str4 = this.LIZIZ;
        if (str4 != null) {
            str3 = str4;
        }
        C360400Dxr.LIZIZ(strRelease, str3);
    }

    public final void LIZLLL(DownLinkDataResponse downLinkDataResponse) {
        DownLinkData yataData;
        Map<String, NodeData> data;
        Collection<NodeData> collectionValues;
        Object obj;
        Object obj2;
        if (this.LJIIZILJ && downLinkDataResponse != null && (yataData = downLinkDataResponse.getYataData()) != null && (data = yataData.getData()) != null && (collectionValues = data.values()) != null) {
            int i = 0;
            for (NodeData nodeData : collectionValues) {
                if (i < 5 && Intrinsics.areEqual(nodeData.LJIIJ(), "product_card")) {
                    Map<String, Object> fields = nodeData.getFields();
                    String str = null;
                    if (fields != null) {
                        obj = fields.get("basic_info");
                    } else {
                        obj = null;
                    }
                    Map<String, Object> mapLJIILIIL = C0DZ4.LJIILIIL(obj);
                    if (mapLJIILIIL != null) {
                        obj2 = mapLJIILIIL.get("spec_pic");
                    } else {
                        obj2 = null;
                    }
                    if (obj2 instanceof String) {
                        str = (String) obj2;
                    }
                    C1886380z4z.LJII.getClass();
                    String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty("ec_cart_product_cover");
                    if (strTakeIfNotEmpty == null) {
                        strTakeIfNotEmpty = "unknown";
                    }
                    C1886380z4z c1886380z4z = new C1886380z4z("ec_cart", strTakeIfNotEmpty);
                    Lazy lazy = CartCommonLog.LIZ;
                    CartCommonLog.LIZ("NewCartStarter", new ALambdaS105S1000000_7(str, 63));
                    i++;
                    if (str != null) {
                        ImageExtensionsKt.LJJIFFI(null, null, c1886380z4z, str, null, Priority.IMMEDIATE, null, null, true);
                    }
                }
            }
        }
    }

    public final void LJ(CartParams cartParams) {
        int i = ECCartMonitorReporter.LIZJ;
        C360320Dxj.LIZ().LIZJ(this.LJIIL, NewCartActivity.y);
        this.LJIILJJIL.LIZ(this.LJIILL, this.LJIILIIL, AFLambdaS303S0000000_7.get$arr$(438));
        int heightPercent = cartParams.getHeightPercent();
        int heightPercent2 = 100;
        if (1 <= heightPercent && heightPercent < 100) {
            heightPercent2 = cartParams.getHeightPercent();
        }
        CartRepository cartRepository = CartRepository.INSTANCE;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(cartParams.getSchemaParamsOrCreate());
        Pair[] pairArr = new Pair[10];
        String cartIds = cartParams.getCartIds();
        String str = "";
        if (cartIds == null) {
            cartIds = "";
        }
        pairArr[0] = TuplesKt.to("selected_cart_ids", cartIds);
        String shopIds = cartParams.getShopIds();
        if (shopIds == null) {
            shopIds = "";
        }
        pairArr[1] = TuplesKt.to("selected_shop_ids", shopIds);
        pairArr[2] = TuplesKt.to("source_type", "104");
        pairArr[3] = TuplesKt.to("query_scene", "first_enter");
        pairArr[4] = TuplesKt.to("page_name", "product_cart_page");
        pairArr[5] = TuplesKt.to("page_type", "YATA_Android");
        String anchorCartId = cartParams.getAnchorCartId();
        if (anchorCartId == null) {
            anchorCartId = "";
        }
        pairArr[6] = TuplesKt.to("anchor_cart_id", anchorCartId);
        String transparentParams = cartParams.getTransparentParams();
        if (transparentParams != null) {
            str = transparentParams;
        }
        pairArr[7] = TuplesKt.to("transparent_params", str);
        pairArr[8] = TuplesKt.to("session_id", this.LIZ);
        pairArr[9] = TuplesKt.to("current_cart_height_percent", String.valueOf(heightPercent2));
        linkedHashMap.putAll(MapsKt__MapsKt.mapOf(pairArr));
        cartRepository.firstQuery(new C356140Dqz(linkedHashMap, "", "", "1.21.0")).subscribeOn(Schedulers.newThread()).subscribe(new Observer<SsResponse<String>>() { // from class: X.0DxV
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
                this.a.LIZIZ(e);
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x009d  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x00e2  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00f0  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0122  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0126  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0138  */
            @Override // io.reactivex.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onNext(com.bytedance.retrofit2.SsResponse<java.lang.String> r13) {
                /*
                    Method dump skipped, instructions count: 314
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C360180DxV.onNext(java.lang.Object):void");
            }
        });
    }

    public final CartFragment LIZJ(Context context, Map params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C0D25.LIZ.getClass();
        C0D25.LIZ(context);
        LJFF();
        LIZ((String) params.get("new_source_type"));
        CartTemplateMgr.preload(context);
        this.LJIILJJIL.LIZ(this.LJIILL, this.LJIILIIL, AFLambdaS303S0000000_7.get$arr$(433));
        this.LIZIZ = (String) params.get("new_source_type");
        this.LIZJ = (String) params.get("history_path");
        this.LIZLLL = (String) params.get("enter_from_live_saas");
        this.LJ = (String) params.get("ecom_scene_id");
        this.LJFF = (String) params.get("cart_ids");
        this.LJI = (String) params.get("shop_ids");
        this.LJII = (String) params.get("show_shop_ids");
        String str = (String) params.get("anchor_cart_id");
        this.LJIIIIZZ = str;
        String str2 = this.LIZIZ;
        String str3 = this.LIZJ;
        String str4 = this.LIZLLL;
        String str5 = this.LJ;
        String str6 = this.LJFF;
        String str7 = this.LJI;
        String str8 = this.LJII;
        HashMap map = new HashMap();
        map.putAll(params);
        CartParams cartParams = new CartParams(str2, str3, str4, str5, str6, str7, str8, str, map, this.LJIIJJI, this.LJIIL, null, 0, null);
        LJ(cartParams);
        this.LJIILJJIL.LIZ(this.LJIILL, this.LJIILIIL, AFLambdaS303S0000000_7.get$arr$(434));
        String sessionId = this.LIZ;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        CartFragment cartFragment = new CartFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("CART_PARAM", cartParams);
        bundle.putSerializable("PrefechSessionId", sessionId);
        cartFragment.setArguments(bundle);
        return cartFragment;
    }
}
