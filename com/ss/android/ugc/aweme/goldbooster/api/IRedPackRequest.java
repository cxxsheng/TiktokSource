package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1139710feg;
import X.C824140WEn;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes14.dex */
public interface IRedPackRequest {
    @POST
    Observable<C1139710feg<C824140WEn>> getRedPack(@Url String str, @QueryMap Map<String, String> map);
}
