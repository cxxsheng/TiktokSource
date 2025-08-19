package com.ss.android.ugc.aweme.bullet.network;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface IBulletNetworkApi {
    @FormUrlEncoded
    @POST
    Call<String> doPost(@Url String str, @FieldMap Map<String, String> map, @HeaderList List<Header> list);
}
