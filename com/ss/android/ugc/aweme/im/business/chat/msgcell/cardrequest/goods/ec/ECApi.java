package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.ec;

import com.ss.android.ugc.aweme.im.service.Cacheable;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface ECApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ECApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(372));
    }

    @Cacheable(cacheTime = 86400)
    @GET("/social/im/socialInfo")
    Observable<ShareAwemeCommerceInfoResponse> getAwemeCommerceInfo(@Query("product_ids") String str, @Query("ecom_scene_id") String str2, @Query("share_type") int i, @Query("product_channel_info_map") String str3);
}
