package com.ss.android.ugc.aweme.poisearchsdk;

import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* loaded from: classes3.dex */
public final class PoiSearchSdkNetworkClient {
    public static Api LIZ;

    public interface Api {
        @POST
        ListenableFuture<String> doPost(@Url String str, @Body TypedOutput typedOutput, @HeaderList List<Header> list);
    }
}
