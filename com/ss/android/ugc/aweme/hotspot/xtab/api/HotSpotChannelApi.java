package com.ss.android.ugc.aweme.hotspot.xtab.api;

import X.C2202051B0e;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes42.dex */
public interface HotSpotChannelApi {
    public static final C2202051B0e LIZ = C2202051B0e.LIZ;

    @GET
    Observable<String> fetch(@Url String str, @QueryMap(encode = true) Map<String, String> map);
}
