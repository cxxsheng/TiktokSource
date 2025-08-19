package com.bytedance.forest.pollyfill;

import X.AbstractC1530570pp6;
import X.AbstractC1530860ppZ;
import X.AbstractC1531060ppt;
import X.C1530670ppG;
import X.C1530850ppY;
import X.C1531040ppr;
import X.InterfaceC1531120ppz;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.HttpResponseCache;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.bytedance.forest.pollyfill.TTNetDepender;
import com.bytedance.forest.pollyfill.TTNetDepender$tryFetchFromCache$2;
import com.bytedance.forest.utils.OfflineUtil;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class TTNetDepender$tryFetchFromCache$2 extends Lambda implements Function1<HttpResponseCache, Pair<? extends Boolean, ? extends Boolean>> {
    public final /* synthetic */ AbstractC1531060ppt $httpRequest;
    public final /* synthetic */ boolean $mustRevalidate;
    public final /* synthetic */ boolean $onlyLocal;
    public final /* synthetic */ Response $response;
    public final /* synthetic */ TTNetDepender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTNetDepender$tryFetchFromCache$2(TTNetDepender tTNetDepender, Response response, AbstractC1531060ppt abstractC1531060ppt, boolean z, boolean z2) {
        super(1);
        this.this$0 = tTNetDepender;
        this.$response = response;
        this.$httpRequest = abstractC1531060ppt;
        this.$mustRevalidate = z;
        this.$onlyLocal = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v41, types: [T, X.0ppZ] */
    /* JADX WARN: Type inference failed for: r8v7, types: [T, X.0ppZ] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Pair<? extends Boolean, ? extends Boolean> invoke(HttpResponseCache httpResponseCache) throws ForestNetAPI.HttpResponse.Companion.ForestNetException {
        Map<String, String> mapLJI;
        C1531040ppr c1531040pprLIZ;
        Integer intOrNull;
        boolean z;
        String path;
        File file;
        File file2;
        List<String> listSplit$default;
        String str;
        HttpResponseCache httpResponseCache2 = httpResponseCache;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String path2 = null;
        objectRef.element = null;
        if (this.$response.LJIILLIIL.isWebRequest()) {
            mapLJI = httpResponseCache2.LJI();
            TTNetDepender tTNetDepender = this.this$0;
            ConcurrentHashMap<String, String> concurrentHashMap = this.$httpRequest.LIZIZ;
            tTNetDepender.getClass();
            if (mapLJI != null) {
                String str2 = mapLJI.get("vary");
                if (str2 != null && (!StringsKt__StringsKt.isBlank(str2)) && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (!listSplit$default.isEmpty())) {
                    for (String str3 : listSplit$default) {
                        if (!StringsKt__StringsKt.isBlank(str3)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("forest-append-");
                            sb.append(str3);
                            String str4 = mapLJI.get(StringBuilderCache.release(sb));
                            if (concurrentHashMap == null || (str = concurrentHashMap.get(str3)) == null) {
                                str = "";
                            }
                            if (!Intrinsics.areEqual(str4, str)) {
                            }
                        }
                    }
                }
            }
            Boolean bool = Boolean.FALSE;
            return new Pair<>(bool, bool);
        }
        mapLJI = null;
        if (!this.$mustRevalidate && !httpResponseCache2.LJ()) {
            T t2 = objectRef.element;
            T t3 = t2;
            if (t2 == 0) {
                AbstractC1530860ppZ abstractC1530860ppZLJFF = httpResponseCache2.LJFF(this.$response.LJIILLIIL, this.this$0.LIZ);
                t3 = abstractC1530860ppZLJFF;
                if (abstractC1530860ppZLJFF == null) {
                    Boolean bool2 = Boolean.FALSE;
                    return new Pair<>(bool2, bool2);
                }
            }
            objectRef.element = t3;
            this.this$0.LIZ.LJI.LIZIZ(4, "TTNetDepender", true, null, "cdn_ttnet_hit_disk_response_cache", new ALambdaS862S0100000_31(this, 120));
            this.$response.LJIILL(true);
            Response response = this.$response;
            if (httpResponseCache2.LIZ() && (file2 = httpResponseCache2.LIZJ) != null) {
                path2 = file2.getPath();
            }
            response.LJIIJJI(path2);
            this.$response.LJIIJ(true);
            this.$response.LJIILIIL((AbstractC1530570pp6) objectRef.element);
            Response response2 = this.$response;
            response2.LJFF = mapLJI;
            TTNetDepender tTNetDepender2 = this.this$0;
            AbstractC1530860ppZ abstractC1530860ppZ = (AbstractC1530860ppZ) objectRef.element;
            tTNetDepender2.getClass();
            TTNetDepender.LIZLLL(mapLJI, response2, true, abstractC1530860ppZ);
            return new Pair<>(Boolean.TRUE, Boolean.FALSE);
        }
        this.this$0.LIZ.LJI.LIZIZ(4, "TTNetDepender", true, null, "cdn_ttnet_cache_expired_or_revalidate", new ALambdaS862S0100000_31(this, BuildConfig.VERSION_CODE));
        if (!this.$response.LJIILLIIL.getEnableNegotiation()) {
            C1530670ppG.LIZ(this.this$0.LIZ.LJI, 6, "TTNetDepender", "negotiation disabled, do not start revalidate", false, null, null, 56);
            Boolean bool3 = Boolean.FALSE;
            return new Pair<>(bool3, bool3);
        }
        if (mapLJI == null && (mapLJI = httpResponseCache2.LJI()) == null) {
            C1530670ppG.LIZ(this.this$0.LIZ.LJI, 6, "TTNetDepender", "stale cache but no headers found", true, null, null, 48);
            Boolean bool4 = Boolean.FALSE;
            return new Pair<>(bool4, bool4);
        }
        if (this.$onlyLocal) {
            C1530670ppG.LIZ(this.this$0.LIZ.LJI, 6, "TTNetDepender", "only local, do not start revalidate", false, null, null, 56);
            Boolean bool5 = Boolean.FALSE;
            return new Pair<>(bool5, bool5);
        }
        this.this$0.LIZ.LIZIZ(null, new String[]{"cdn_ttnet_prepare_negotiation_start"});
        HashMap map = new HashMap();
        Map linkedHashMap = this.$httpRequest.LIZIZ;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
        String str5 = mapLJI.get("last-modified");
        if (str5 != null) {
            map.put("If-Modified-Since", str5);
        }
        String str6 = mapLJI.get("etag");
        if (str6 != null) {
            map.put("If-None-Match", str6);
        }
        if (GeckoXAdapter.Companion.isCDNMultiVersionResource(this.$httpRequest.LIZJ)) {
            DefaultForestNetAPI defaultForestNetAPI = TTNetDepender.LIZLLL;
            Lazy lazy = CDNFetchDepender.LIZ;
            c1531040pprLIZ = defaultForestNetAPI.LIZ(CDNFetchDepender.LIZ(this.$httpRequest.LIZJ), map);
        } else {
            c1531040pprLIZ = TTNetDepender.LIZLLL.LIZ(this.$httpRequest.LIZJ, map);
        }
        this.this$0.LIZ.LIZIZ(null, new String[]{"cdn_ttnet_prepare_negotiation_finish"});
        this.this$0.LIZ.LIZIZ(null, new String[]{"cdn_ttnet_negotiation_request_start"});
        TTNetDepender.Companion companion = TTNetDepender.LJ;
        Response response3 = this.$response;
        C1530850ppY c1530850ppY = this.this$0.LIZ;
        companion.getClass();
        final ForestNetAPI.HttpResponse httpResponseLIZIZ = TTNetDepender.Companion.LIZIZ(response3, c1531040pprLIZ, c1530850ppY);
        this.this$0.LIZ.LIZIZ(null, new String[]{"cdn_ttnet_negotiation_request_finish"});
        c1531040pprLIZ.LIZJ = this.$httpRequest.LIZJ;
        if (httpResponseLIZIZ != null) {
            if (httpResponseLIZIZ.LIZ == 304) {
                this.this$0.LIZ.LIZIZ(null, new String[]{"cdn_ttnet_write_cache_start"});
                this.this$0.LIZ.LJI.LIZIZ(4, "TTNetDepender", true, null, "cdn_ttnet_write_cache", new ALambdaS862S0100000_31(this, 122));
                C1530670ppG.LIZ(this.this$0.LIZ.LJI, 4, "TTNetDepender", "header of revalidate response is " + httpResponseLIZIZ.LIZJ, false, null, null, 56);
                Response response4 = this.$response;
                if (httpResponseCache2.LIZ() && (file = httpResponseCache2.LIZJ) != null) {
                    path = file.getPath();
                } else {
                    path = null;
                }
                response4.LJIIJJI(path);
                ?? LJFF = httpResponseCache2.LJFF(this.$response.LJIILLIIL, this.this$0.LIZ);
                objectRef.element = LJFF;
                if (LJFF == 0) {
                    httpResponseCache2.LIZLLL(true);
                    this.this$0.LIZ.LJI.LIZIZ(6, "TTNetDepender", true, null, "", new ALambdaS862S0100000_31(this, 123));
                    return new Pair<>(Boolean.FALSE, Boolean.TRUE);
                }
                z = !httpResponseLIZIZ.LIZJ.isEmpty();
                List<String> list = OfflineUtil.LIZ;
                Map mapLJI2 = OfflineUtil.LJI(mapLJI);
                if (z) {
                    this.this$0.LIZ.LJI.LIZIZ(4, "TTNetDepender", false, null, "", new ALambdaS862S0100000_31(this, 124));
                    ((HashMap) mapLJI2).putAll(httpResponseLIZIZ.LIZJ);
                    try {
                        httpResponseCache2.LJIIIIZZ(httpResponseLIZIZ, (AbstractC1530860ppZ) objectRef.element, this.$response);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.for2.pollyfill.TTNetDepender$tryFetchFromCache$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        httpResponseCache2.LIZLLL(false);
                    }
                }
                this.this$0.LIZ.LIZIZ(null, new String[]{"cdn_ttnet_write_cache_finish"});
                Response response5 = this.$response;
                response5.LJ = httpResponseLIZIZ;
                response5.LJIIZILJ = true;
                response5.LJIIJ(true);
                TTNetDepender tTNetDepender3 = this.this$0;
                Response response6 = this.$response;
                AbstractC1530860ppZ abstractC1530860ppZ2 = (AbstractC1530860ppZ) objectRef.element;
                tTNetDepender3.getClass();
                TTNetDepender.LIZLLL(mapLJI2, response6, false, abstractC1530860ppZ2);
            } else if (httpResponseLIZIZ.LIZ == 200) {
                this.this$0.LIZ.LIZIZ(null, new String[]{"cdn_ttnet_write_cache_start"});
                this.this$0.LIZ.LJI.LIZIZ(4, "TTNetDepender", true, null, "cdn_ttnet_request_is_valid", new ALambdaS862S0100000_31(this, 125));
                ?? LIZ = this.this$0.LIZ.LIZ(new InterfaceC1531120ppz() { // from class: X.0pqL
                    @Override // X.InterfaceC1531120ppz
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1531120ppz
                    public final InputStream provideInputStream() {
                        return httpResponseLIZIZ.LIZ();
                    }
                }, this.$response.LJIILLIIL);
                List<String> list2 = OfflineUtil.LIZ;
                String str7 = httpResponseLIZIZ.LIZJ.get("content-length");
                if (str7 != null) {
                    intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str7);
                } else {
                    intOrNull = null;
                }
                LIZ.initCache$forest_release(intOrNull);
                objectRef.element = LIZ;
                if (this.$response.LJIILLIIL.getNeedLocalFile() && !this.this$0.LIZJ(httpResponseLIZIZ, (AbstractC1530860ppZ) objectRef.element, this.$response)) {
                    C1530670ppG.LIZ(this.this$0.LIZ.LJI, 6, "TTNetDepender", "store file failed.", true, null, null, 48);
                    return new Pair<>(Boolean.FALSE, Boolean.TRUE);
                }
                if (!this.$response.LJIILLIIL.getNeedLocalFile()) {
                    ((Handler) ThreadUtils.LIZIZ.getValue()).post(new Runnable() { // from class: X.0pqD
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC1530860ppZ abstractC1530860ppZ3 = (AbstractC1530860ppZ) objectRef.element;
                            if (abstractC1530860ppZ3 != null) {
                                TTNetDepender$tryFetchFromCache$2 tTNetDepender$tryFetchFromCache$2 = this.a;
                                tTNetDepender$tryFetchFromCache$2.this$0.LIZJ(httpResponseLIZIZ, abstractC1530860ppZ3, tTNetDepender$tryFetchFromCache$2.$response);
                            }
                            TTNetDepender.LIZJ.remove(this.a.$httpRequest.toString());
                        }
                    });
                }
                this.this$0.LIZ.LIZIZ(null, new String[]{"cdn_ttnet_write_cache_finish"});
                Response response7 = this.$response;
                response7.LJ = httpResponseLIZIZ;
                TTNetDepender tTNetDepender4 = this.this$0;
                Map<String, String> map2 = httpResponseLIZIZ.LIZJ;
                AbstractC1530860ppZ abstractC1530860ppZ3 = (AbstractC1530860ppZ) objectRef.element;
                tTNetDepender4.getClass();
                TTNetDepender.LIZLLL(map2, response7, false, abstractC1530860ppZ3);
                httpResponseCache2.LIZLLL(false);
                Response response8 = this.$response;
                response8.LJIIZILJ = true;
                response8.LJIIJ(false);
                z = true;
            }
            this.$response.LJIILL(true);
            this.$response.LJIILIIL((AbstractC1530570pp6) objectRef.element);
            return new Pair<>(Boolean.TRUE, Boolean.valueOf(z));
        }
        httpResponseCache2.LIZLLL(false);
        return new Pair<>(Boolean.FALSE, Boolean.TRUE);
    }
}
