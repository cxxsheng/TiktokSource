package com.ss.android.ugc.aweme.commercialize.rank.api;

import X.C19779812Kj;
import X.InterfaceC1572150quA;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes40.dex */
public final class DouplusEcpApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @GET("/aweme/ecp/douplus/item/check")
        ListenableFuture<AwemeAdStatus> getDouplusShopUrl(@Query("item_id") String str, @Query("from_source") int i, @Query("item_type") int i2);
    }

    static {
        RealApi realApi;
        InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
        if (interfaceC1572150quALIZ != null) {
            realApi = (RealApi) interfaceC1572150quALIZ.LIZ(RealApi.class);
        } else {
            realApi = null;
        }
        LIZ = realApi;
    }
}
