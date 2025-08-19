package com.ss.android.ugc.aweme.gecko;

import X.C619602Nb;
import X.InterfaceC1560550qbS;
import android.util.Pair;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.net.Response;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.constants.CommonConstants;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class GeckoXNetImpl implements InterfaceC1560550qbS {
    public GeckoXNetApi LIZ;

    /* loaded from: classes35.dex */
    public interface GeckoXNetApi {
        @GET
        Call<String> doGet(@Url String str);

        @FormUrlEncoded
        @POST
        Call<String> doPost(@Url String str, @FieldMap Map<String, String> map);

        @GET
        @Streaming
        Call<TypedInput> downloadFile(@Url String str, @HeaderMap Map<String, String> map);

        @POST
        Call<String> postBody(@Url String str, @Body TypedOutput typedOutput, @HeaderMap Map<String, String> map);
    }

    public final Map<String, String> LIZIZ(List<Header> list) {
        HashMap map = new HashMap();
        if (!C619602Nb.LIZ(list)) {
            for (Header header : list) {
                map.put(header.getName(), header.getValue());
            }
        }
        return map;
    }

    @Override // com.bytedance.geckox.net.INetWork
    public final Response doGet(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.LIZ == null) {
            this.LIZ = (GeckoXNetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).needCommonParams(true).build().create(GeckoXNetApi.class);
        }
        SsResponse<String> ssResponseExecute = this.LIZ.doGet(url).execute();
        return new Response(LIZIZ(ssResponseExecute.headers()), ssResponseExecute.body(), ssResponseExecute.code(), ssResponseExecute.raw().getReason());
    }

    @Override // com.bytedance.geckox.net.INetWork
    public final Response doPost(String str, String str2) {
        return doPost(str, str2, null);
    }

    @Override // com.bytedance.geckox.net.INetWork
    public final Response doPost(String url, List<Pair<String, String>> list) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.LIZ == null) {
            this.LIZ = (GeckoXNetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).needCommonParams(true).build().create(GeckoXNetApi.class);
        }
        HashMap map = new HashMap();
        if (!C619602Nb.LIZ(list)) {
            for (Pair<String, String> pair : list) {
                map.put(pair.first, pair.second);
            }
        }
        SsResponse<String> ssResponseExecute = this.LIZ.doPost(url, map).execute();
        return new Response(LIZIZ(ssResponseExecute.headers()), ssResponseExecute.body(), ssResponseExecute.code(), ssResponseExecute.raw().getReason());
    }

    @Override // com.bytedance.geckox.net.INetWork
    public final void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws Throwable {
        LIZ(str, j, bufferOutputStream, null);
    }

    @Override // X.InterfaceC1560550qbS
    public final Response doPost(String url, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.LIZ == null) {
            this.LIZ = (GeckoXNetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).needCommonParams(true).build().create(GeckoXNetApi.class);
        }
        TypedByteArray typedByteArray = new TypedByteArray("application/json", str.getBytes(Charset.forName("UTF-8")), new String[0]);
        if (map == null) {
            map = new HashMap<>();
        }
        SsResponse<String> ssResponseExecute = this.LIZ.postBody(url, typedByteArray, map).execute();
        return new Response(LIZIZ(ssResponseExecute.headers()), ssResponseExecute.body(), ssResponseExecute.code(), ssResponseExecute.raw().getReason());
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac A[Catch: all -> 0x00ea, TryCatch #5 {all -> 0x00ea, blocks: (B:45:0x00a3, B:47:0x00ac, B:49:0x00b0, B:52:0x00c8, B:53:0x00e9, B:50:0x00bc), top: B:65:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bc A[Catch: all -> 0x00ea, TryCatch #5 {all -> 0x00ea, blocks: (B:45:0x00a3, B:47:0x00ac, B:49:0x00b0, B:52:0x00c8, B:53:0x00e9, B:50:0x00bc), top: B:65:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC1560550qbS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r19, long r20, com.bytedance.geckox.buffer.stream.BufferOutputStream r22, java.util.Map<java.lang.String, java.lang.String> r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.gecko.GeckoXNetImpl.LIZ(java.lang.String, long, com.bytedance.geckox.buffer.stream.BufferOutputStream, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.geckox.buffer.stream.BufferOutputStream r7, java.lang.String r8, long r9, int r11, com.bytedance.ttnet.http.HttpRequestInfo r12) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.gecko.GeckoXNetImpl.LIZJ(com.bytedance.geckox.buffer.stream.BufferOutputStream, java.lang.String, long, int, com.bytedance.ttnet.http.HttpRequestInfo):void");
    }
}
