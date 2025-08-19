package com.ss.android.ugc.aweme.location;

import X.C1A0B;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.List;

/* loaded from: classes41.dex */
public final class ByteLocationTtnetHttpClientImpl implements C1A0B {

    /* loaded from: classes53.dex */
    public interface ByteLocationTTNetApi {
        @GET
        Call<TypedInput> doGet(@Url String str, @MaxLength int i, @HeaderList List<Header> list);

        @POST
        Call<TypedInput> doPost(@Url String str, @MaxLength int i, @Body TypedOutput typedOutput, @HeaderList List<Header> list);

        @POST
        Call<String> doPostJson(@Url String str, @MaxLength int i, @Body TypedOutput typedOutput, @HeaderList List<Header> list);
    }

    static {
        new Object() { // from class: X.1A0h
        };
    }
}
