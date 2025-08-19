package com.ss.android.socialbase.ttnet;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HEAD;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.List;

/* loaded from: classes3.dex */
public interface IDownloadApi {
    @GET
    @Streaming
    Call<TypedInput> get(@AddCommonParam boolean z, @Url String str, @HeaderList List<Header> list, @ExtraInfo Object obj);

    @HEAD
    @Streaming
    Call<Void> head(@AddCommonParam boolean z, @Url String str, @HeaderList List<Header> list, @ExtraInfo Object obj);
}
