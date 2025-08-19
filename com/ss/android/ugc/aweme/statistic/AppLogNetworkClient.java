package com.ss.android.ugc.aweme.statistic;

import android.net.Uri;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.constants.CommonConstants;
import com.ss.android.http.legacy.client.HttpResponseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* loaded from: classes3.dex */
public final class AppLogNetworkClient extends NetworkClient {
    public volatile AppLogGetApi LIZ;
    public volatile AppLogPostApi LIZIZ;

    public interface AppLogGetApi {
        @GET
        ListenableFuture<String> getResponse(@Url String str);

        @GET
        ListenableFuture<String> getResponse(@Url String str, @HeaderList List<Header> list);
    }

    public interface AppLogPostApi {
        @POST
        ListenableFuture<String> doPost(@Url String str, @Body TypedOutput typedOutput, @MaxLength int i, @HeaderList List<Header> list);

        @FormUrlEncoded
        @POST
        ListenableFuture<String> getResponse(@Url String str, @HeaderList List<Header> list, @FieldMap Map<String, String> map, @MaxLength int i);

        @FormUrlEncoded
        @POST
        ListenableFuture<String> getResponse(@Url String str, @FieldMap Map<String, String> map, @MaxLength int i);

        @POST
        Call<TypedInput> postDataStream(@MaxLength int i, @Url String str, @Body TypedOutput typedOutput, @HeaderList List<Header> list, @AddCommonParam boolean z);
    }

    public final AppLogPostApi LIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = (AppLogPostApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(AppLogNetworkInterceptor.a).build().create(AppLogPostApi.class);
        }
        return this.LIZIZ;
    }

    public static List<Header> LIZIZ(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new Header(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    public static Pair<String, String> LIZJ(String str) {
        Uri uri = Uri.parse(str);
        StringBuilder sb = new StringBuilder();
        String scheme = uri.getScheme();
        String host = uri.getHost();
        int port = uri.getPort();
        if (host != null) {
            if (scheme != null) {
                sb.append(scheme);
                sb.append("://");
            }
            sb.append(host);
            if (port > 0) {
                sb.append(':');
                sb.append(port);
            }
        }
        String string = sb.toString();
        String path = uri.getPath();
        String query = uri.getQuery();
        if (query != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(path);
            sb2.append("?");
            sb2.append(query);
            path = StringBuilderCache.release(sb2);
        }
        return new Pair<>(string, path);
    }

    @Override // com.bytedance.common.utility.NetworkClient
    public final String get(String str, Map<String, String> map, NetworkClient.ReqContext reqContext) throws CommonHttpException {
        if (str == null) {
            return null;
        }
        try {
            if (this.LIZ == null) {
                this.LIZ = (AppLogGetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(AppLogGetApi.class);
            }
            List<Header> listLIZIZ = LIZIZ(map);
            if (listLIZIZ != null && !((ArrayList) listLIZIZ).isEmpty()) {
                return this.LIZ.getResponse(str, listLIZIZ).get();
            }
            return this.LIZ.getResponse(str).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sta4.app4", "g", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            if (e.getCause() instanceof HttpResponseException) {
                throw new CommonHttpException(((HttpResponseException) e.getCause()).getStatusCode(), e.getMessage());
            }
            throw new CommonHttpException(0, e.getMessage());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sta4.app4", "g", "java/lang/Exception", ProfileManager.VERSION);
            throw new CommonHttpException(0, e2.getMessage());
        }
    }

    @Override // com.bytedance.common.utility.NetworkClient
    public final String post(String str, byte[] bArr, Map<String, String> map, NetworkClient.ReqContext reqContext) throws CommonHttpException {
        NetworkUtils.filterUrl(str);
        if (str == null) {
            return null;
        }
        try {
            if (map != null) {
                String str2 = map.get("Content-Encoding");
                String str3 = map.get("Content-Type");
                ArrayList arrayList = new ArrayList();
                if (str2 != null) {
                    arrayList.add(new Header("Content-Encoding", str2));
                }
                if (str3 != null && str3.length() > 0) {
                    arrayList.add(new Header("Content-Type", str3));
                }
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    arrayList.add(new Header(entry.getKey(), entry.getValue()));
                }
                return LIZ().doPost(str, new TypedByteArray(str3, bArr, new String[0]), 204800, arrayList).get();
            }
            return LIZ().doPost(str, new TypedByteArray(null, bArr, new String[0]), 204800, null).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sta4.app4", "po", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            if (!(e.getCause() instanceof HttpResponseException)) {
                if (e.getCause() instanceof CronetIOException) {
                    CronetIOException cronetIOException = (CronetIOException) e.getCause();
                    throw new CommonHttpException(cronetIOException.getStatusCode(), cronetIOException.getMessage());
                }
                throw new CommonHttpException(0, e.getMessage());
            }
            throw new CommonHttpException(((HttpResponseException) e.getCause()).getStatusCode(), e.getMessage());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sta4.app4", "po", "java/lang/Exception", ProfileManager.VERSION);
            throw new CommonHttpException(0, e2.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[SYNTHETIC] */
    @Override // com.bytedance.common.utility.NetworkClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] postDataStream(java.lang.String r18, byte[] r19, java.util.Map<java.lang.String, java.lang.String> r20, com.bytedance.common.utility.NetworkClient.ReqContext r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.statistic.AppLogNetworkClient.postDataStream(java.lang.String, byte[], java.util.Map, com.bytedance.common.utility.NetworkClient$ReqContext):byte[]");
    }

    @Override // com.bytedance.common.utility.NetworkClient
    public final String post(String str, List<Pair<String, String>> list, Map<String, String> map, NetworkClient.ReqContext reqContext) throws CommonHttpException {
        if (str == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Pair<String, String> pair : list) {
            map2.put(pair.first, pair.second);
        }
        List<Header> listLIZIZ = LIZIZ(map);
        Uri uri = Uri.parse(str);
        NetworkCommonParams.LIZ(uri.getPath(), uri.getHost(), map2, true);
        if (listLIZIZ != null) {
            try {
                if (!((ArrayList) listLIZIZ).isEmpty()) {
                    return LIZ().getResponse(str, listLIZIZ, map2, 204800).get();
                }
            } catch (ExecutionException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sta4.app4", "po", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                if (!(e.getCause() instanceof HttpResponseException)) {
                    if (e.getCause() instanceof CronetIOException) {
                        CronetIOException cronetIOException = (CronetIOException) e.getCause();
                        throw new CommonHttpException(cronetIOException.getStatusCode(), cronetIOException.getMessage());
                    }
                    throw new CommonHttpException(0, e.getMessage());
                }
                throw new CommonHttpException(((HttpResponseException) e.getCause()).getStatusCode(), e.getMessage());
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sta4.app4", "po", "java/lang/Exception", ProfileManager.VERSION);
                throw new CommonHttpException(0, e2.getMessage());
            }
        }
        return LIZ().getResponse(str, map2, 204800).get();
    }
}
