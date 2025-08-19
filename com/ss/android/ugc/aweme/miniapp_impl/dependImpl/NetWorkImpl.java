package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import android.content.Context;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.commercialize.log.RawURLGetter;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.miniapp_api.api.IAppbrandNetworkApi;
import com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IWsClientDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.IMpDownloadListener;
import com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppFileRequest;
import com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppFileResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppRequest;
import com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.zip.GZIPOutputStream;
import org.chromium.wschannel.WsClient;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NetWorkImpl implements INetWorkDepend {
    public static final IRetrofitService LIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);

    /* loaded from: classes21.dex */
    public interface NetApi {
        @GET
        ListenableFuture<String> doGet(@MaxLength int i, @Url String str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend
    public final String getFetchApiUrlPrefix() {
        return CommonConstants.API_URL_PREFIX_API;
    }

    public class d implements IWsClientDepend {
        public final /* synthetic */ WsClient LIZ;

        @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IWsClientDepend
        public final boolean isConnected() {
            return this.LIZ.isConnected();
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IWsClientDepend
        public final void stopConnection() {
            this.LIZ.stopConnection();
        }

        public d(WsClient wsClient) {
            this.LIZ = wsClient;
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IWsClientDepend
        public final boolean sendMessage(byte[] bArr, int i) {
            return this.LIZ.sendMessage(bArr, i);
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IWsClientDepend
        public final void onParameterChange(Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2) {
            if (map != null) {
                NetWorkImpl.this.getClass();
                NetUtil.putCommonParams(map, true);
            }
            this.LIZ.onParameterChange(map, map2, list, z, z2);
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IWsClientDepend
        public final void openConnection(Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2) {
            if (map != null) {
                NetWorkImpl.this.getClass();
                NetUtil.putCommonParams(map, true);
            }
            this.LIZ.openConnection(map, map2, list, z, z2);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend
    public final String getUserAgent() {
        return RawURLGetter.LIZ();
    }

    public class b implements MicroAppRequest.CancelExecutor {
        public final /* synthetic */ WeakReference LIZ;

        @Override // com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppRequest.CancelExecutor
        public final void doCancel() {
            Call call = (Call) this.LIZ.get();
            if (call != null) {
                call.cancel();
            }
        }

        public b(WeakReference weakReference) {
            this.LIZ = weakReference;
        }
    }

    public class a implements IDownloadPublisher<String> {
        public final /* synthetic */ IMpDownloadListener LIZ;

        public a(IMpDownloadListener iMpDownloadListener) {
            this.LIZ = iMpDownloadListener;
        }

        @Override // com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher
        public final void publishProgress(int i, String str) {
            IMpDownloadListener iMpDownloadListener = this.LIZ;
            if (iMpDownloadListener != null) {
                iMpDownloadListener.updateProgress(i, -1L, -1L);
            }
        }
    }

    public class c implements IMessageReceiveListener {
        public final /* synthetic */ IWsClientDepend.OnMessageReceiveListener LIZ;

        public c(IWsClientDepend.OnMessageReceiveListener onMessageReceiveListener) {
            this.LIZ = onMessageReceiveListener;
        }

        @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
        public final void onFeedBackLog(String str) {
            IWsClientDepend.OnMessageReceiveListener onMessageReceiveListener = this.LIZ;
            if (onMessageReceiveListener == null) {
                return;
            }
            onMessageReceiveListener.onFeedBackLog(str);
        }

        @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
        public final void onMessage(byte[] bArr, int i) {
            IWsClientDepend.OnMessageReceiveListener onMessageReceiveListener = this.LIZ;
            if (onMessageReceiveListener == null) {
                return;
            }
            onMessageReceiveListener.onMessage(bArr, i);
        }

        @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
        public final void onConnection(int i, String str, JSONObject jSONObject) {
            IWsClientDepend.OnMessageReceiveListener onMessageReceiveListener = this.LIZ;
            if (onMessageReceiveListener == null) {
                return;
            }
            onMessageReceiveListener.onConnection(i, str, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend
    public final RuntimeException propagateCompatibleException(ExecutionException executionException) {
        return LIZ.propagateCompatibleException(executionException);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend
    public final String getNetworkAccessType(Context context) {
        return NetworkUtils.getNetworkAccessTypeWithCert(context, TokenCert.with("bpea-awemeBDP_netWorkImpl_getNetworkAccessType"));
    }

    public static RequestContext LIZJ(MicroAppRequest microAppRequest) {
        if (microAppRequest != null) {
            RequestContext requestContext = new RequestContext();
            requestContext.timeout_connect = microAppRequest.getConnectTimeOut();
            requestContext.timeout_read = microAppRequest.getReadTimeOut();
            requestContext.timeout_write = microAppRequest.getWriteTimeOut();
            return requestContext;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend
    public final IWsClientDepend createWsClientDepend(IWsClientDepend.OnMessageReceiveListener onMessageReceiveListener) {
        try {
            return new d(new WsClient(new c(onMessageReceiveListener)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.dep1.net1", "cwsclidep", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend
    public final MicroAppResponse doGet(MicroAppRequest microAppRequest) {
        RequestContext requestContextLIZJ = LIZJ(microAppRequest);
        MicroAppResponse microAppResponse = new MicroAppResponse();
        if (StringUtils.isEmpty(microAppRequest.getUrl())) {
            microAppResponse.setMessage("url is null");
            return microAppResponse;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(microAppRequest.getUrl(), linkedHashMap);
        String str = (String) url.first;
        String str2 = (String) url.second;
        INetworkApi iNetworkApi = (INetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str).needCommonParams(microAppRequest.isNeedAddCommonParam()).build().create(INetworkApi.class);
        LinkedList linkedList = new LinkedList();
        if (microAppRequest.getHeaders() != null && !microAppRequest.getHeaders().isEmpty()) {
            for (Map.Entry<String, String> entry : microAppRequest.getHeaders().entrySet()) {
                linkedList.add(new Header(entry.getKey(), entry.getValue()));
            }
        }
        if (iNetworkApi != null) {
            try {
                SsResponse<String> ssResponseExecute = iNetworkApi.doGet(microAppRequest.isNeedAddCommonParam(), -1, str2, linkedHashMap, linkedList, requestContextLIZJ).execute();
                microAppResponse.setCode(ssResponseExecute.code());
                microAppResponse.setMessage(ssResponseExecute.raw().getReason());
                microAppResponse.setData(ssResponseExecute.body());
                return microAppResponse;
            } catch (CronetIOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.net1", "dog", "com/bytedance/frameworks/baselib/network/http/cronet/impl/CronetIOException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(e.getClass());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(e.getMessage());
                microAppResponse.setMessage(StringBuilderCache.release(sb));
                microAppResponse.setThrowable(e);
            } catch (HttpResponseException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.net1", "dog", "com/bytedance/frameworks/baselib/network/http/exception/HttpResponseException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(e2.getClass());
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(e2.getMessage());
                microAppResponse.setMessage(StringBuilderCache.release(sb2));
                microAppResponse.setCode(e2.getStatusCode());
                microAppResponse.setThrowable(e2);
                return microAppResponse;
            }
        }
        return microAppResponse;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend
    public final MicroAppResponse doPostBody(MicroAppRequest microAppRequest) {
        byte[] bytes;
        String str;
        String str2;
        Pair pair;
        MicroAppResponse microAppResponse = new MicroAppResponse();
        if (StringUtils.isEmpty(microAppRequest.getUrl())) {
            microAppResponse.setMessage("url is null");
            return microAppResponse;
        }
        RequestContext requestContextLIZJ = LIZJ(microAppRequest);
        if (microAppRequest.isNeedCompressParams()) {
            byte[] bytes2 = microAppRequest.getPostParamsJsonStr().getBytes();
            CompressType compressType = CompressType.GZIP;
            if (bytes2 == null) {
                new Pair(bytes2, null);
            }
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.dep1.net1", "trcom3d", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            if (bytes2.length > 128) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(bytes2);
                    gZIPOutputStream.close();
                    bytes2 = byteArrayOutputStream.toByteArray();
                    str2 = "gzip";
                    pair = new Pair(bytes2, str2);
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.dep1.net1", "trcom3d", "java/lang/Throwable", ProfileManager.VERSION);
                        pair = new Pair(bytes2, null);
                        gZIPOutputStream.close();
                    } catch (Throwable th3) {
                        gZIPOutputStream.close();
                        throw th3;
                    }
                }
                bytes = (byte[]) pair.first;
                str = (String) pair.second;
            } else {
                if (CompressType.DEFLATER == compressType) {
                }
                str2 = null;
                pair = new Pair(bytes2, str2);
                bytes = (byte[]) pair.first;
                str = (String) pair.second;
            }
        } else {
            bytes = microAppRequest.getPostParamsJsonStr().getBytes();
            str = null;
        }
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(new Header("Content-Encoding", str));
        }
        arrayList.add(new Header("Content-Type", "application/json"));
        if (microAppRequest.getHeaders() != null && !microAppRequest.getHeaders().isEmpty()) {
            for (Map.Entry<String, String> entry : microAppRequest.getHeaders().entrySet()) {
                arrayList.add(new Header(entry.getKey(), entry.getValue()));
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(microAppRequest.getUrl(), linkedHashMap);
        String str3 = (String) url.first;
        String str4 = (String) url.second;
        IAppbrandNetworkApi iAppbrandNetworkApi = (IAppbrandNetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str3).needCommonParams(microAppRequest.isNeedAddCommonParam()).build().create(IAppbrandNetworkApi.class);
        if (iAppbrandNetworkApi != null) {
            try {
                SsResponse<String> ssResponseExecute = iAppbrandNetworkApi.postBody(-1, str4, linkedHashMap, new TypedByteArray(null, bytes, new String[0]), arrayList, requestContextLIZJ, microAppRequest.isNeedAddCommonParam()).execute();
                microAppResponse.setCode(ssResponseExecute.code());
                microAppResponse.setMessage(ssResponseExecute.raw().getReason());
                microAppResponse.setData(ssResponseExecute.body());
                return microAppResponse;
            } catch (CronetIOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.net1", "dopobo", "com/bytedance/frameworks/baselib/network/http/cronet/impl/CronetIOException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(e.getClass());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(e.getMessage());
                microAppResponse.setMessage(StringBuilderCache.release(sb));
                microAppResponse.setThrowable(e);
            } catch (HttpResponseException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.net1", "dopobo", "com/bytedance/frameworks/baselib/network/http/exception/HttpResponseException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(e2.getClass());
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(e2.getMessage());
                microAppResponse.setMessage(StringBuilderCache.release(sb2));
                microAppResponse.setCode(e2.getStatusCode());
                microAppResponse.setThrowable(e2);
                return microAppResponse;
            }
        }
        return microAppResponse;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend
    public final MicroAppResponse postMultiPart(MicroAppRequest microAppRequest) {
        MicroAppResponse microAppResponse = new MicroAppResponse();
        if (StringUtils.isEmpty(microAppRequest.getUrl())) {
            microAppResponse.setMessage("url is null");
            return microAppResponse;
        }
        ArrayList arrayList = new ArrayList();
        if (microAppRequest.getHeaders() != null && !microAppRequest.getHeaders().isEmpty()) {
            for (Map.Entry<String, String> entry : microAppRequest.getHeaders().entrySet()) {
                arrayList.add(new Header(entry.getKey(), entry.getValue()));
            }
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, Object> entry2 : microAppRequest.getPostParams().entrySet()) {
            map.put(entry2.getKey(), new TypedString(entry2.getValue().toString()));
        }
        for (Map.Entry<String, MicroAppRequest.MultiPart> entry3 : microAppRequest.getMultiPartMap().entrySet()) {
            String key = entry3.getKey();
            MicroAppRequest.MultiPart value = entry3.getValue();
            map.put(key, new TypedFile(value.getMimeType(), value.getFile()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(microAppRequest.getUrl(), linkedHashMap);
        String str = (String) url.first;
        String str2 = (String) url.second;
        INetworkApi iNetworkApi = (INetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str).needCommonParams(microAppRequest.isNeedAddCommonParam()).build().create(INetworkApi.class);
        if (iNetworkApi != null) {
            SsResponse<String> ssResponseExecute = iNetworkApi.postMultiPart(-1, str2, linkedHashMap, map, arrayList).execute();
            microAppResponse.setCode(ssResponseExecute.code());
            microAppResponse.setMessage(ssResponseExecute.raw().getReason());
            microAppResponse.setData(ssResponseExecute.body());
        }
        return microAppResponse;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ff, code lost:
    
        if (r9.equals("HEAD") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0112, code lost:
    
        if (r9.equals("GET") == false) goto L24;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x00cf. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013b  */
    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppResponse doRequest(com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppRequest r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.NetWorkImpl.doRequest(com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppRequest):com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppResponse");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend
    public final void putCommonParams(Map<String, String> map, boolean z) {
        NetUtil.putCommonParams(map, z);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend
    public final String executeGet(int i, String str) throws Throwable {
        try {
            return ((NetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).needCommonParams(true).build().create(NetApi.class)).doGet(i, str).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.net1", "exeg", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e.getCause();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend
    public final MicroAppFileResponse downloadFile(MicroAppFileRequest microAppFileRequest, IMpDownloadListener iMpDownloadListener) {
        ArrayList arrayList;
        File file = new File(microAppFileRequest.getTargetFileDir(), microAppFileRequest.getTargetFileName());
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        MicroAppFileResponse microAppFileResponse = new MicroAppFileResponse();
        try {
            a aVar = new a(iMpDownloadListener);
            if (microAppFileRequest.getHeaders() != null && !microAppFileRequest.getHeaders().isEmpty()) {
                arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : microAppFileRequest.getHeaders().entrySet()) {
                    arrayList.add(new Header(entry.getKey(), entry.getValue()));
                }
            } else {
                arrayList = null;
            }
            boolean zLIZ = LIZ(microAppFileRequest.getUrl(), microAppFileRequest.getTargetFileDir(), microAppFileRequest.getTargetFileName(), aVar, arrayList, microAppFileResponse, microAppFileRequest.isNeedAddCommonParam());
            if (file.exists() && zLIZ) {
                microAppFileResponse.setDownloadedFile(file);
                return microAppFileResponse;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.net1", "dowfi", "java/lang/Exception", ProfileManager.VERSION);
            microAppFileResponse.setMessage(e.getMessage());
            microAppFileResponse.setThrowable(e);
        }
        return microAppFileResponse;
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

    public static void LIZIZ(BaseHttpRequestInfo baseHttpRequestInfo, List list, RequestContext requestContext, Exception exc) {
        String value = null;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Header header = (Header) it.next();
                        if ("x-net-info.remoteaddr".equalsIgnoreCase(header.getName())) {
                            value = header.getValue();
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.dep1.net1", "gouip", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
        if (StringUtils.isEmpty(value)) {
            value = requestContext.remoteIp;
        }
        if (StringUtils.isEmpty(value)) {
            value = RetrofitUtils.getHostAddress(exc);
        }
        if (!StringUtils.isEmpty(value) && baseHttpRequestInfo != null) {
            baseHttpRequestInfo.remoteIp = value;
            T t2 = baseHttpRequestInfo.reqContext;
            if (t2 != 0) {
                t2.remoteIp = value;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f8 A[Catch: all -> 0x0203, TRY_ENTER, TRY_LEAVE, TryCatch #17 {all -> 0x0203, blocks: (B:128:0x01f8, B:103:0x01aa, B:104:0x01b1, B:105:0x01b2, B:106:0x01cc), top: B:210:0x00b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0232 A[Catch: all -> 0x0250, TryCatch #25 {all -> 0x0250, blocks: (B:133:0x022c, B:135:0x0232, B:137:0x0236, B:139:0x0241, B:143:0x0249), top: B:225:0x022c }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0249 A[Catch: all -> 0x0250, TRY_ENTER, TRY_LEAVE, TryCatch #25 {all -> 0x0250, blocks: (B:133:0x022c, B:135:0x0232, B:137:0x0236, B:139:0x0241, B:143:0x0249), top: B:225:0x022c }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0267 A[Catch: all -> 0x028e, TryCatch #22 {all -> 0x028e, blocks: (B:126:0x01ef, B:131:0x0205, B:141:0x0245, B:150:0x025c, B:152:0x0267, B:154:0x026f, B:155:0x0271, B:157:0x0277, B:158:0x0280), top: B:219:0x01ef }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02ae A[Catch: all -> 0x02c0, TryCatch #14 {all -> 0x02c0, blocks: (B:174:0x02a7, B:176:0x02ae, B:177:0x02b0, B:178:0x02b1), top: B:205:0x02a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02b1 A[Catch: all -> 0x02c0, TRY_LEAVE, TryCatch #14 {all -> 0x02c0, blocks: (B:174:0x02a7, B:176:0x02ae, B:177:0x02b0, B:178:0x02b1), top: B:205:0x02a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x022c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r38v0, types: [com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppFileResponse, com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppResponse] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r33, java.lang.String r34, java.lang.String r35, com.ss.android.ugc.aweme.miniapp_impl.dependImpl.NetWorkImpl.a r36, java.util.List r37, com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppFileResponse r38, boolean r39) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.NetWorkImpl.LIZ(java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.miniapp_impl.dependImpl.NetWorkImpl$a, java.util.List, com.ss.android.ugc.aweme.miniapp_api.model.net.MicroAppFileResponse, boolean):boolean");
    }
}
