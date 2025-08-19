package com.ss.android.ugc.aweme.teen.base.utils;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.Map;

/* loaded from: classes20.dex */
public final class TeenShareCacheManager {
    public static final /* synthetic */ int LIZ = 0;

    public interface DownloadNetApi {
        @GET
        @Streaming
        Call<TypedInput> downloadFile(@Url String str, @HeaderMap Map<String, String> map);
    }
}
