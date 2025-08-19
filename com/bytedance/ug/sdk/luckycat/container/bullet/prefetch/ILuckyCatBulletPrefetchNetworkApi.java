package com.bytedance.ug.sdk.luckycat.container.bullet.prefetch;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface ILuckyCatBulletPrefetchNetworkApi {
    @GET
    Call<String> get(@Url String str, @AddCommonParam boolean z, @HeaderList List<Header> list, @QueryMap Map<String, String> map, @ExtraInfo Object obj);

    @POST
    Call<String> post(@Url String str, @AddCommonParam boolean z, @HeaderList List<Header> list, @Body TypedByteArray typedByteArray, @ExtraInfo Object obj);

    @FormUrlEncoded
    @POST
    Call<String> post(@Url String str, @AddCommonParam boolean z, @HeaderList List<Header> list, @FieldMap Map<String, String> map, @ExtraInfo Object obj);
}
