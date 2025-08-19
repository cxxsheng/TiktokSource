package com.ss.android.ugc.aweme.dito.container.api;

import X.C1020003s3;
import X.C1908370zeS;
import X.C1908480zed;
import X.C1914680zod;
import X.InterfaceC1908500zef;
import Y.AFunctionS469S0100000_37;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import io.reactivex.Observable;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS33S1110000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes32.dex */
public final class DitoContainerApi implements InterfaceC1908500zef {
    public final DitoViewModel LIZ;
    public final Lazy LIZIZ;

    public interface DitoContainerApiRequest {
        public static final C1908370zeS LIZ = C1908370zeS.LIZ;

        @GET
        Observable<SsResponse<DitoResponse>> getDitoDataByUrl(@Url String str, @QueryMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

        @GET("/aweme/v1/dito/")
        Observable<SsResponse<DitoResponse>> getDitoDataDefault(@QueryMap Map<String, Object> map, @HeaderMap Map<String, String> map2);
    }

    public static final class DitoResponse extends BaseResponse implements Serializable {

        @SerializedName("dito_data")
        public final Object ditoPage;

        public final DitoResponse copy(Object obj) {
            return new DitoResponse(obj);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DitoResponse) && Intrinsics.areEqual(this.ditoPage, ((DitoResponse) obj).ditoPage);
        }

        public int hashCode() {
            Object obj = this.ditoPage;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DitoResponse(ditoPage=");
            sb.append(this.ditoPage);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Object getDitoPage() {
            return this.ditoPage;
        }

        public DitoResponse() {
            this(null);
        }

        public DitoResponse(Object obj) {
            this.ditoPage = obj;
        }
    }

    @Override // X.InterfaceC1908500zef
    public final Observable<C1914680zod> LIZ(C1908480zed requestData) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        Observable<SsResponse<DitoResponse>> ditoDataByUrl;
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Scene.SCENE_SERVICE, requestData.LIZ);
        linkedHashMap.put("location_permission", Integer.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
        linkedHashMap.put("service_type", requestData.LJFF);
        Map<String, Object> map = requestData.LIZIZ;
        String str = null;
        if (!TypeIntrinsics.isMutableMap(map) || map == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map))) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        linkedHashMap.put("params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        Map<String, Object> map2 = requestData.LIZJ;
        if (!TypeIntrinsics.isMutableMap(map2) || map2 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map2))) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("service_type", requestData.LJFF))));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        }
        linkedHashMap.put("dito_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        Object obj = requestData.LIZIZ.get("dito_retry");
        if (obj != null) {
            linkedHashMap.put("dito_retry", obj);
        }
        Object obj2 = requestData.LIZLLL.get("request_path");
        if (obj2 instanceof String) {
            str = (String) obj2;
        }
        if (C1020003s3.LIZIZ(str)) {
            ditoDataByUrl = ((DitoContainerApiRequest) this.LIZIZ.getValue()).getDitoDataDefault(linkedHashMap, new LinkedHashMap());
        } else {
            DitoContainerApiRequest ditoContainerApiRequest = (DitoContainerApiRequest) this.LIZIZ.getValue();
            Intrinsics.checkNotNull(str);
            ditoDataByUrl = ditoContainerApiRequest.getDitoDataByUrl(str, linkedHashMap, new LinkedHashMap());
        }
        Observable map3 = ditoDataByUrl.map(new AFunctionS469S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(51), 8));
        Intrinsics.checkNotNullExpressionValue(map3, "map(...)");
        return map3;
    }

    public DitoContainerApi(String uuid, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = ditoViewModel;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS33S1110000_37(uuid, false, this, 1));
    }
}
