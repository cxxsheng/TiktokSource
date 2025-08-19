package com.ss.android.ugc.aweme.hotspot.share.longimage.api;

import X.C20709215u3;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;

/* loaded from: classes38.dex */
public interface LongImageApi {
    public static final C20709215u3 LIZ = C20709215u3.LIZ;

    @GET
    Observable<String> getLongImageShareInfo(@Url String str, @QueryMap(encode = true) Map<String, String> map);
}
