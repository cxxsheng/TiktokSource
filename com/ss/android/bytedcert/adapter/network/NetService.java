package com.ss.android.bytedcert.adapter.network;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.PartMap;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.mime.TypedString;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface NetService {
    @GET
    Call<String> doGet(@AddCommonParam boolean z, @Url String str, @QueryMap Map<String, String> map, @HeaderList List<Header> list, @ExtraInfo Object obj);

    @FormUrlEncoded
    @POST
    Call<String> doPost(@AddCommonParam boolean z, @Url String str, @HeaderList List<Header> list, @FieldMap Map<String, String> map, @ExtraInfo Object obj);

    @POST
    Call<String> postBody(@AddCommonParam boolean z, @Url String str, @HeaderList List<Header> list, @Body TypedString typedString, @ExtraInfo Object obj);

    @Multipart
    @POST
    Call<String> postMultiPart(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap Map<String, String> map, @PartMap Map<String, TypedOutput> map2, @HeaderList List<Header> list);
}
