package com.ss.android.ugc.aweme.xigua.lvideopay;

import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes.dex */
public interface IXiGuaZLinkApi {
    @GET
    Observable<Void> sendAcq(@Url String str);
}
