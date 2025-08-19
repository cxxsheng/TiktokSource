package com.ss.android.ugc.aweme.app.download.config;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.List;

/* loaded from: classes53.dex */
public interface IDownloadApi {
    @GET
    @Streaming
    Call<TypedInput> get(@Url String str, @HeaderList List<Header> list);
}
