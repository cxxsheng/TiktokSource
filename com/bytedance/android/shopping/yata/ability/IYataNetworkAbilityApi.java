package com.bytedance.android.shopping.yata.ability;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;

/* loaded from: classes53.dex */
public interface IYataNetworkAbilityApi {
    @GET
    Call<String> get(@Url String str, @HeaderList List<Header> list, @QueryMap Map<String, Object> map, @MaxLength int i);

    @POST
    Call<String> post(@Url String str, @HeaderList List<Header> list, @Body RequestBody requestBody, @MaxLength int i);

    @POST
    Call<String> postTypedByteOutput(@Url String str, @HeaderList List<Header> list, @Body TypedOutput typedOutput, @MaxLength int i);
}
