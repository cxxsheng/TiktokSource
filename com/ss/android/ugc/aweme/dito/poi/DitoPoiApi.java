package com.ss.android.ugc.aweme.dito.poi;

import X.C0JY6;
import X.InterfaceC1908500zef;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.Path;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import retrofit2.http.Streaming;

/* loaded from: classes32.dex */
public final class DitoPoiApi implements InterfaceC1908500zef {
    public static final /* synthetic */ int LIZ = 0;

    public interface DitoPoiRequestApi {
        @Headers({"Dito-Use-Chunk:1"})
        @Streaming
        @GET("{path}")
        Observable<SsResponse<C0JY6>> getDitoChunkData(@Path(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @QueryMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

        @Headers({"Dito-Use-Chunk:1"})
        @Streaming
        @GET("{path}")
        Observable<SsResponse<C0JY6>> getDitoChunkDataNoPathEncode(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @QueryMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

        @Headers({"Dito-Use-Chunk:1"})
        @Streaming
        @GET("{path}")
        Observable<SsResponse<C0JY6>> getDitoChunkDataPrefetchPrePage(@Path(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @QueryMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

        @Headers({"Dito-Use-Chunk:1"})
        @Streaming
        @GET("{path}")
        Observable<SsResponse<C0JY6>> getDitoChunkDataPrefetchPrePageNoPathEncode(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @QueryMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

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

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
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

    static {
    }
}
