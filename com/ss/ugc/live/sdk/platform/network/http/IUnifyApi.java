package com.ss.ugc.live.sdk.platform.network.http;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface IUnifyApi {
    @GET
    Call<TypedInput> doGet(@Url String str, @HeaderList List<Header> list, @QueryMap Map<String, String> map);

    @GET
    Observable<SsResponse<TypedInput>> doGetAsync(@Url String str, @HeaderList List<Header> list, @QueryMap Map<String, String> map);

    @POST
    Call<TypedInput> doPost(@Url String str, @HeaderList List<Header> list, @QueryMap Map<String, String> map, @Body TypedOutput typedOutput);

    @POST
    Observable<SsResponse<TypedInput>> doPostAsync(@Url String str, @HeaderList List<Header> list, @QueryMap Map<String, String> map, @Body TypedOutput typedOutput);
}
