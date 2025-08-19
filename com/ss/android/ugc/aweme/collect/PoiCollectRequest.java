package com.ss.android.ugc.aweme.collect;

import X.C1908460zeb;
import X.C1908480zed;
import X.C1914680zod;
import X.InterfaceC1908500zef;
import Y.AConsumerS124S0100000_37;
import Y.AFunctionS469S0100000_37;
import Y.AOSubscribeS771S0100000_23;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.newdetail.plugin.BooleanDeserializer;
import com.ss.android.ugc.aweme.newdetail.plugin.IntegerDeserializer;
import io.reactivex.Observable;
import io.reactivex.plugins.RxJavaPlugins;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes32.dex */
public final class PoiCollectRequest implements InterfaceC1908500zef {
    public final DitoViewModel LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final Gson LIZLLL;

    public interface DitoMPoiRequestApi {
        public static final C1908460zeb LIZ = C1908460zeb.LIZ;

        @GET("/aweme/v1/poi_api/poi_collect/list/")
        Observable<SsResponse<DitoResponse>> getDitoData(@Query(Scene.SCENE_SERVICE) String str, @Query("location_permission") int i, @Query("params") String str2, @Query("dito_params") String str3, @Query("lade") String str4, @Query("lode") String str5);
    }

    public static final class DitoResponse extends BaseResponse implements Serializable {

        @SerializedName("dito_data")
        public final Map<?, ?> ditoPage;

        @SerializedName("total_cost")
        public final int totalCost;

        public final DitoResponse copy(Map<?, ?> map, int i) {
            return new DitoResponse(map, i);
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
            Map<?, ?> map = this.ditoPage;
            return ((map == null ? 0 : map.hashCode()) * 31) + this.totalCost;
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

        public final Map<?, ?> getDitoPage() {
            return this.ditoPage;
        }

        public final int getTotalCost() {
            return this.totalCost;
        }

        public DitoResponse() {
            this(null, 0);
        }

        public DitoResponse(Map<?, ?> map, int i) {
            this.ditoPage = map;
            this.totalCost = i;
        }
    }

    @Override // X.InterfaceC1908500zef
    public final Observable<C1914680zod> LIZ(C1908480zed requestData) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        if (RxJavaPlugins.LIZIZ() == null) {
            RxJavaPlugins.LIZLLL(new AConsumerS124S0100000_37((Function1) AFLambdaS383S0000000_25.get$arr$(280), 31));
        }
        Observable<C1914680zod> observableFlatMap = Observable.create(new AOSubscribeS771S0100000_23(this, 1)).flatMap(new AFunctionS469S0100000_37((Function1) new ALambdaS510S0200000_37(this, requestData, 55), 6));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public PoiCollectRequest(DitoViewModel ditoViewModel, String requestUUID) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(requestUUID, "requestUUID");
        this.LIZ = ditoViewModel;
        this.LIZIZ = requestUUID;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 289));
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDeserializer());
        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanDeserializer());
        this.LIZLLL = gsonBuilder.create();
    }
}
