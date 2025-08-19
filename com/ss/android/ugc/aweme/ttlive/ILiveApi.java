package com.ss.android.ugc.aweme.ttlive;

import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkSource;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.RequestPriority;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* loaded from: classes35.dex */
public interface ILiveApi {
    @Streaming
    @GET
    Call<TypedInput> downloadFile(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @HeaderMap Map<String, String> map, @ExtraInfo Object obj);

    @GET
    Call<TypedInput> get(@Url String str, @HeaderMap Map<String, String> map);

    @GET
    Call<TypedInput> get(@Url String str, @HeaderMap Map<String, String> map, @AddCommonParam Boolean bool);

    @GET
    Call<TypedInput> get(@Url String str, @HeaderMap Map<String, String> map, @ExtraInfo Object obj);

    @RequestPriority(4)
    @GET
    Call<TypedInput> getHighestPriority(@Url String str, @HeaderMap Map<String, String> map, @ExtraInfo Object obj);

    @POST
    Call<TypedInput> post(@Url String str, @Body TypedByteArray typedByteArray, @HeaderMap Map<String, String> map);

    @POST
    Call<TypedInput> post(@Url String str, @Body TypedByteArray typedByteArray, @HeaderMap Map<String, String> map, @AddCommonParam Boolean bool);

    @POST
    Call<TypedInput> post(@Url String str, @Body TypedByteArray typedByteArray, @HeaderMap Map<String, String> map, @ExtraInfo Object obj);

    @RequestPriority(4)
    @POST
    Call<TypedInput> postHighestPriority(@Url String str, @Body TypedByteArray typedByteArray, @HeaderMap Map<String, String> map, @ExtraInfo Object obj);

    @POST
    Call<TypedInput> postMultiPart(@MaxLength int i, @Url String str, @HeaderMap Map<String, String> map, @Body TypedOutput typedOutput);

    @Streaming
    @GET
    Call<NetXChunkSource> xchunk(@Url String str, @HeaderMap Map<String, String> map);
}
