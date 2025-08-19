package com.bytedance.ttnet.utils;

import X.C1280820jKH;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.parser.CacheControlParser;
import com.bytedance.frameworks.baselib.network.http.parser.MimeType;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.retrofit.SsRetrofitClient;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.Deflater;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes35.dex */
public class RetrofitUtils {
    public static volatile CopyOnWriteArrayList<Interceptor> sInterceptors = new CopyOnWriteArrayList<>();
    public static LRUCache<String, Retrofit> sOKRetrofitCache;
    public static LRUCache<String, Retrofit> sRetrofitCache;

    public static Retrofit com_bytedance_ttnet_utils_RetrofitUtils_1970631298_com_bytedance_retrofit2_Retrofit$Builder_build(Retrofit.Builder builder) {
        if (HeliosOptimize.shouldSkip(8400100, builder)) {
            return builder.build();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(8400100, builder, objArr)) {
            return builder.build();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Lcom/bytedance/retrofit2/Retrofit;");
        extraInfo.setHashTokenValue(1970631298);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400100, "com/bytedance/retrofit2/Retrofit$Builder", "build", builder, objArr, "com.bytedance.retrofit2.Retrofit", extraInfo);
        return resultPreInvoke.isIntercept() ? (Retrofit) resultPreInvoke.getReturnValue() : builder.build();
    }

    static {
        Retrofit.setCommonInterceptor(sInterceptors);
        sRetrofitCache = new LRUCache<>(10);
        sOKRetrofitCache = new LRUCache<>(10);
    }

    public static void setTimeout(URLConnection uRLConnection) {
        if (uRLConnection != null) {
            uRLConnection.setConnectTimeout(15000);
            uRLConnection.setReadTimeout(15000);
        }
    }

    public static String getEtag(List<Header> list) {
        Header firstHeader;
        if (list == null || (firstHeader = getFirstHeader(list, "ETag")) == null) {
            return null;
        }
        return firstHeader.getValue();
    }

    public static String getLastModified(List<Header> list) {
        Header firstHeader;
        if (list == null || (firstHeader = getFirstHeader(list, "Last-Modified")) == null) {
            return null;
        }
        return firstHeader.getValue();
    }

    public static synchronized void addInterceptor(Interceptor interceptor) {
        if (interceptor == null) {
            return;
        }
        if (!sInterceptors.contains(interceptor)) {
            sInterceptors.add(interceptor);
        }
        C1280820jKH.LIZLLL(sRetrofitCache, interceptor);
        C1280820jKH.LIZLLL(sOKRetrofitCache, interceptor);
    }

    public static long extractMaxAge(List<Header> list) throws NumberFormatException {
        Header firstHeader;
        long j = -1;
        if (list == null || (firstHeader = getFirstHeader(list, "Cache-Control")) == null) {
            return -1L;
        }
        try {
            String str = new CacheControlParser(firstHeader.getValue()).LIZ.get(CacheControlParser.Directive.MAXAGE);
            if (str == null) {
                return -1L;
            }
            j = Long.parseLong(str);
            return j;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.ut.RetrofitUtils", "extractMaxAge", "java/lang/Exception", ProfileManager.VERSION);
            return j;
        }
    }

    public static String getHostAddress(Exception exc) {
        if (exc == null) {
            return "";
        }
        try {
            String[] strArrSplit = exc.getMessage().split("\\|");
            if (strArrSplit != null && strArrSplit.length >= 2) {
                Logger.debug();
                return strArrSplit[0];
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.ut.RetrofitUtils", "ghosadd", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return "";
    }

    public static synchronized Retrofit getOkRetrofit(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        Retrofit retrofitLIZIZ = sOKRetrofitCache.LIZIZ(str);
        if (retrofitLIZIZ != null) {
            return retrofitLIZIZ;
        }
        Retrofit retrofitCreateOkRetrofit = createOkRetrofit(str, null, null, null);
        sOKRetrofitCache.LIZJ(str, retrofitCreateOkRetrofit);
        return retrofitCreateOkRetrofit;
    }

    public static synchronized Retrofit getSsRetrofit(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        Retrofit retrofitLIZIZ = sRetrofitCache.LIZIZ(str);
        if (retrofitLIZIZ != null) {
            return retrofitLIZIZ;
        }
        Retrofit retrofitCreateSsRetrofit = createSsRetrofit(str, null, null, null);
        sRetrofitCache.LIZJ(str, retrofitCreateSsRetrofit);
        return retrofitCreateSsRetrofit;
    }

    public static Pair<String, String> parseContentType(String str) {
        String baseType;
        String parameter = null;
        if (str == null) {
            return null;
        }
        try {
            MimeType mimeType = new MimeType(str);
            baseType = mimeType.getBaseType();
            try {
                parameter = mimeType.getParameter("charset");
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.ttn.ut.RetrofitUtils", "parseContentType", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return new Pair<>(baseType, parameter);
            }
        } catch (Throwable th2) {
            th = th2;
            baseType = null;
        }
        return new Pair<>(baseType, parameter);
    }

    public static synchronized void removeInterceptor(Interceptor interceptor) {
        if (interceptor == null) {
            return;
        }
        if (!sInterceptors.contains(interceptor)) {
            return;
        }
        sInterceptors.remove(interceptor);
        C1280820jKH.LJ(sRetrofitCache, interceptor);
        C1280820jKH.LJ(sOKRetrofitCache, interceptor);
    }

    public static synchronized <S> S createOkService(String str, Class<S> cls) {
        return (S) createService(getOkRetrofit(str), cls);
    }

    public static synchronized <S> S createSsService(String str, Class<S> cls) {
        return (S) createService(getSsRetrofit(str), cls);
    }

    public static synchronized <S> S createService(Retrofit retrofit, Class<S> cls) {
        if (retrofit != null) {
            return (S) retrofit.create(cls);
        }
        return null;
    }

    public static Header getFirstHeader(List<Header> list, String str) {
        if (list != null && !StringUtils.isEmpty(str)) {
            for (Header header : list) {
                if (str.equalsIgnoreCase(header.getName())) {
                    return header;
                }
            }
        }
        return null;
    }

    public static String getHeaderValueIgnoreCase(List<Header> list, String str) {
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            for (Header header : list) {
                if (str.equalsIgnoreCase(header.getName())) {
                    return header.getValue();
                }
            }
            return "";
        }
        return null;
    }

    public static Pair<byte[], String> tryCompressData(byte[] bArr, CompressType compressType) throws IOException {
        String str;
        byte[] byteArray = null;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        if (CompressType.GZIP == compressType && length > 128) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.close();
                byteArray = byteArrayOutputStream.toByteArray();
                str = "gzip";
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.ttn.ut.RetrofitUtils", "trcom3d", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                } finally {
                    gZIPOutputStream.close();
                }
            }
        } else if (CompressType.DEFLATER == compressType && length > 128) {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(8192);
            Deflater deflater = new Deflater();
            deflater.setInput(bArr);
            deflater.finish();
            byte[] bArr2 = new byte[8192];
            while (!deflater.finished()) {
                byteArrayOutputStream2.write(bArr2, 0, deflater.deflate(bArr2));
            }
            deflater.end();
            byteArray = byteArrayOutputStream2.toByteArray();
            str = "deflate";
        } else {
            str = null;
        }
        return new Pair<>(byteArray, str);
    }

    /* loaded from: classes21.dex */
    public enum CompressType {
        NONE(0),
        GZIP(1),
        DEFLATER(2);

        public final int nativeInt;

        CompressType(int i) {
            this.nativeInt = i;
        }
    }

    public static synchronized Retrofit createSsRetrofit(String str, List<Interceptor> list, Converter.Factory factory) {
        return createSsRetrofit(str, list, factory, null);
    }

    public static void addCacheValidationHeaders(List<Header> list, String str, String str2) {
        if (list == null) {
            return;
        }
        if (!StringUtils.isEmpty(str)) {
            list.add(new Header("If-None-Match", str));
        }
        if (!StringUtils.isEmpty(str2)) {
            list.add(new Header("If-Modified-Since", str2));
        }
    }

    public static synchronized Retrofit createOkRetrofit(String str, List<Interceptor> list, Converter.Factory factory, CallAdapter.Factory factory2) {
        return createRetrofit(str, list, factory, factory2, new Client.Provider() { // from class: X.12dL
            @Override // com.bytedance.retrofit2.client.Client.Provider
            public final Client get() {
                return new SsRetrofitClient();
            }
        });
    }

    public static synchronized Retrofit createSsRetrofit(String str, List<Interceptor> list, Converter.Factory factory, CallAdapter.Factory factory2) {
        return createRetrofit(str, list, factory, factory2, new Client.Provider() { // from class: X.12dJ
            @Override // com.bytedance.retrofit2.client.Client.Provider
            public final Client get() {
                return new SsRetrofitClient();
            }
        });
    }

    public static synchronized Retrofit createTTNetRetrofit(String str, List<Interceptor> list, List<Converter.Factory> list2, List<CallAdapter.Factory> list3) {
        return createRetrofit(list, list2, list3, new Client.Provider() { // from class: X.12dK
            @Override // com.bytedance.retrofit2.client.Client.Provider
            public final Client get() {
                return new SsRetrofitClient();
            }
        }, str);
    }

    public static synchronized Retrofit createRetrofit(String str, List<Interceptor> list, Converter.Factory factory, CallAdapter.Factory factory2, Client.Provider provider) {
        ArrayList arrayList;
        ArrayList arrayList2;
        arrayList = null;
        if (factory != null) {
            arrayList2 = new ArrayList();
            arrayList2.add(factory);
        } else {
            arrayList2 = null;
        }
        if (factory2 != null) {
            arrayList = new ArrayList();
            arrayList.add(factory2);
        }
        return createRetrofit(list, arrayList2, arrayList, provider, str);
    }

    public static void getOutIp(BaseHttpRequestInfo baseHttpRequestInfo, String[] strArr, List<Header> list, RequestContext requestContext, Exception exc) {
        String value = null;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (Header header : list) {
                        if ("x-net-info.remoteaddr".equalsIgnoreCase(header.getName())) {
                            value = header.getValue();
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttn.ut.RetrofitUtils", "gouip", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
        if (StringUtils.isEmpty(value) && requestContext != null) {
            value = requestContext.remoteIp;
        }
        if (StringUtils.isEmpty(value)) {
            value = getHostAddress(exc);
        }
        if (StringUtils.isEmpty(value)) {
            return;
        }
        if (strArr != null && strArr.length > 0) {
            strArr[0] = value;
        }
        if (baseHttpRequestInfo != null) {
            baseHttpRequestInfo.remoteIp = value;
            T t2 = baseHttpRequestInfo.reqContext;
            if (t2 != 0) {
                t2.remoteIp = value;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a A[Catch: all -> 0x00d1, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x001f, B:9:0x0024, B:11:0x002a, B:12:0x0031, B:13:0x0035, B:15:0x003b, B:17:0x0047, B:19:0x004d, B:20:0x0051, B:22:0x0057, B:23:0x0061, B:25:0x0069, B:27:0x006f, B:28:0x0074, B:30:0x007a, B:33:0x0086, B:37:0x0090, B:34:0x008b, B:40:0x009e, B:42:0x00a2, B:44:0x00aa, B:45:0x00af, B:46:0x00bb, B:48:0x00c1, B:49:0x00cb, B:39:0x0096), top: B:55:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b A[Catch: all -> 0x00d1, LOOP:0: B:13:0x0035->B:15:0x003b, LOOP_END, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x001f, B:9:0x0024, B:11:0x002a, B:12:0x0031, B:13:0x0035, B:15:0x003b, B:17:0x0047, B:19:0x004d, B:20:0x0051, B:22:0x0057, B:23:0x0061, B:25:0x0069, B:27:0x006f, B:28:0x0074, B:30:0x007a, B:33:0x0086, B:37:0x0090, B:34:0x008b, B:40:0x009e, B:42:0x00a2, B:44:0x00aa, B:45:0x00af, B:46:0x00bb, B:48:0x00c1, B:49:0x00cb, B:39:0x0096), top: B:55:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057 A[Catch: all -> 0x00d1, LOOP:1: B:20:0x0051->B:22:0x0057, LOOP_END, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x001f, B:9:0x0024, B:11:0x002a, B:12:0x0031, B:13:0x0035, B:15:0x003b, B:17:0x0047, B:19:0x004d, B:20:0x0051, B:22:0x0057, B:23:0x0061, B:25:0x0069, B:27:0x006f, B:28:0x0074, B:30:0x007a, B:33:0x0086, B:37:0x0090, B:34:0x008b, B:40:0x009e, B:42:0x00a2, B:44:0x00aa, B:45:0x00af, B:46:0x00bb, B:48:0x00c1, B:49:0x00cb, B:39:0x0096), top: B:55:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096 A[Catch: all -> 0x00d1, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x001f, B:9:0x0024, B:11:0x002a, B:12:0x0031, B:13:0x0035, B:15:0x003b, B:17:0x0047, B:19:0x004d, B:20:0x0051, B:22:0x0057, B:23:0x0061, B:25:0x0069, B:27:0x006f, B:28:0x0074, B:30:0x007a, B:33:0x0086, B:37:0x0090, B:34:0x008b, B:40:0x009e, B:42:0x00a2, B:44:0x00aa, B:45:0x00af, B:46:0x00bb, B:48:0x00c1, B:49:0x00cb, B:39:0x0096), top: B:55:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2 A[Catch: all -> 0x00d1, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x001f, B:9:0x0024, B:11:0x002a, B:12:0x0031, B:13:0x0035, B:15:0x003b, B:17:0x0047, B:19:0x004d, B:20:0x0051, B:22:0x0057, B:23:0x0061, B:25:0x0069, B:27:0x006f, B:28:0x0074, B:30:0x007a, B:33:0x0086, B:37:0x0090, B:34:0x008b, B:40:0x009e, B:42:0x00a2, B:44:0x00aa, B:45:0x00af, B:46:0x00bb, B:48:0x00c1, B:49:0x00cb, B:39:0x0096), top: B:55:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1 A[Catch: all -> 0x00d1, LOOP:3: B:46:0x00bb->B:48:0x00c1, LOOP_END, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x001f, B:9:0x0024, B:11:0x002a, B:12:0x0031, B:13:0x0035, B:15:0x003b, B:17:0x0047, B:19:0x004d, B:20:0x0051, B:22:0x0057, B:23:0x0061, B:25:0x0069, B:27:0x006f, B:28:0x0074, B:30:0x007a, B:33:0x0086, B:37:0x0090, B:34:0x008b, B:40:0x009e, B:42:0x00a2, B:44:0x00aa, B:45:0x00af, B:46:0x00bb, B:48:0x00c1, B:49:0x00cb, B:39:0x0096), top: B:55:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f A[Catch: all -> 0x00d1, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x001f, B:9:0x0024, B:11:0x002a, B:12:0x0031, B:13:0x0035, B:15:0x003b, B:17:0x0047, B:19:0x004d, B:20:0x0051, B:22:0x0057, B:23:0x0061, B:25:0x0069, B:27:0x006f, B:28:0x0074, B:30:0x007a, B:33:0x0086, B:37:0x0090, B:34:0x008b, B:40:0x009e, B:42:0x00a2, B:44:0x00aa, B:45:0x00af, B:46:0x00bb, B:48:0x00c1, B:49:0x00cb, B:39:0x0096), top: B:55:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized com.bytedance.retrofit2.Retrofit createRetrofit(java.util.List<com.bytedance.retrofit2.intercept.Interceptor> r8, java.util.List<com.bytedance.retrofit2.Converter.Factory> r9, java.util.List<com.bytedance.retrofit2.CallAdapter.Factory> r10, com.bytedance.retrofit2.client.Client.Provider r11, java.lang.String r12) {
        /*
            java.lang.Class<com.bytedance.ttnet.utils.RetrofitUtils> r7 = com.bytedance.ttnet.utils.RetrofitUtils.class
            monitor-enter(r7)
            if (r11 != 0) goto La
            X.12dM r11 = new X.12dM     // Catch: java.lang.Throwable -> Ld1
            r11.<init>()     // Catch: java.lang.Throwable -> Ld1
        La:
            com.bytedance.retrofit2.Retrofit$Builder r2 = new com.bytedance.retrofit2.Retrofit$Builder     // Catch: java.lang.Throwable -> Ld1
            r2.<init>()     // Catch: java.lang.Throwable -> Ld1
            r2.setEndpoint(r12)     // Catch: java.lang.Throwable -> Ld1
            r2.client(r11)     // Catch: java.lang.Throwable -> Ld1
            com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor r0 = new com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor     // Catch: java.lang.Throwable -> Ld1
            r0.<init>()     // Catch: java.lang.Throwable -> Ld1
            r2.httpExecutor(r0)     // Catch: java.lang.Throwable -> Ld1
            if (r9 != 0) goto L24
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Ld1
            r9.<init>()     // Catch: java.lang.Throwable -> Ld1
        L24:
            boolean r0 = r9.isEmpty()     // Catch: java.lang.Throwable -> Ld1
            if (r0 == 0) goto L31
            com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory r0 = com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory.create()     // Catch: java.lang.Throwable -> Ld1
            r9.add(r0)     // Catch: java.lang.Throwable -> Ld1
        L31:
            java.util.Iterator r1 = r9.iterator()     // Catch: java.lang.Throwable -> Ld1
        L35:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> Ld1
            if (r0 == 0) goto L45
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> Ld1
            com.bytedance.retrofit2.Converter$Factory r0 = (com.bytedance.retrofit2.Converter.Factory) r0     // Catch: java.lang.Throwable -> Ld1
            r2.addConverterFactory(r0)     // Catch: java.lang.Throwable -> Ld1
            goto L35
        L45:
            if (r10 == 0) goto L61
            boolean r0 = r10.isEmpty()     // Catch: java.lang.Throwable -> Ld1
            if (r0 != 0) goto L61
            java.util.Iterator r1 = r10.iterator()     // Catch: java.lang.Throwable -> Ld1
        L51:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> Ld1
            if (r0 == 0) goto L61
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> Ld1
            com.bytedance.retrofit2.CallAdapter$Factory r0 = (com.bytedance.retrofit2.CallAdapter.Factory) r0     // Catch: java.lang.Throwable -> Ld1
            r2.addCallAdapterFactory(r0)     // Catch: java.lang.Throwable -> Ld1
            goto L51
        L61:
            java.util.LinkedList r5 = new java.util.LinkedList     // Catch: java.lang.Throwable -> Ld1
            r5.<init>()     // Catch: java.lang.Throwable -> Ld1
            r6 = 0
            if (r8 == 0) goto L96
            int r0 = r8.size()     // Catch: java.lang.Throwable -> Ld1
            if (r0 <= 0) goto L96
            java.util.Iterator r4 = r8.iterator()     // Catch: java.lang.Throwable -> Ld1
            r3 = 0
        L74:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> Ld1
            if (r0 == 0) goto L94
            java.lang.Object r1 = r4.next()     // Catch: java.lang.Throwable -> Ld1
            com.bytedance.retrofit2.intercept.Interceptor r1 = (com.bytedance.retrofit2.intercept.Interceptor) r1     // Catch: java.lang.Throwable -> Ld1
            boolean r0 = r1 instanceof com.bytedance.ttnet.retrofit.SsInterceptor     // Catch: java.lang.Throwable -> Ld1
            if (r0 == 0) goto L8b
            if (r3 != 0) goto L74
            r5.add(r1)     // Catch: java.lang.Throwable -> Ld1
            r3 = 1
            goto L90
        L8b:
            boolean r0 = r1 instanceof com.bytedance.frameworks.baselib.network.http.retrofit.RequestVertifyInterceptor     // Catch: java.lang.Throwable -> Ld1
            if (r0 == 0) goto L90
            goto L74
        L90:
            r5.add(r1)     // Catch: java.lang.Throwable -> Ld1
            goto L74
        L94:
            if (r3 != 0) goto L9e
        L96:
            com.bytedance.ttnet.retrofit.SsInterceptor r0 = new com.bytedance.ttnet.retrofit.SsInterceptor     // Catch: java.lang.Throwable -> Ld1
            r0.<init>()     // Catch: java.lang.Throwable -> Ld1
            r5.add(r6, r0)     // Catch: java.lang.Throwable -> Ld1
        L9e:
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.retrofit2.intercept.Interceptor> r0 = com.bytedance.ttnet.utils.RetrofitUtils.sInterceptors     // Catch: java.lang.Throwable -> Ld1
            if (r0 == 0) goto Laf
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.retrofit2.intercept.Interceptor> r0 = com.bytedance.ttnet.utils.RetrofitUtils.sInterceptors     // Catch: java.lang.Throwable -> Ld1
            int r0 = r0.size()     // Catch: java.lang.Throwable -> Ld1
            if (r0 <= 0) goto Laf
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.retrofit2.intercept.Interceptor> r0 = com.bytedance.ttnet.utils.RetrofitUtils.sInterceptors     // Catch: java.lang.Throwable -> Ld1
            r5.addAll(r0)     // Catch: java.lang.Throwable -> Ld1
        Laf:
            com.bytedance.frameworks.baselib.network.http.retrofit.RequestVertifyInterceptor r0 = new com.bytedance.frameworks.baselib.network.http.retrofit.RequestVertifyInterceptor     // Catch: java.lang.Throwable -> Ld1
            r0.<init>()     // Catch: java.lang.Throwable -> Ld1
            r5.add(r0)     // Catch: java.lang.Throwable -> Ld1
            java.util.Iterator r1 = r5.iterator()     // Catch: java.lang.Throwable -> Ld1
        Lbb:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> Ld1
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> Ld1
            com.bytedance.retrofit2.intercept.Interceptor r0 = (com.bytedance.retrofit2.intercept.Interceptor) r0     // Catch: java.lang.Throwable -> Ld1
            r2.addInterceptor(r0)     // Catch: java.lang.Throwable -> Ld1
            goto Lbb
        Lcb:
            com.bytedance.retrofit2.Retrofit r0 = com_bytedance_ttnet_utils_RetrofitUtils_1970631298_com_bytedance_retrofit2_Retrofit$Builder_build(r2)     // Catch: java.lang.Throwable -> Ld1
            monitor-exit(r7)
            return r0
        Ld1:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.utils.RetrofitUtils.createRetrofit(java.util.List, java.util.List, java.util.List, com.bytedance.retrofit2.client.Client$Provider, java.lang.String):com.bytedance.retrofit2.Retrofit");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x018e A[Catch: all -> 0x01a8, TryCatch #5 {all -> 0x01a8, blocks: (B:59:0x00e8, B:60:0x00ec, B:63:0x00f9, B:65:0x0101, B:67:0x0104, B:69:0x010f, B:70:0x0112, B:95:0x0178, B:97:0x017f, B:99:0x0183, B:101:0x018e, B:102:0x0191, B:104:0x0196, B:106:0x019a, B:107:0x01a3, B:80:0x0147, B:81:0x014e, B:82:0x014f, B:83:0x0169), top: B:135:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0196 A[Catch: all -> 0x01a8, TryCatch #5 {all -> 0x01a8, blocks: (B:59:0x00e8, B:60:0x00ec, B:63:0x00f9, B:65:0x0101, B:67:0x0104, B:69:0x010f, B:70:0x0112, B:95:0x0178, B:97:0x017f, B:99:0x0183, B:101:0x018e, B:102:0x0191, B:104:0x0196, B:106:0x019a, B:107:0x01a3, B:80:0x0147, B:81:0x014e, B:82:0x014f, B:83:0x0169), top: B:135:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01bc A[Catch: all -> 0x01ce, TryCatch #8 {all -> 0x01ce, blocks: (B:117:0x01b5, B:119:0x01bc, B:120:0x01be, B:121:0x01bf), top: B:146:0x01b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01bf A[Catch: all -> 0x01ce, TRY_LEAVE, TryCatch #8 {all -> 0x01ce, blocks: (B:117:0x01b5, B:119:0x01bc, B:120:0x01be, B:121:0x01bf), top: B:146:0x01b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017f A[Catch: all -> 0x01a8, TryCatch #5 {all -> 0x01a8, blocks: (B:59:0x00e8, B:60:0x00ec, B:63:0x00f9, B:65:0x0101, B:67:0x0104, B:69:0x010f, B:70:0x0112, B:95:0x0178, B:97:0x017f, B:99:0x0183, B:101:0x018e, B:102:0x0191, B:104:0x0196, B:106:0x019a, B:107:0x01a3, B:80:0x0147, B:81:0x014e, B:82:0x014f, B:83:0x0169), top: B:135:0x00e8 }] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.String[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean downloadFile(int r22, final java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher<java.lang.String> r27, java.lang.String r28, com.bytedance.frameworks.baselib.network.http.util.TaskInfo r29, java.util.List<com.bytedance.retrofit2.client.Header> r30, java.lang.String[] r31, int[] r32) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.utils.RetrofitUtils.downloadFile(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher, java.lang.String, com.bytedance.frameworks.baselib.network.http.util.TaskInfo, java.util.List, java.lang.String[], int[]):boolean");
    }
}
