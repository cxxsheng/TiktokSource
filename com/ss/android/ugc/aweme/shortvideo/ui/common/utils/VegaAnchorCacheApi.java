package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C2132108Gu;
import X.C505640JlX;
import X.C505650JlY;
import X.C505710Jle;
import X.C505720Jlf;
import X.C505730Jlg;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import io.reactivex.Observable;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* loaded from: classes5.dex */
public interface VegaAnchorCacheApi {
    @Headers({"Content-Type:application/json;charset=utf-8"})
    @POST
    Observable<C505650JlY> getDreaminaShareIdInfo(@Url String str, @Body C505730Jlg c505730Jlg);

    @Headers({"Content-Type:application/json;charset=utf-8"})
    @POST
    Observable<C505640JlX> getLvShareIdInfo(@Url String str, @Body C505720Jlf c505720Jlf);

    @Headers({"Content-Type:application/json;charset=utf-8"})
    @POST
    Observable<C2132108Gu> getXTShareIdInfo(@Url String str, @Body C505710Jle c505710Jle);
}
