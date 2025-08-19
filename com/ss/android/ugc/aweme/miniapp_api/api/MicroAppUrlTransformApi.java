package com.ss.android.ugc.aweme.miniapp_api.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public interface MicroAppUrlTransformApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    @Headers({"Content-Type: application/json"})
    @GET("/api/apps/v1/url/decode_ticket")
    ListenableFuture<MiniAppSchemaTicketDecodeResponse> decodeTicket(@Query("ticket") String str);

    @Headers({"Content-Type: application/json"})
    @POST("/api/apps/query_url_bind/")
    ListenableFuture<MicroAppUrlTransformResponse> getSchemaFromUrl(@Body UrlQueryBody urlQueryBody);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final MicroAppUrlTransformApi create() {
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(true).createBuilder("https://ma.zijieapi.com").build().create(MicroAppUrlTransformApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (MicroAppUrlTransformApi) objCreate;
        }
    }
}
