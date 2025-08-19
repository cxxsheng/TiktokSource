package com.bytedance.android.monitorV2.settings;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import java.util.List;
import java.util.Map;

/* loaded from: classes53.dex */
public interface ISettingsApi {
    @FormUrlEncoded
    @POST
    Call<String> doPost(@Url String str, @HeaderList List<Header> list, @FieldMap Map<String, String> map);
}
