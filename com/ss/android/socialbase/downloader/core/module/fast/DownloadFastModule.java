package com.ss.android.socialbase.downloader.core.module.fast;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.RunStatus;
import com.ss.android.socialbase.downloader.core.DownloadSingleResponseHandler;
import com.ss.android.socialbase.downloader.core.IDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule;
import com.ss.android.socialbase.downloader.core.module.DownloadCommonParams;
import com.ss.android.socialbase.downloader.downloader.IDownloadCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadCache;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.model.HttpResponse;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes35.dex */
public class DownloadFastModule extends BaseDownloadNetworkModule {
    public DownloadSingleResponseHandler mDownloadResponseHandler;
    public IDownloadHttpConnection mHttpConnection;

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void cancel() {
        DownloadSingleResponseHandler downloadSingleResponseHandler = this.mDownloadResponseHandler;
        if (downloadSingleResponseHandler != null) {
            downloadSingleResponseHandler.cancel();
        } else {
            closeConnection(this.mHttpConnection);
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void pause() {
        DownloadSingleResponseHandler downloadSingleResponseHandler = this.mDownloadResponseHandler;
        if (downloadSingleResponseHandler != null) {
            downloadSingleResponseHandler.pause();
        } else {
            closeConnection(this.mHttpConnection);
        }
    }

    private boolean checkFileExists() {
        if (new DownloadFile(this.mDownloadInfo.getSavePath(), this.mDownloadInfo.getName()).exists()) {
            DownloadCommonParams downloadCommonParams = this.mCommonParams;
            downloadCommonParams.mRunStatus = RunStatus.RUN_STATUS_END_RIGHT_NOW;
            downloadCommonParams.mDownloadInfo.setCacheExistsInDownloading(true);
            return true;
        }
        return false;
    }

    private void doDownload() throws BaseException {
        String connectionUrl = this.mDownloadInfo.getConnectionUrl();
        IDownloadHttpConnection iDownloadHttpConnectionSendRequest = sendRequest(connectionUrl, buildRequestHeader());
        this.mHttpConnection = iDownloadHttpConnectionSendRequest;
        handleResponseHeader(connectionUrl, iDownloadHttpConnectionSendRequest);
        if (checkTaskFinishByUser()) {
            return;
        }
        DownloadSingleResponseHandler downloadSingleResponseHandler = new DownloadSingleResponseHandler(this.mCommonParams, this.mHttpConnection, 0L, this.mDownloadInfo.getTotalBytes(), this);
        this.mDownloadResponseHandler = downloadSingleResponseHandler;
        downloadSingleResponseHandler.handleResponse();
    }

    public List<HttpHeader> buildRequestHeader() {
        boolean z;
        List<HttpHeader> extraHeaders = this.mDownloadInfo.getExtraHeaders();
        ArrayList arrayList = new ArrayList();
        String str = "gzip";
        if (extraHeaders != null) {
            z = false;
            for (HttpHeader httpHeader : extraHeaders) {
                if (httpHeader != null) {
                    if ("Accept-Encoding".equalsIgnoreCase(httpHeader.getName()) && "gzip".equalsIgnoreCase(httpHeader.getValue())) {
                        z = true;
                    } else {
                        arrayList.add(httpHeader);
                    }
                }
            }
        } else {
            z = false;
        }
        if (!z) {
            str = "identity";
        }
        arrayList.add(new HttpHeader("Accept-Encoding", str));
        int iOptInt = this.mSetting.optInt("ttnet_proto_type", 0);
        if (iOptInt > 0) {
            arrayList.add(new HttpHeader("x-ttnet-http-proto-type", String.valueOf(iOptInt)));
        }
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public IDownloadModule init(DownloadCommonParams downloadCommonParams) {
        if (!downloadCommonParams.mDownloadInfo.isFastDownload()) {
            return null;
        }
        IDownloadCache iDownloadCache = downloadCommonParams.mDownloadCache;
        if (iDownloadCache instanceof DefaultDownloadCache) {
            downloadCommonParams.mDownloadCache = ((DefaultDownloadCache) iDownloadCache).getDownloadCache();
        }
        super.init(downloadCommonParams);
        return this;
    }

    @Override // com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadFastModule", this.mDownloadInfo, "proceed", "Run");
        }
        if (!hasRunNetworkProceed(iDownloadModuleChain, true) && !checkTaskFinishByUser() && !checkFileExists()) {
            try {
                doDownload();
                closeConnection(this.mHttpConnection);
                iDownloadModuleChain.proceed();
            } catch (Throwable th) {
                closeConnection(this.mHttpConnection);
                throw th;
            }
        }
    }

    public void handleResponseHeader(String str, IDownloadHttpConnection iDownloadHttpConnection) throws BaseException {
        long contentLength;
        try {
            HttpResponse httpResponse = new HttpResponse(str, iDownloadHttpConnection);
            String contentType = httpResponse.getContentType();
            if (TextUtils.isEmpty(this.mDownloadInfo.getMimeType()) && !TextUtils.isEmpty(contentType)) {
                this.mDownloadInfo.setMimeType(contentType);
            }
            this.mDownloadInfo.setContentEncoding(httpResponse.getContentEncoding());
            if ("gzip".equalsIgnoreCase(this.mDownloadInfo.getContentEncoding())) {
                this.mDownloadInfo.setIgnoreDataVerify(true);
            }
            if (!httpResponse.isChunked()) {
                String contentRange = httpResponse.getContentRange();
                if (!TextUtils.isEmpty(contentRange)) {
                    contentLength = DownloadHelper.parseContentRangeOfInstanceLength(contentRange);
                } else {
                    contentLength = httpResponse.getContentLength();
                }
            } else {
                this.mDownloadInfo.setXTotalBytes(httpResponse.getXContentLength());
                contentLength = -1;
            }
            if (Logger.debugScene(this.mDownloadInfo)) {
                DownloadInfo downloadInfo = this.mDownloadInfo;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("totalLength:");
                sb.append(contentLength);
                Logger.taskDebug("DownloadFastModule", downloadInfo, "handleResponseHeader", StringBuilderCache.release(sb));
            }
            if (checkTaskFinishByUser()) {
                return;
            }
            this.mDownloadInfo.setCurBytes(0L);
            this.mStatusHandler.onFirstConnectionSuccessed(contentLength, null, this.mDownloadInfo.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.fast.DownloadFastModule", "handleResponseHeader", "java/lang/Throwable", ProfileManager.VERSION);
            DownloadHelper.parseException(th, "handleResponseHeader");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:19:0x0061, B:22:0x0072, B:21:0x0069, B:24:0x0087), top: B:32:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:19:0x0061, B:22:0x0072, B:21:0x0069, B:24:0x0087), top: B:32:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.socialbase.downloader.network.IDownloadHttpConnection sendRequest(java.lang.String r15, java.util.List<com.ss.android.socialbase.downloader.model.HttpHeader> r16) {
        /*
            r14 = this;
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "senre"
            java.lang.String r2 = "c.s.a.soc26.dow.co.mod.fast.DownloadFastModule"
            r9 = 0
            com.ss.android.socialbase.downloader.model.DownloadInfo r0 = r14.mDownloadInfo     // Catch: java.lang.Throwable -> L3f
            boolean r6 = r0.isNeedDefaultHttpServiceBackUp()     // Catch: java.lang.Throwable -> L3f
            com.ss.android.socialbase.downloader.model.DownloadInfo r0 = r14.mDownloadInfo     // Catch: java.lang.Throwable -> L3f
            int r7 = r0.getMaxBytes()     // Catch: java.lang.Throwable -> L3f
            com.ss.android.socialbase.downloader.setting.DownloadSetting r1 = r14.mSetting     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = "net_lib_strategy"
            int r11 = r1.optInt(r0)     // Catch: java.lang.Throwable -> L3f
            r12 = 0
            com.ss.android.socialbase.downloader.model.DownloadInfo r13 = r14.mDownloadInfo     // Catch: java.lang.Throwable -> L3f
            r10 = r16
            r8 = r15
            com.ss.android.socialbase.downloader.network.IDownloadHttpConnection r8 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.downloadWithConnection(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L3f
            if (r8 == 0) goto L2e
            int r7 = r8.getResponseCode()     // Catch: java.lang.Throwable -> L3d
            goto L55
        L2e:
            com.ss.android.socialbase.downloader.exception.BaseException r6 = new com.ss.android.socialbase.downloader.exception.BaseException     // Catch: java.lang.Throwable -> L3d
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L3d
            java.lang.String r0 = "Connection is null"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3d
            r0 = 1022(0x3fe, float:1.432E-42)
            r6.<init>(r0, r1)     // Catch: java.lang.Throwable -> L3d
            throw r6     // Catch: java.lang.Throwable -> L3d
        L3d:
            r1 = move-exception
            goto L41
        L3f:
            r1 = move-exception
            r8 = r9
        L41:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r4, r5)
            java.lang.Class<com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService> r0 = com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService.class
            java.lang.Object r0 = com.ss.android.socialbase.downloader.service.DownloadServiceManager.getService(r0)
            com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService r0 = (com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService) r0
            com.ss.android.socialbase.downloader.downloader.ITTNetHandler r0 = r0.getTTNetHandler()
            int r7 = r0.getResponseCode(r1)
            r9 = r1
        L55:
            if (r7 <= 0) goto L85
            r0 = 200(0xc8, float:2.8E-43)
            if (r7 < r0) goto L5f
            r0 = 300(0x12c, float:4.2E-43)
            if (r7 < r0) goto L85
        L5f:
            if (r9 == 0) goto L69
            java.lang.String r0 = "sendRequest"
            com.ss.android.socialbase.downloader.exception.DownloadTTNetException r6 = com.ss.android.socialbase.downloader.utils.DownloadHelper.getTTNetException(r9, r0)     // Catch: java.lang.Throwable -> L8d
            if (r6 != 0) goto L72
        L69:
            com.ss.android.socialbase.downloader.exception.DownloadTTNetException r6 = new com.ss.android.socialbase.downloader.exception.DownloadTTNetException     // Catch: java.lang.Throwable -> L8d
            int r1 = r7 + 2000
            java.lang.String r0 = "Status Error"
            r6.<init>(r1, r0)     // Catch: java.lang.Throwable -> L8d
        L72:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = "Http Status Error: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L8d
            r1.append(r7)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L8d
            r14.handleResponseCodeError(r0, r6)     // Catch: java.lang.Throwable -> L8d
        L85:
            if (r9 == 0) goto L97
            java.lang.String r0 = "DoConnect"
            com.ss.android.socialbase.downloader.utils.DownloadHelper.parseException(r9, r0)     // Catch: java.lang.Throwable -> L8d
            return r8
        L8d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            if (r8 == 0) goto L96
            r8.end()
        L96:
            throw r0
        L97:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.core.module.fast.DownloadFastModule.sendRequest(java.lang.String, java.util.List):com.ss.android.socialbase.downloader.network.IDownloadHttpConnection");
    }
}
