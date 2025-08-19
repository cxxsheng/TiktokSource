package com.ss.android.ugc.aweme.collection.data;

import X.C411980Fyr;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes2.dex */
public final class CollectionRequestCombiner {
    public static String LIZ = "10";

    public interface CollectionCombineApi {
        public static final C411980Fyr LIZ = C411980Fyr.LIZ;

        @GET("tfe/api/request_combine/v1/")
        Observable<SsResponse<String>> request(@QueryMap Map<String, String> map);
    }
}
