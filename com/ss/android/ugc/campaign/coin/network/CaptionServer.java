package com.ss.android.ugc.campaign.coin.network;

import X.C961960b1z;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class CaptionServer {
    public static final CaptionApi LIZ;

    public interface CaptionApi {
        @POST("/luckycat/activity/i/api/vpitaya24/pitaya24_blessredpack/gcall/get_guide_data/")
        ListenableFuture<C961960b1z> getBlessingsCaptionInfo(@Body Map<String, Integer> map);

        @POST("/luckycat/activity/i/api/vpitaya24/pitaya24_dailycash/gcall/get_guide_data/")
        ListenableFuture<C961960b1z> getCaptionInfo(@Body Map<String, Integer> map);
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://polaris5-normal-hl.zijieapi.com").build().create(CaptionApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (CaptionApi) objCreate;
    }
}
