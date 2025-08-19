package com.tt.miniapp.view.webcore.webclient;

import android.app.Application;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.client.BdpOkClient;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.Cache;

/* loaded from: classes4.dex */
public final class NetLibInterceptor {
    public static final boolean DEBUG = DebugUtil.DEBUG;
    public static final Application APPLICATION = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    public static final CopyOnWriteArrayList<String> sErrorUrlSet = new CopyOnWriteArrayList<>();

    public static String getCacheInfo() {
        Cache webViewCacheConfig = BdpOkClient.INSTANCE.getWebViewCacheConfig();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OkCache{ req=");
        sb.append(webViewCacheConfig.requestCount());
        sb.append(" hit=");
        sb.append(webViewCacheConfig.hitCount());
        sb.append(" net=");
        sb.append(webViewCacheConfig.networkCount());
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public static Map<String, String> buildRequestMap(Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!"RealReferrer".equalsIgnoreCase(key)) {
                linkedHashMap.put(key, entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static InterceptorResult intercept(BdpAppContext bdpAppContext, Uri uri, WebResourceRequest webResourceRequest) {
        String path;
        try {
            if (!"GET".equalsIgnoreCase(webResourceRequest.getMethod())) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 24 && webResourceRequest.isRedirect()) {
                return null;
            }
            String scheme = uri.getScheme();
            if ((!"http".equals(scheme) && !"https".equals(scheme)) || (path = uri.getPath()) == null || path.toLowerCase().contains("/favicon.ico")) {
                return null;
            }
            String string = uri.toString();
            if (sErrorUrlSet.contains(string)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#intercept skip error url: ");
                sb.append(string);
                BdpLogger.w("NetLibInterceptor", StringBuilderCache.release(sb));
                return null;
            }
            return new InterceptorResult(request(bdpAppContext, webResourceRequest, string));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.v.web8.web10.net10", "int", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("NetLibInterceptor(uri:");
            sb2.append(uri);
            sb2.append(")");
            BdpLogger.e("NetLibInterceptor", StringBuilderCache.release(sb2), th);
        }
        return null;
    }

    public static WebResourceResponse request(BdpAppContext bdpAppContext, WebResourceRequest webResourceRequest, String str) {
        long jCurrentTimeMillis;
        int i;
        Object[] objArr;
        boolean z = DEBUG;
        if (z) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        Map<String, String> mapBuildRequestMap = buildRequestMap(webResourceRequest.getRequestHeaders());
        String message = "failed";
        BdpRequestType bdpRequestType = BdpRequestType.OK;
        int code = 0;
        Map<String, String> map = null;
        try {
            try {
                BdpNetResponse withCache = BdpNetworkManager.with(APPLICATION).getWithCache(bdpAppContext, bdpRequestType, str, mapBuildRequestMap, BdpFromSource.web_resource, true);
                BdpNetHeaders headers = withCache.getHeaders();
                map = headers.toMap(true, true);
                if (withCache.isSuccessful()) {
                    BdpResponseBody body = withCache.getBody();
                    code = withCache.getCode();
                    try {
                        message = withCache.getMessage();
                        if (body != null) {
                            if (z) {
                                try {
                                    objArr = new Object[1];
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("#handleRequest [success] cost(ms)=");
                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    sb.append(" libType=");
                                    sb.append(bdpRequestType);
                                    sb.append(" code=");
                                    sb.append(code);
                                    sb.append(" msg=");
                                    sb.append(message);
                                    sb.append(" cacheInfo=");
                                    sb.append(getCacheInfo());
                                    sb.append(" len=");
                                    sb.append(body.contentLength());
                                    sb.append(" url=");
                                    sb.append(str);
                                    sb.append(" requestHeader=");
                                    sb.append(mapBuildRequestMap);
                                    sb.append(" respHeaders=");
                                    sb.append(headers);
                                    String strRelease = StringBuilderCache.release(sb);
                                    i = 0;
                                    try {
                                        objArr[0] = strRelease;
                                    } catch (Exception e) {
                                        e = e;
                                        CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.web10.net10", "re", "java/lang/Exception", ProfileManager.VERSION);
                                        Object[] objArr2 = new Object[2];
                                        objArr2[i] = "#request catch error";
                                        objArr2[1] = e;
                                        BdpLogger.e("NetLibInterceptor", objArr2);
                                        sErrorUrlSet.addIfAbsent(str);
                                        Object[] objArr3 = new Object[1];
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("#handleRequest [fail] cost(ms)=");
                                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                        sb2.append(" url=");
                                        sb2.append(str);
                                        sb2.append(" code=");
                                        sb2.append(code);
                                        sb2.append(" msg=");
                                        sb2.append(message);
                                        objArr3[i] = StringBuilderCache.release(sb2);
                                        BdpLogger.e("NetLibInterceptor", objArr3);
                                        return new WebResourceResponse(null, "UTF-8", code, "ok", map, new ByteArrayInputStream(new byte[i]));
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    i = 0;
                                }
                                try {
                                    BdpLogger.d("NetLibInterceptor", objArr);
                                } catch (Exception e3) {
                                    e = e3;
                                    CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.web10.net10", "re", "java/lang/Exception", ProfileManager.VERSION);
                                    Object[] objArr22 = new Object[2];
                                    objArr22[i] = "#request catch error";
                                    objArr22[1] = e;
                                    BdpLogger.e("NetLibInterceptor", objArr22);
                                    sErrorUrlSet.addIfAbsent(str);
                                    Object[] objArr32 = new Object[1];
                                    StringBuilder sb22 = StringBuilderCache.get();
                                    sb22.append("#handleRequest [fail] cost(ms)=");
                                    sb22.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    sb22.append(" url=");
                                    sb22.append(str);
                                    sb22.append(" code=");
                                    sb22.append(code);
                                    sb22.append(" msg=");
                                    sb22.append(message);
                                    objArr32[i] = StringBuilderCache.release(sb22);
                                    BdpLogger.e("NetLibInterceptor", objArr32);
                                    return new WebResourceResponse(null, "UTF-8", code, "ok", map, new ByteArrayInputStream(new byte[i]));
                                }
                            } else {
                                i = 0;
                            }
                            return new WebResourceResponse(body.contentType(), "UTF-8", code, "ok", map, body.getRealStream());
                        }
                        i = 0;
                    } catch (Exception e4) {
                        e = e4;
                        i = 0;
                    }
                } else {
                    i = 0;
                    code = 0;
                }
            } catch (Exception e5) {
                e = e5;
                i = 0;
                code = 0;
            }
        } catch (Exception e6) {
            e = e6;
            i = 0;
        }
        sErrorUrlSet.addIfAbsent(str);
        Object[] objArr322 = new Object[1];
        StringBuilder sb222 = StringBuilderCache.get();
        sb222.append("#handleRequest [fail] cost(ms)=");
        sb222.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb222.append(" url=");
        sb222.append(str);
        sb222.append(" code=");
        sb222.append(code);
        sb222.append(" msg=");
        sb222.append(message);
        objArr322[i] = StringBuilderCache.release(sb222);
        BdpLogger.e("NetLibInterceptor", objArr322);
        return new WebResourceResponse(null, "UTF-8", code, "ok", map, new ByteArrayInputStream(new byte[i]));
    }
}
