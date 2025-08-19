package com.bytedance.locallife.poi.dito.container.api;

import X.C1908330zeO;
import X.InterfaceC1908400zeV;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.model.response.BaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS33S1110000_37;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* loaded from: classes32.dex */
public final class DitoContainerApi implements InterfaceC1908400zeV {
    public final DitoViewModel LIZ;
    public final Lazy LIZIZ;

    public interface DitoContainerApiRequest {
        public static final C1908330zeO LIZ = C1908330zeO.LIZ;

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

        @Override // com.bytedance.locallife.model.response.BaseResponse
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e4  */
    @Override // X.InterfaceC1908400zeV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<X.C1914690zoe> LIZIZ(X.C1908380zeT r6) {
        /*
            r5 = this;
            java.lang.String r0 = "requestData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.String r1 = r6.LIZ
            java.lang.String r0 = "scene"
            r4.put(r0, r1)
            X.15MI r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJIIZI()
            if (r0 == 0) goto Le4
            boolean r1 = r0.LJFF()
            r0 = 1
            if (r1 != r0) goto Le4
        L1e:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "location_permission"
            r4.put(r0, r1)
            java.lang.String r0 = r6.LJFF
            java.lang.String r3 = "service_type"
            r4.put(r3, r0)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r6.LIZIZ
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMap(r1)
            r2 = 0
            if (r0 == 0) goto L44
            if (r1 == 0) goto L44
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r1)
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            if (r1 != 0) goto L46
        L44:
            java.lang.String r1 = ""
        L46:
            java.lang.String r0 = "params"
            r4.put(r0, r1)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r6.LIZJ
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMap(r1)
            if (r0 == 0) goto L60
            if (r1 == 0) goto L60
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r1)
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            if (r1 != 0) goto L73
        L60:
            org.json.JSONObject r1 = new org.json.JSONObject
            java.lang.String r0 = r6.LJFF
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r1.<init>(r0)
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)
        L73:
            java.lang.String r0 = "(requestData.ditoParams ….serviceType)).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "dito_params"
            r4.put(r0, r1)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r6.LIZIZ
            java.lang.String r1 = "dito_retry"
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L8a
            r4.put(r1, r0)
        L8a:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r6.LIZLLL
            java.lang.String r0 = "request_path"
            java.lang.Object r3 = r1.get(r0)
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto Le2
            java.lang.String r3 = (java.lang.String) r3
        L98:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto Lcb
            kotlin.Lazy r0 = r5.LIZIZ
            java.lang.Object r1 = r0.getValue()
            com.bytedance.locallife.poi.dito.container.api.DitoContainerApi$DitoContainerApiRequest r1 = (com.bytedance.locallife.poi.dito.container.api.DitoContainerApi.DitoContainerApiRequest) r1
            if (r1 == 0) goto Lbb
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            io.reactivex.Observable r1 = r1.getDitoDataDefault(r4, r0)
        Lb1:
            if (r1 == 0) goto Lbb
            X.0zVb<T, R> r0 = new io.reactivex.functions.Function() { // from class: X.0zVb
                static {
                    /*
                        X.0zVb r0 = new X.0zVb
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0zVb<T, R>) X.0zVb.a X.0zVb
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1902880zVb.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1902880zVb.<init>():void");
                }

                @Override // io.reactivex.functions.Function
                public final java.lang.Object apply(java.lang.Object r6) {
                    /*
                        r5 = this;
                        com.bytedance.retrofit2.SsResponse r6 = (com.bytedance.retrofit2.SsResponse) r6
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.lang.Object r4 = r6.body()
                        com.bytedance.locallife.model.response.BaseResponse r4 = (com.bytedance.locallife.model.response.BaseResponse) r4
                        java.lang.Object r0 = r6.body()
                        com.bytedance.locallife.poi.dito.container.api.DitoContainerApi$DitoResponse r0 = (com.bytedance.locallife.poi.dito.container.api.DitoContainerApi.DitoResponse) r0
                        java.lang.Object r3 = r0.getDitoPage()
                        boolean r0 = r3 instanceof java.lang.String
                        if (r0 == 0) goto L4b
                        com.google.gson.Gson r1 = X.C02A8.LIZIZ()
                        java.lang.String r3 = (java.lang.String) r3
                        java.lang.Class<com.bytedance.locallife.dito.data.DitoPage> r0 = com.bytedance.locallife.dito.data.DitoPage.class
                        java.lang.Object r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r3, r0)
                        com.bytedance.locallife.dito.data.DitoPage r3 = (com.bytedance.locallife.dito.data.DitoPage) r3
                    L29:
                        if (r3 == 0) goto L46
                        com.bytedance.locallife.dito.data.DitoPageInfo r0 = r3.getPageInfo()
                        if (r0 == 0) goto L46
                        java.util.Map r2 = r0.getData()
                        if (r2 == 0) goto L46
                        com.bytedance.locallife.model.response.BaseResponse$ServerTimeExtra r0 = r4.extra
                        if (r0 == 0) goto L3f
                        java.lang.String r1 = r0.logid
                        if (r1 != 0) goto L41
                    L3f:
                        java.lang.String r1 = ""
                    L41:
                        java.lang.String r0 = "extraLogId"
                        r2.put(r0, r1)
                    L46:
                        X.0zoe r0 = X.C1917460zt7.LIZ(r6, r3)
                        return r0
                    L4b:
                        boolean r0 = r3 instanceof java.util.Map
                        if (r0 == 0) goto L60
                        com.google.gson.Gson r2 = X.C02A8.LIZIZ()
                        java.lang.String r1 = X.C02A8.LIZJ(r3)
                        java.lang.Class<com.bytedance.locallife.dito.data.DitoPage> r0 = com.bytedance.locallife.dito.data.DitoPage.class
                        java.lang.Object r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r2, r1, r0)
                        com.bytedance.locallife.dito.data.DitoPage r3 = (com.bytedance.locallife.dito.data.DitoPage) r3
                        goto L29
                    L60:
                        r3 = 0
                        goto L46
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1902880zVb.apply(java.lang.Object):java.lang.Object");
                }
            }
            io.reactivex.Observable r1 = r1.map(r0)
            if (r1 != 0) goto Lca
        Lbb:
            X.0zoe r1 = new X.0zoe
            r0 = 6
            r1.<init>(r2, r2, r0)
            io.reactivex.Observable r1 = io.reactivex.Observable.just(r1)
            java.lang.String r0 = "just(DitoApiResponse(null))"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        Lca:
            return r1
        Lcb:
            kotlin.Lazy r0 = r5.LIZIZ
            java.lang.Object r1 = r0.getValue()
            com.bytedance.locallife.poi.dito.container.api.DitoContainerApi$DitoContainerApiRequest r1 = (com.bytedance.locallife.poi.dito.container.api.DitoContainerApi.DitoContainerApiRequest) r1
            if (r1 == 0) goto Lbb
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            io.reactivex.Observable r1 = r1.getDitoDataByUrl(r3, r4, r0)
            goto Lb1
        Le2:
            r3 = r2
            goto L98
        Le4:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.dito.container.api.DitoContainerApi.LIZIZ(X.0zeT):io.reactivex.Observable");
    }

    public DitoContainerApi(String uuid, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = ditoViewModel;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS33S1110000_37(uuid, false, this, 0));
    }
}
