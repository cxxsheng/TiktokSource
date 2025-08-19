package com.ss.android.ugc.aweme.poi.ugc;

import X.C1016670cSE;
import X.C1016680cSF;
import X.C1016710cSI;
import X.C1903430zWU;
import X.C1908470zec;
import X.C1908480zed;
import X.C1914680zod;
import X.InterfaceC1908500zef;
import Y.AFunctionS469S0100000_37;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.monitor.network.PoiConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.poi.ugc.DitoUgcApi;
import io.reactivex.Observable;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes32.dex */
public final class DitoUgcApi implements InterfaceC1908500zef {
    public final Lazy LIZ;

    public interface DitoUgcRequestApi {
        public static final C1908470zec LIZ = C1908470zec.LIZ;

        @GET("/aweme/v1/life/rate/dito/feed/")
        Observable<SsResponse<DitoResponse>> getDitoData(@Query(Scene.SCENE_SERVICE) String str, @Query("location_permission") int i, @Query("params") String str2, @Query("dito_params") String str3);
    }

    public static final class DitoResponse extends BaseResponse implements Serializable {

        @SerializedName("dito_data")
        public final DitoPage ditoPage;

        @SerializedName("total_cost")
        public final int totalCost;

        public final DitoResponse copy(DitoPage ditoPage, int i) {
            return new DitoResponse(ditoPage, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DitoResponse)) {
                return false;
            }
            DitoResponse ditoResponse = (DitoResponse) obj;
            return Intrinsics.areEqual(this.ditoPage, ditoResponse.ditoPage) && this.totalCost == ditoResponse.totalCost;
        }

        public int hashCode() {
            DitoPage ditoPage = this.ditoPage;
            return ((ditoPage == null ? 0 : ditoPage.hashCode()) * 31) + this.totalCost;
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DitoResponse(ditoPage=");
            sb.append(this.ditoPage);
            sb.append(", totalCost=");
            sb.append(this.totalCost);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final DitoPage getDitoPage() {
            return this.ditoPage;
        }

        public final int getTotalCost() {
            return this.totalCost;
        }

        public DitoResponse() {
            this(null, 0);
        }

        public DitoResponse(DitoPage ditoPage, int i) {
            this.ditoPage = ditoPage;
            this.totalCost = i;
        }
    }

    @Override // X.InterfaceC1908500zef
    public final Observable<C1914680zod> LIZ(C1908480zed requestData) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        String str = requestData.LJFF;
        Map<String, Object> map = requestData.LIZJ;
        if (!(map instanceof Map) || map == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map))) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("service_type", str))));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        }
        Map<String, Object> map2 = requestData.LIZIZ;
        if (map2 != null) {
            map2.put("need_show_tags", Boolean.valueOf(Intrinsics.areEqual(str, "main")));
        }
        Map<String, Object> map3 = requestData.LIZIZ;
        if (!(map3 instanceof Map) || map3 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map3))) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
        }
        Observable map4 = ((DitoUgcRequestApi) this.LIZ.getValue()).getDitoData("poi_ugc_rate_list", SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).map(new AFunctionS469S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(92), 10));
        Intrinsics.checkNotNullExpressionValue(map4, "map(...)");
        return map4;
    }

    public DitoUgcApi(final String uuid, final boolean z) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new Function0<DitoUgcRequestApi>() { // from class: com.ss.android.ugc.aweme.poi.ugc.DitoUgcApi$ugcApi$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ DitoUgcApi.DitoUgcRequestApi invoke() {
                C1908470zec c1908470zec = DitoUgcApi.DitoUgcRequestApi.LIZ;
                String uuid2 = uuid;
                boolean z2 = z;
                c1908470zec.getClass();
                Intrinsics.checkNotNullParameter(uuid2, "uuid");
                RenamedLruCache<String, C1016670cSE> renamedLruCache = C1016680cSF.LIZ;
                String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
                C1016710cSI c1016710cSILIZ = C1016680cSF.LIZ(API_URL_PREFIX_SI, z2);
                c1016710cSILIZ.LIZ.addInterceptor(new C1903430zWU(uuid2));
                c1016710cSILIZ.LIZ.addInterceptor(new PoiConnectMonitorInterceptor());
                return (DitoUgcApi.DitoUgcRequestApi) c1016710cSILIZ.LIZIZ().LIZ(DitoUgcApi.DitoUgcRequestApi.class);
            }
        });
    }
}
