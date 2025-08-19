package com.ss.android.ugc.aweme.account.network.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface IAccountNetworkApi {
    @GET
    Call<String> getResponse(@Url String str, @MaxLength int i, @HeaderList List<Header> list, @ExtraInfo Object obj);

    @FormUrlEncoded
    @POST
    Call<String> getResponse(@Url String str, @FieldMap Map<String, String> map, @MaxLength int i, @HeaderList List<Header> list, @ExtraInfo Object obj);
}
