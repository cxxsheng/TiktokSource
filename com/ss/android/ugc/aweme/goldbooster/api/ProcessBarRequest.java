package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1133650fUu;
import X.C1139710feg;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Url;
import com.ss.android.ugc.aweme.model.SearchCoinResponse;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface ProcessBarRequest {
    @GET
    Observable<C1139710feg<C1133650fUu>> processBar(@Url String str, @Header("x-tt-request-tag") String str2);

    @GET
    Observable<C1139710feg<SearchCoinResponse>> processBarNewOptApi(@Url String str);
}
