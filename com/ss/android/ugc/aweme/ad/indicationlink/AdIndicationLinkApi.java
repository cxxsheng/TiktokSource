package com.ss.android.ugc.aweme.ad.indicationlink;

import X.C2038807rz;
import com.bytedance.retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* loaded from: classes45.dex */
public final class AdIndicationLinkApi {
    public static final /* synthetic */ int LIZ = 0;

    public interface RealApi {
        @GET
        Call<C2038807rz> requestTrackData(@Url String str);
    }
}
