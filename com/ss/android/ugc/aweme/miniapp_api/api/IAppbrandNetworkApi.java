package com.ss.android.ugc.aweme.miniapp_api.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HEAD;
import com.bytedance.retrofit2.http.HTTP;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.OPTIONS;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.PUT;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public interface IAppbrandNetworkApi {
    @HTTP(hasBody = true, method = "DELETE")
    @Streaming
    Call<TypedInput> delete(@MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @Body TypedOutput typedOutput, @HeaderList List<Header> list, @ExtraInfo Object obj, @AddCommonParam boolean z);

    @GET
    @Streaming
    Call<TypedInput> getRaw(@MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @ExtraInfo Object obj, @AddCommonParam boolean z);

    @HEAD
    @Streaming
    Call<Void> head(@MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @ExtraInfo Object obj, @AddCommonParam boolean z);

    @OPTIONS
    @Streaming
    Call<TypedInput> options(@MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @Body TypedOutput typedOutput, @HeaderList List<Header> list, @ExtraInfo Object obj, @AddCommonParam boolean z);

    @POST
    @Streaming
    Call<TypedInput> post(@MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @Body TypedOutput typedOutput, @HeaderList List<Header> list, @ExtraInfo Object obj, @AddCommonParam boolean z);

    @POST
    Call<String> postBody(@MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @Body TypedOutput typedOutput, @HeaderList List<Header> list, @ExtraInfo Object obj, @AddCommonParam boolean z);

    @PUT
    @Streaming
    Call<TypedInput> put(@MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @Body TypedOutput typedOutput, @HeaderList List<Header> list, @ExtraInfo Object obj, @AddCommonParam boolean z);
}
