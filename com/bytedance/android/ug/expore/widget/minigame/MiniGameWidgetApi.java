package com.bytedance.android.ug.expore.widget.minigame;

import X.C425901eQ;
import X.C529310Kic;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes5.dex */
public interface MiniGameWidgetApi {
    @POST("/mgplatform/api/promotion/get_info")
    Observable<GetPromotionInfoResp> getPromotionInfo(@Body C425901eQ c425901eQ);

    @POST("/mgplatform/api/tool/common_kv_storage")
    Observable<CommonKVStorageResp> remoteKVStorage(@Body C529310Kic c529310Kic);
}
