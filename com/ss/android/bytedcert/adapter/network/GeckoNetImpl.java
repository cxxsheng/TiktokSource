package com.ss.android.bytedcert.adapter.network;

import O.O;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import com.bytedance.geckox.utils.CloseableUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.cert.manager.constants.UrlConstant;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes21.dex */
public class GeckoNetImpl implements INetWork {
    public final GeckoNetApi LIZ;

    public interface GeckoNetApi {
        @GET
        Call<String> doGet(@Url String str);

        @FormUrlEncoded
        @POST
        Call<String> doPost(@Url String str, @FieldMap Map<String, String> map);

        @GET
        @Streaming
        Call<TypedInput> downloadFile(@Url String str, @HeaderList List<Header> list);

        @POST
        Call<String> postBody(@Url String str, @Body TypedOutput typedOutput);
    }

    public GeckoNetImpl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UrlConstant.getSCHEME());
        sb.append(UrlConstant.getGeckoHost());
        this.LIZ = (GeckoNetApi) RetrofitUtils.createSsService(StringBuilderCache.release(sb), GeckoNetApi.class);
    }

    public final Map<String, String> LIZIZ(List<Header> list) {
        HashMap map = new HashMap();
        if (!CollectionUtils.isEmpty(list)) {
            for (Header header : list) {
                map.put(header.getName(), header.getValue());
            }
        }
        return map;
    }

    @Override // com.bytedance.geckox.net.INetWork
    public Response doGet(String str) {
        SsResponse<String> ssResponseExecute = this.LIZ.doGet((String) UrlUtils.parseUrl(str, new LinkedHashMap()).second).execute();
        return new Response(LIZIZ(ssResponseExecute.headers()), ssResponseExecute.body(), ssResponseExecute.code(), ssResponseExecute.raw().getReason());
    }

    @Override // com.bytedance.geckox.net.INetWork
    public Response doPost(String str, List<Pair<String, String>> list) {
        HashMap map = new HashMap();
        if (!CollectionUtils.isEmpty(list)) {
            for (Pair<String, String> pair : list) {
                map.put(pair.first, pair.second);
            }
        }
        SsResponse<String> ssResponseExecute = this.LIZ.doPost(str, map).execute();
        return new Response(LIZIZ(ssResponseExecute.headers()), ssResponseExecute.body(), ssResponseExecute.code(), ssResponseExecute.raw().getReason());
    }

    @Override // com.bytedance.geckox.net.INetWork
    public Response doPost(String str, String str2) {
        SsResponse<String> ssResponseExecute = this.LIZ.postBody((String) UrlUtils.parseUrl(str, new LinkedHashMap()).second, new TypedByteArray("application/json", str2.getBytes(Charset.forName("UTF-8")), new String[0])).execute();
        return new Response(LIZIZ(ssResponseExecute.headers()), ssResponseExecute.body(), ssResponseExecute.code(), ssResponseExecute.raw().getReason());
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0068: MOVE (r1 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:50659432), block:B:23:0x0068 */
    @Override // com.bytedance.geckox.net.INetWork
    public void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws Throwable {
        Closeable closeable;
        int iCode;
        BufferedInputStream bufferedInputStream;
        Closeable closeable2 = null;
        int i = 0;
        try {
        } catch (Throwable th) {
            th = th;
            closeable2 = closeable;
        }
        try {
            try {
                SsResponse<TypedInput> ssResponseExecute = this.LIZ.downloadFile(str, null).execute();
                iCode = ssResponseExecute.code();
                try {
                    bufferedInputStream = new BufferedInputStream(ssResponseExecute.body().in());
                } catch (Exception e) {
                    e = e;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i2 = bufferedInputStream.read(bArr, 0, 2048);
                    if (i2 != -1) {
                        bufferOutputStream.write(bArr, 0, i2);
                    } else {
                        CloseableUtils.close(bufferedInputStream);
                        return;
                    }
                }
            } catch (Exception e3) {
                e = e3;
                i = iCode;
                CatcherTrace.reportThrowable(e, "c.s.a.bytedcert.ada.n.GeckoNetImpl", "dowfi", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                throw new RuntimeException(O.C("downloadFile failed, code: ", Integer.valueOf(i), ", url:", str, ", caused by:", e.getMessage()), e);
            }
        } catch (Throwable th2) {
            th = th2;
            CloseableUtils.close(closeable2);
            throw th;
        }
    }
}
