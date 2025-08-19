package com.ss.android.ugc.aweme.hamlet.impl.net.unity;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.DELETE;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.PUT;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes21.dex */
public interface HamletUnityRetrofitApi {
    @DELETE("{sub_path}")
    Call<String> doDelete(@Path(encode = false, value = "sub_path") String str, @HeaderList List<Header> list, @Body TypedOutput typedOutput);

    @GET("{sub_path}")
    Call<String> doGet(@Path(encode = false, value = "sub_path") String str, @QueryMap(encode = true) Map<String, Object> map, @HeaderList List<Header> list, @ExtraInfo Object obj);

    @POST("{sub_path}")
    Call<String> doPost(@Path(encode = false, value = "sub_path") String str, @HeaderList List<Header> list, @Body TypedOutput typedOutput);

    @PUT("{sub_path}")
    Call<String> doPut(@Path(encode = false, value = "sub_path") String str, @HeaderList List<Header> list, @Body TypedOutput typedOutput);

    @GET
    @Streaming
    Call<TypedInput> download(@Url String str, @HeaderList List<Header> list);

    @POST("{sub_path}")
    Call<TypedInput> download(@Path(encode = false, value = "sub_path") String str, @HeaderList List<Header> list, @Body TypedOutput typedOutput);

    @Multipart
    @POST("{sub_path}")
    Call<String> uploadFile(@Path(encode = false, value = "sub_path") String str, @HeaderList List<Header> list, @Part MultipartBody.Part part);

    @Multipart
    @POST("{sub_path}")
    Call<String> uploadFile(@Path(encode = false, value = "sub_path") String str, @HeaderList List<Header> list, @Part MultipartBody.Part part, @Part("file_desc") RequestBody requestBody);
}
