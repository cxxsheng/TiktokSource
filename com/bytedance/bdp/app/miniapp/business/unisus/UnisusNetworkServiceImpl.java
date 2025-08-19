package com.bytedance.bdp.app.miniapp.business.unisus;

import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.download.BdpDownloadCallback;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.appbase.network.mime.ByteArrayRequestBody;
import com.bytedance.bdp.appbase.network.request.BdpRequestCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileService;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileTask;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.proto.network.DownloadDataRequest;
import com.bytedance.unisus.proto.network.DownloadFileRequest;
import com.bytedance.unisus.proto.network.NetworkError;
import com.bytedance.unisus.proto.network.NetworkMetric;
import com.bytedance.unisus.proto.network.NetworkRequest;
import com.bytedance.unisus.proto.network.NetworkResponse;
import com.bytedance.unisus.uniservice.network.UnisusNetworkDownloadDataListener;
import com.bytedance.unisus.uniservice.network.UnisusNetworkDownloadFileListener;
import com.bytedance.unisus.uniservice.network.UnisusNetworkRequestListener;
import com.bytedance.unisus.uniservice.network.UnisusNetworkService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class UnisusNetworkServiceImpl extends UnisusNetworkService {
    public final Context LIZ;
    public final Lazy LIZIZ;

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkRequest.TagType.values().length];
            try {
                iArr[NetworkRequest.TagType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.uni3.UnisusNetworkServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[NetworkRequest.TagType.AUTO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.bu.uni3.UnisusNetworkServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[NetworkRequest.TagType.MANUAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.bu.uni3.UnisusNetworkServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        new Companion();
    }

    public UnisusNetworkServiceImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(41));
    }

    public final NetworkError buildNetworkError(Throwable th) {
        int iBuildNativeErrorCode = BdpRequestHelper.INSTANCE.buildNativeErrorCode(th);
        String message = th.getMessage();
        if (message == null) {
            message = th.toString();
        }
        if (iBuildNativeErrorCode == -1) {
            return new NetworkError(NetworkError.ErrorType.UNKNOWN_EXCEPTION, 0, message);
        }
        return new NetworkError(NetworkError.ErrorType.TTNET_ERROR, iBuildNativeErrorCode, message);
    }

    @Override // com.bytedance.unisus.uniservice.network.UnisusNetworkService
    public void downloadData(DownloadDataRequest params, final UnisusNetworkDownloadDataListener listener) {
        BdpRequestType bdpRequestType;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BdpLogger.i("UnisusNetworkServiceImpl", "downloadData");
        String str = params.url;
        BdpFromSource bdpFromSourceFrom = BdpFromSource.Companion.from(params.from);
        if (bdpFromSourceFrom == null) {
            bdpFromSourceFrom = BdpFromSource.unisus;
        }
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(str, bdpFromSourceFrom);
        String strName = params.methodType.name();
        byte[] bArr = params.body;
        ByteArrayRequestBody byteArrayRequestBody = null;
        if (bArr != null) {
            byteArrayRequestBody = new ByteArrayRequestBody(null, bArr, null);
        }
        builder.method(strName, byteArrayRequestBody);
        builder.setHeaders(params.headers);
        builder.addBdpCommonParams(params.requestOptions.needCommonParams);
        builder.addHostCommonParams(params.requestOptions.needCommonParams);
        builder.responseStreaming(true);
        if (params.engineType == NetworkRequest.EngineType.TTNET) {
            bdpRequestType = BdpRequestType.HOST;
        } else {
            bdpRequestType = BdpRequestType.OK;
        }
        builder.requestLibType(bdpRequestType);
        builder.connectTimeOut(20000L);
        builder.writeTimeOut(params.timeout);
        builder.readTimeOut(params.timeout);
        builder.get();
        try {
            BdpNetworkManager.Companion.with(this.LIZ).queueRequest(builder.build(), new BdpRequestCallback() { // from class: com.bytedance.bdp.app.miniapp.business.unisus.UnisusNetworkServiceImpl.downloadData.1
                @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
                public void onCancel(int i, BdpNetRequest request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                }

                @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
                public void onStart(int i) {
                    listener.onDownloadStart();
                }

                /* JADX WARN: Removed duplicated region for block: B:29:0x0064 A[PHI: r4
                  0x0064: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:26:0x005e, B:28:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onFinish(int r11, com.bytedance.bdp.appbase.network.BdpNetRequest r12, com.bytedance.bdp.appbase.network.BdpNetResponse r13) {
                    /*
                        r10 = this;
                        java.lang.String r7 = "1"
                        java.lang.String r6 = "ofin1"
                        java.lang.String r5 = "c.b.bd.ap.m.bu.uni3.UnisusNetworkServiceImpl$downloadData$1"
                        java.lang.String r0 = "request"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        java.lang.String r0 = "response"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                        com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody r1 = r13.getBody()
                        boolean r0 = r13.isSuccessful()
                        if (r0 == 0) goto L58
                        if (r1 == 0) goto L60
                        r0 = 4096(0x1000, float:5.74E-42)
                        byte[] r9 = new byte[r0]
                        java.io.InputStream r8 = r1.getRealStream()
                        com.bytedance.unisus.uniservice.network.UnisusNetworkDownloadDataListener r4 = r1
                        com.bytedance.bdp.app.miniapp.business.unisus.UnisusNetworkServiceImpl r3 = r2
                    L28:
                        r2 = 0
                        int r1 = r8.read(r9)     // Catch: java.io.IOException -> L38 java.lang.Throwable -> L49
                        if (r1 <= 0) goto L34
                        r0 = 0
                        r4.onDownloadDataArrived(r9, r0, r1)     // Catch: java.io.IOException -> L38 java.lang.Throwable -> L49
                        goto L28
                    L34:
                        r4.onDownloadSuccess()     // Catch: java.io.IOException -> L38 java.lang.Throwable -> L49
                        goto L45
                    L38:
                        r1 = move-exception
                        java.lang.String r0 = "java/io/IOException"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)     // Catch: java.lang.Throwable -> L49
                        com.bytedance.unisus.proto.network.NetworkError r0 = r3.buildNetworkError(r1)     // Catch: java.lang.Throwable -> L49
                        r4.onDownloadFail(r0)     // Catch: java.lang.Throwable -> L49
                    L45:
                        kotlin.io.CloseableKt.closeFinally(r8, r2)
                        return
                    L49:
                        r1 = move-exception
                        java.lang.String r0 = "java/lang/Throwable"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)     // Catch: java.lang.Throwable -> L50
                        throw r1     // Catch: java.lang.Throwable -> L52
                    L50:
                        r0 = move-exception
                        goto L54
                    L52:
                        r0 = move-exception
                        r2 = r1
                    L54:
                        kotlin.io.CloseableKt.closeFinally(r8, r2)
                        throw r0
                    L58:
                        if (r1 == 0) goto L60
                        java.lang.String r4 = r1.stringBody()
                        if (r4 != 0) goto L64
                    L60:
                        java.lang.String r4 = ""
                        if (r1 == 0) goto L67
                    L64:
                        r1.safeClose()
                    L67:
                        com.bytedance.unisus.uniservice.network.UnisusNetworkDownloadDataListener r3 = r1
                        com.bytedance.unisus.proto.network.NetworkError r2 = new com.bytedance.unisus.proto.network.NetworkError
                        com.bytedance.unisus.proto.network.NetworkError$ErrorType r1 = com.bytedance.unisus.proto.network.NetworkError.ErrorType.BAD_RESPONSE_STATUS
                        int r0 = r13.getCode()
                        r2.<init>(r1, r0, r4)
                        r3.onDownloadFail(r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.business.unisus.UnisusNetworkServiceImpl.AnonymousClass1.onFinish(int, com.bytedance.bdp.appbase.network.BdpNetRequest, com.bytedance.bdp.appbase.network.BdpNetResponse):void");
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.uni3.uni36", "dowd", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("UnisusNetworkServiceImpl", "downloadData", th);
            listener.onDownloadFail(buildNetworkError(th));
        }
    }

    @Override // com.bytedance.unisus.uniservice.network.UnisusNetworkService
    public void request(NetworkRequest req, final UnisusNetworkRequestListener listener) {
        Boolean bool;
        BdpRequestType bdpRequestType;
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BdpLogger.i("UnisusNetworkServiceImpl", "request", req.url);
        Uri.Builder builderBuildUpon = Uri.parse(req.url).buildUpon();
        Iterator<T> it = req.query.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        int i = WhenMappings.$EnumSwitchMapping$0[req.tagType.ordinal()];
        ByteArrayRequestBody byteArrayRequestBody = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    bool = Boolean.FALSE;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                bool = Boolean.TRUE;
            }
        } else {
            bool = null;
        }
        if (req.engineType == NetworkRequest.EngineType.TTNET) {
            bdpRequestType = BdpRequestType.HOST;
        } else {
            bdpRequestType = BdpRequestType.OK;
        }
        byte[] bArr = req.body;
        if (bArr != null && bArr.length != 0) {
            Intrinsics.checkNotNull(bArr);
            byteArrayRequestBody = new ByteArrayRequestBody("", bArr, null);
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.build().toString()");
        BdpFromSource bdpFromSourceFrom = BdpFromSource.Companion.from(req.from);
        if (bdpFromSourceFrom == null) {
            bdpFromSourceFrom = BdpFromSource.unisus;
        }
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(string, bdpFromSourceFrom);
        builder.requestLibType(bdpRequestType);
        builder.setHeaders(req.headers);
        builder.method(req.methodType.name(), byteArrayRequestBody);
        builder.connectTimeOut(req.timeout);
        builder.readTimeOut(req.timeout);
        builder.writeTimeOut(req.timeout);
        builder.addBdpCommonParams(req.requestOptions.needCommonParams);
        builder.addHostCommonParams(req.requestOptions.needCommonParams);
        builder.dyeTagType(bool);
        BdpNetworkManager.Companion.with(this.LIZ).queueRequest(builder.build(), new BdpRequestCallback() { // from class: com.bytedance.bdp.app.miniapp.business.unisus.UnisusNetworkServiceImpl$request$callback$1
            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onStart(int i2) {
                BdpLogger.d("UnisusNetworkServiceImpl", "start", Integer.valueOf(i2));
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onCancel(int i2, BdpNetRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                BdpLogger.d("UnisusNetworkServiceImpl", "cancel", Integer.valueOf(i2));
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onFinish(int i2, BdpNetRequest request, final BdpNetResponse response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                BdpLogger.d("UnisusNetworkServiceImpl", "finish", response);
                final UnisusNetworkRequestListener unisusNetworkRequestListener = listener;
                BdpPool.postIOQuickly(new Runnable() { // from class: com.bytedance.bdp.app.miniapp.business.unisus.UnisusNetworkServiceImpl$request$callback$1$onFinish$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jContentLength;
                        byte[] bArrBytes;
                        NetworkResponse networkResponse = new NetworkResponse(0, 0L, null, new NetworkMetric(), MapsKt__MapsKt.emptyMap(), null);
                        networkResponse.statusCode = response.getCode();
                        BdpResponseBody body = response.getBody();
                        if (body != null) {
                            jContentLength = body.contentLength();
                        } else {
                            jContentLength = 0;
                        }
                        networkResponse.contentLength = jContentLength;
                        BdpResponseBody body2 = response.getBody();
                        if (body2 != null) {
                            bArrBytes = body2.bytes();
                        } else {
                            bArrBytes = null;
                        }
                        networkResponse.rawData = bArrBytes;
                        Throwable throwable = response.getThrowable();
                        if (throwable != null) {
                            int code = response.getCode();
                            String message = throwable.getMessage();
                            if (message == null) {
                                message = "error";
                            }
                            networkResponse.error = new NetworkError(NetworkError.ErrorType.NO_ERROR, code, message);
                        }
                        unisusNetworkRequestListener.onRequestComplete(networkResponse);
                    }
                });
            }
        });
    }

    @Override // com.bytedance.unisus.uniservice.network.UnisusNetworkService
    public void downloadFile(final DownloadFileRequest params, final UnisusNetworkDownloadFileListener listener) {
        BdpRequestType bdpRequestType;
        ByteArrayRequestBody byteArrayRequestBody;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        boolean z = true;
        BdpLogger.i("UnisusNetworkServiceImpl", "downloadFile");
        if (((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            BdpLogger.i("UnisusNetworkServiceImpl", "downloadFileByDownloader");
            BdpDownloadFileTask bdpDownloadFileTask = new BdpDownloadFileTask();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            bdpDownloadFileTask.setUrl(params.url);
            bdpDownloadFileTask.setSaveDir(params.saveDir);
            bdpDownloadFileTask.setTargetFileName(params.fileName);
            bdpDownloadFileTask.force(true);
            ((BdpDownloadFileService) BdpManager.getInst().getService(BdpDownloadFileService.class)).downloadFile(bdpDownloadFileTask, new BdpDownloadFileListener() { // from class: com.bytedance.bdp.app.miniapp.business.unisus.UnisusNetworkServiceImpl$downloadFileByDownloader$1
                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadActions(String action, BdpDownloadFileTask task, Object obj) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(task, "task");
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadCanceled(BdpDownloadFileTask task) {
                    Intrinsics.checkNotNullParameter(task, "task");
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadPaused(BdpDownloadFileTask task) {
                    Intrinsics.checkNotNullParameter(task, "task");
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadPrepared(BdpDownloadFileTask task) {
                    Intrinsics.checkNotNullParameter(task, "task");
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadStart(BdpDownloadFileTask task) {
                    Intrinsics.checkNotNullParameter(task, "task");
                    listener.onDownloadStart();
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadSuccess(BdpDownloadFileTask task) {
                    Intrinsics.checkNotNullParameter(task, "task");
                    BdpLogger.i("UnisusNetworkServiceImpl", "onDownloadSuccess");
                    listener.onDownloadSuccess();
                    BdpFromSource bdpFromSourceFrom = BdpFromSource.Companion.from(params.from);
                    if (bdpFromSourceFrom == null) {
                        bdpFromSourceFrom = BdpFromSource.unisus;
                    }
                    BdpRequestHelper.reportNetworkEvent(params.url, BdpRequestType.HOST.getValue(), bdpFromSourceFrom.getFrom(), CameraPositionSearchWaitTime.DEFAULT, objectRef.element, objectRef2.element, null, null);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onReceiveRequestLog(String requestLog, String str) {
                    Intrinsics.checkNotNullParameter(requestLog, "requestLog");
                    objectRef.element = requestLog;
                    objectRef2.element = str;
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadProgress(BdpDownloadFileTask task, long j, long j2) {
                    Intrinsics.checkNotNullParameter(task, "task");
                    listener.onDownloadProgress((j * 100) / j2);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadFailed(BdpDownloadFileTask task, String str, Throwable th) {
                    Throwable exc;
                    String str2;
                    Intrinsics.checkNotNullParameter(task, "task");
                    BdpRequestHelper bdpRequestHelper = BdpRequestHelper.INSTANCE;
                    String str3 = "";
                    if (th == null) {
                        if (str == null) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        exc = new Exception(str2);
                    } else {
                        exc = th;
                    }
                    int iBuildNativeErrorCode = bdpRequestHelper.buildNativeErrorCode(exc);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDownloadFailed, code: ");
                    sb.append(iBuildNativeErrorCode);
                    sb.append(", message: ");
                    sb.append(str);
                    sb.append(", throwable: ");
                    sb.append(th);
                    BdpLogger.e("UnisusNetworkServiceImpl", StringBuilderCache.release(sb));
                    UnisusNetworkDownloadFileListener unisusNetworkDownloadFileListener = listener;
                    NetworkError networkError = new NetworkError(NetworkError.ErrorType.NO_ERROR, 0, "");
                    networkError.errorCode = iBuildNativeErrorCode;
                    if (str != null) {
                        str3 = str;
                    }
                    networkError.errorMessage = str3;
                    unisusNetworkDownloadFileListener.onDownloadFail(networkError);
                    BdpFromSource bdpFromSourceFrom = BdpFromSource.Companion.from(params.from);
                    if (bdpFromSourceFrom == null) {
                        bdpFromSourceFrom = BdpFromSource.unisus;
                    }
                    BdpRequestHelper.reportNetworkEvent(params.url, BdpRequestType.HOST.getValue(), bdpFromSourceFrom.getFrom(), iBuildNativeErrorCode, objectRef.element, objectRef2.element, str, th);
                }
            });
            return;
        }
        BdpLogger.i("UnisusNetworkServiceImpl", "downloadFileByNetworkModule");
        Uri.Builder builderBuildUpon = Uri.parse(params.url).buildUpon();
        Iterator<T> it = params.query.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        if (params.engineType == NetworkRequest.EngineType.TTNET) {
            bdpRequestType = BdpRequestType.HOST;
        } else {
            bdpRequestType = BdpRequestType.OK;
        }
        byte[] bArr = params.body;
        if (bArr == null || bArr.length == 0) {
            z = false;
        }
        if (z) {
            Intrinsics.checkNotNull(bArr);
            byteArrayRequestBody = new ByteArrayRequestBody("", bArr, null);
        } else {
            byteArrayRequestBody = null;
        }
        String str = params.saveDir;
        String str2 = params.fileName;
        Intrinsics.checkNotNull(str2);
        File file = new File(str, str2);
        BdpFromSource bdpFromSourceFrom = BdpFromSource.Companion.from(params.from);
        if (bdpFromSourceFrom == null) {
            bdpFromSourceFrom = BdpFromSource.unisus;
        }
        BdpDownloadRequest.Builder builder = new BdpDownloadRequest.Builder(null, bdpFromSourceFrom);
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.toString()");
        builder.url(string);
        builder.requestLibType(bdpRequestType);
        builder.setHeaders(params.headers);
        builder.targetFile(file);
        builder.timeout(params.timeout);
        builder.addBdpCommonParams(params.requestOptions.needCommonParams);
        builder.addHostCommonParams(params.requestOptions.needCommonParams);
        if (byteArrayRequestBody != null) {
            builder.requestBody(byteArrayRequestBody);
        }
        BdpNetworkManager.Companion.with(this.LIZ).queueDownload(builder.build(), new BdpDownloadCallback() { // from class: com.bytedance.bdp.app.miniapp.business.unisus.UnisusNetworkServiceImpl$downloadFileByNetworkModule$callback$1
            @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
            public void onCancel(int i, BdpDownloadRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
            }

            @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
            public void onStart(int i) {
                listener.onDownloadStart();
            }

            @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
            public void onProgress(int i, long j, long j2) {
                listener.onDownloadProgress((j * 100) / j2);
            }

            @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
            public void onFinish(int i, BdpDownloadRequest request, BdpDownloadResponse response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful()) {
                    listener.onDownloadSuccess();
                    return;
                }
                UnisusNetworkDownloadFileListener unisusNetworkDownloadFileListener = listener;
                NetworkError networkError = new NetworkError(NetworkError.ErrorType.NO_ERROR, 0, "");
                networkError.errorCode = response.getCode();
                networkError.errorMessage = response.getMessage();
                unisusNetworkDownloadFileListener.onDownloadFail(networkError);
            }
        });
    }
}
