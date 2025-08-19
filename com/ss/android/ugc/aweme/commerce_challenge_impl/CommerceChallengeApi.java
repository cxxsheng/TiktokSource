package com.ss.android.ugc.aweme.commerce_challenge_impl;

import X.C19779812Kj;
import X.C944330aZY;
import X.InterfaceC1572150quA;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public final class CommerceChallengeApi {
    public static final CommerceChallengeInfoApi LIZ;

    public interface CommerceChallengeInfoApi {
        @GET("/aweme/v1/commerce/challenge/query")
        ListenableFuture<C944330aZY> queryHashtagNameById(@Query("ch_id") String str);
    }

    static {
        CommerceChallengeInfoApi commerceChallengeInfoApi;
        InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
        if (interfaceC1572150quALIZ != null) {
            commerceChallengeInfoApi = (CommerceChallengeInfoApi) interfaceC1572150quALIZ.LIZ(CommerceChallengeInfoApi.class);
        } else {
            commerceChallengeInfoApi = null;
        }
        LIZ = commerceChallengeInfoApi;
    }

    public static ListenableFuture LIZ(String chId) {
        Intrinsics.checkNotNullParameter(chId, "chId");
        CommerceChallengeInfoApi commerceChallengeInfoApi = LIZ;
        if (commerceChallengeInfoApi != null) {
            return commerceChallengeInfoApi.queryHashtagNameById(chId);
        }
        return null;
    }
}
