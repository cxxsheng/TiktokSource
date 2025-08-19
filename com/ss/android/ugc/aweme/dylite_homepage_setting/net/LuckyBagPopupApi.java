package com.ss.android.ugc.aweme.dylite_homepage_setting.net;

import X.C943400aY3;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface LuckyBagPopupApi {
    @GET
    Observable<C943400aY3> doGet(@Url String str, @Query("lucky_bag_loc") String str2, @Header("x-tt-request-tag") String str3);
}
