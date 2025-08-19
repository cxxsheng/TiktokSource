package com.bytedance.locallife.poi.dito.container.api;

import X.C028N;
import X.C1293740jf7;
import X.C1903020zVp;
import X.C1908340zeP;
import X.C1908380zeT;
import X.C1912220zkf;
import X.C1914690zoe;
import X.C207647167e;
import X.InterfaceC1293660jez;
import X.InterfaceC1492840oqF;
import X.InterfaceC1908350zeQ;
import X.InterfaceC1908400zeV;
import Y.AOSubscribeS67S0400000_9;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.model.response.BaseResponse;
import com.bytedance.locallife.poi.dito.container.api.DitoPoiApi;
import com.bytedance.locallife.poi.settings.IPoiSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.Path;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchType;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS213S1100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import retrofit2.http.Streaming;

/* loaded from: classes32.dex */
public final class DitoPoiApi implements InterfaceC1908400zeV, InterfaceC1908350zeQ {
    public static String LJFF;
    public static Function6<? super DitoResponse, ? super Boolean, ? super Integer, ? super Long, ? super Long, ? super String, Unit> LJI = (DitoPoiApi$Companion$chunkCallback$1) new Function6<DitoResponse, Boolean, Integer, Long, Long, String, Unit>() { // from class: com.bytedance.locallife.poi.dito.container.api.DitoPoiApi$Companion$chunkCallback$1
        @Override // kotlin.jvm.functions.Function6
        public /* bridge */ /* synthetic */ Unit invoke(DitoPoiApi.DitoResponse ditoResponse, Boolean bool, Integer num, Long l, Long l2, String str) {
            bool.booleanValue();
            num.intValue();
            l.longValue();
            l2.longValue();
            Intrinsics.checkNotNullParameter(ditoResponse, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(str, "<anonymous parameter 5>");
            return Unit.INSTANCE;
        }
    };
    public final boolean LIZ;
    public final Map<String, String> LIZIZ;
    public final DitoViewModel LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public interface DitoPoiRequestApi {
        public static final C1903020zVp LIZ = C1903020zVp.LIZ;

        @Headers({"Dito-Use-Chunk:1"})
        @Streaming
        @GET("{path}")
        Observable<SsResponse<InterfaceC1293660jez>> getDitoChunkDataNoPathEncode(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @QueryMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

        @Headers({"Dito-Use-Chunk:1"})
        @Streaming
        @GET("{path}")
        Observable<SsResponse<InterfaceC1293660jez>> getDitoChunkDataPrefetchPrePageNoPathEncode(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @QueryMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

        @GET("{path}")
        Observable<SsResponse<DitoResponse>> getDitoData(@Path(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @QueryMap Map<String, Object> map, @HeaderMap Map<String, String> map2);
    }

    public static final class DitoResponse extends BaseResponse implements Serializable {

        @SerializedName("dito_data")
        public final DitoPage ditoPage;

        @SerializedName("server_trace")
        public final Map<String, Integer> serverTrace;

        @SerializedName("total_cost")
        public final int totalCost;

        public final DitoResponse copy(DitoPage ditoPage, int i, Map<String, Integer> map) {
            return new DitoResponse(ditoPage, i, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DitoResponse)) {
                return false;
            }
            DitoResponse ditoResponse = (DitoResponse) obj;
            return Intrinsics.areEqual(this.ditoPage, ditoResponse.ditoPage) && this.totalCost == ditoResponse.totalCost && Intrinsics.areEqual(this.serverTrace, ditoResponse.serverTrace);
        }

        public int hashCode() {
            DitoPage ditoPage = this.ditoPage;
            int iHashCode = (((ditoPage == null ? 0 : ditoPage.hashCode()) * 31) + this.totalCost) * 31;
            Map<String, Integer> map = this.serverTrace;
            return iHashCode + (map != null ? map.hashCode() : 0);
        }

        @Override // com.bytedance.locallife.model.response.BaseResponse
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DitoResponse(ditoPage=");
            sb.append(this.ditoPage);
            sb.append(", totalCost=");
            sb.append(this.totalCost);
            sb.append(", serverTrace=");
            sb.append(this.serverTrace);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final DitoPage getDitoPage() {
            return this.ditoPage;
        }

        public final Map<String, Integer> getServerTrace() {
            return this.serverTrace;
        }

        public final int getTotalCost() {
            return this.totalCost;
        }

        public DitoResponse() {
            this(null, 0, null);
        }

        public DitoResponse(DitoPage ditoPage, int i, Map<String, Integer> map) {
            this.ditoPage = ditoPage;
            this.totalCost = i;
            this.serverTrace = map;
        }
    }

    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
    @Override // X.InterfaceC1908400zeV
    public final Observable<C1914690zoe> LIZIZ(C1908380zeT requestData) {
        ?? r1;
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        if (RxJavaPlugins.LIZIZ() != null) {
            HostServiceUtilsKt.LJIIZILJ().LJI();
        } else {
            RxJavaPlugins.LIZLLL(new Consumer() { // from class: X.04Yz
                @Override // io.reactivex.functions.Consumer
                public final /* bridge */ /* synthetic */ void accept(Object obj) {
                }
            });
        }
        HostServiceUtilsKt.LJJIJLIJ().LJII(requestData.LIZIZ.get("poi_id"));
        if (C028N.LIZ(C207647167e.LIZ)) {
            requestData.LIZIZ.put("router_params", C207647167e.LIZ);
        }
        Map<String, Object> mapLIZ = C1908340zeP.LIZ(requestData, HostServiceUtilsKt.LJJIIZI().LJFF());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object obj = requestData.LIZLLL.get("downgrade_url");
        if (obj instanceof String) {
            r1 = (String) obj;
        } else {
            r1 = 0;
        }
        objectRef.element = r1;
        if (r1 == 0 || r1.length() == 0) {
            objectRef.element = "/aweme/v1/dito/";
        }
        Map<String, String> mapLJIIIZ = HostServiceUtilsKt.LJJIJLIJ().LJIIIZ(this.LIZIZ);
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        Map<String, String> mapLIZIZ = ((InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class)).LIZIZ();
        if ((true ^ mapLIZIZ.isEmpty()) && mapLIZIZ.containsKey("ability_info") && C1912220zkf.LJIIIZ(mapLIZIZ.get("ability_info"))) {
            requestData.LIZIZ.putAll(mapLIZIZ);
        }
        if (C1293740jf7.LIZ(Intrinsics.areEqual(requestData.LIZIZ.get("dito_retry"), "yes"))) {
            Observable<C1914690zoe> observableCreate = Observable.create(new AOSubscribeS67S0400000_9(this, objectRef, mapLIZ, mapLJIIIZ, 0));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "@SuppressLint(\"CheckResu…        }\n        }\n    }");
            return observableCreate;
        }
        Observable map = ((DitoPoiRequestApi) this.LJ.getValue()).getDitoData("/aweme/v1/dito/", mapLIZ, mapLJIIIZ).map(new Function() { // from class: X.0zVa
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj2) {
                DitoPageInfo pageInfo;
                Map<String, Object> data;
                String str;
                SsResponse it = (SsResponse) obj2;
                Intrinsics.checkNotNullParameter(it, "it");
                DitoPoiApi.DitoResponse ditoResponse = (DitoPoiApi.DitoResponse) it.body();
                DitoPage ditoPage = ditoResponse.getDitoPage();
                if (ditoPage != null && (pageInfo = ditoPage.getPageInfo()) != null && (data = pageInfo.getData()) != null) {
                    BaseResponse.ServerTimeExtra serverTimeExtra = ditoResponse.extra;
                    if (serverTimeExtra == null || (str = serverTimeExtra.logid) == null) {
                        str = "";
                    }
                    data.put("extraLogId", str);
                }
                return C1917460zt7.LIZ(it, ditoResponse.getDitoPage());
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "ditoNormalApi.getDitoDat…toPage)\n                }");
        return map;
    }

    @Override // X.InterfaceC1908350zeQ
    public final void LIZ(C1908380zeT requestData, PrefetchType prefetchType) {
        String strLJJIJL;
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(prefetchType, "prefetchType");
        if (C028N.LIZ(C207647167e.LIZ)) {
            requestData.LIZIZ.put("router_params", C207647167e.LIZ);
        }
        Map<String, String> mapLJIIIZ = HostServiceUtilsKt.LJJIJLIJ().LJIIIZ(this.LIZIZ);
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        Map<String, String> mapLIZIZ = ((InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class)).LIZIZ();
        if ((!mapLIZIZ.isEmpty()) && mapLIZIZ.containsKey("ability_info") && C1912220zkf.LJIIIZ(mapLIZIZ.get("ability_info"))) {
            requestData.LIZIZ.putAll(mapLIZIZ);
        }
        Map<String, Object> mapLIZ = C1908340zeP.LIZ(requestData, HostServiceUtilsKt.LJJIIZI().LJFF());
        if (C1293740jf7.LIZ(Intrinsics.areEqual(requestData.LIZIZ.get("dito_retry"), "yes"))) {
            if (prefetchType == PrefetchType.PRE_PAGE_PREFETCH && Intrinsics.areEqual(HostServiceUtilsKt.LJIJJ().LIZJ("poi_smart_prefetch_new_path", Boolean.TYPE, Boolean.FALSE), Boolean.TRUE)) {
                PoiSetting poiSettingLIZ = IPoiSetting.LIZ();
                if (poiSettingLIZ == null || (strLJJIJL = poiSettingLIZ.LJJIJL()) == null) {
                    strLJJIJL = "/aweme/v1/dito/prefetch/";
                }
                ((DitoPoiRequestApi) this.LIZLLL.getValue()).getDitoChunkDataPrefetchPrePageNoPathEncode(strLJJIJL, mapLIZ, mapLJIIIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.04Yt
                    @Override // io.reactivex.functions.Consumer
                    public final /* bridge */ /* synthetic */ void accept(Object obj) {
                    }
                }, new Consumer() { // from class: X.04Yu
                    @Override // io.reactivex.functions.Consumer
                    public final /* bridge */ /* synthetic */ void accept(Object obj) {
                    }
                });
                return;
            }
            ((DitoPoiRequestApi) this.LIZLLL.getValue()).getDitoChunkDataNoPathEncode("/aweme/v1/dito/", mapLIZ, mapLJIIIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.04Yv
                @Override // io.reactivex.functions.Consumer
                public final /* bridge */ /* synthetic */ void accept(Object obj) {
                }
            }, new Consumer() { // from class: X.04Yw
                @Override // io.reactivex.functions.Consumer
                public final /* bridge */ /* synthetic */ void accept(Object obj) {
                }
            });
            return;
        }
        ((DitoPoiRequestApi) this.LJ.getValue()).getDitoData("/aweme/v1/dito/", mapLIZ, mapLJIIIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.04Yx
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        }, new Consumer() { // from class: X.04Yy
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        });
    }

    public DitoPoiApi(String uuid, boolean z, Map<String, String> map, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = z;
        this.LIZIZ = map;
        this.LIZJ = ditoViewModel;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS213S1100000_37(uuid, this, 4));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS213S1100000_37(uuid, this, 5));
    }
}
