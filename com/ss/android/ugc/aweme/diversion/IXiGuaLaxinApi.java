package com.ss.android.ugc.aweme.diversion;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* loaded from: classes2.dex */
public interface IXiGuaLaxinApi {
    @GET
    Observable<Void> sendAcq(@Url String str);
}
