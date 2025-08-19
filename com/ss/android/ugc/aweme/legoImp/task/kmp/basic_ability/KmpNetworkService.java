package com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.List;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes21.dex */
public interface KmpNetworkService {
    @GET
    Call<TypedInput> get(@Url String str, @QueryMap Map<String, String> map, @HeaderList List<Header> list, @HeaderMap Map<String, String> map2, @AddCommonParam boolean z, @ExtraInfo Object obj);

    @POST
    Call<TypedInput> post(@Url String str, @QueryMap Map<String, String> map, @HeaderList List<Header> list, @HeaderMap Map<String, String> map2, @Body TypedOutput typedOutput, @AddCommonParam boolean z, @ExtraInfo Object obj);
}
