package com.ss.android.ugc.aweme.im.business.chat.feature.aistream;

import X.C1501080p3X;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.mime.TypedInput;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;

/* loaded from: classes26.dex */
public interface SSEApi {
    public static final C1501080p3X LIZ = C1501080p3X.LIZ;

    @GET("{path}")
    @Priority(3)
    @Streaming
    Observable<TypedInput> fetchGeneralStream(@Path(encoded = true, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @QueryMap(encoded = true) Map<String, String> map, @HeaderMap Map<String, String> map2);
}
