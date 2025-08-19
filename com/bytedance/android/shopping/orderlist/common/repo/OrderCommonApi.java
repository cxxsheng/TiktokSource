package com.bytedance.android.shopping.orderlist.common.repo;

import X.C359590DwY;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.ec.model.OrderListGetSchemaResponse;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes53.dex */
public interface OrderCommonApi {
    public static final C359590DwY LIZ = C359590DwY.LIZ;

    @GET("order/getOrderListSchema")
    Observable<OrderListGetSchemaResponse> getOrderListSchema(@QueryMap Map<String, String> map);

    @POST("order/yata/orderListQuery")
    Observable<SsResponse<String>> getQuery(@Body OrderCommonYataRequest orderCommonYataRequest);

    @POST("/order/yata/orderListQueryStream")
    @Streaming
    Observable<ChunkDataStream<DownLinkDataResponse>> getQueryForChunk(@Body OrderCommonYataRequest orderCommonYataRequest);
}
