package com.ss.android.socialbase.downloader.core.module;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpResponse;
import com.ss.android.socialbase.downloader.network.AbsDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadHttpUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class BaseDownloadNetworkModule extends AbsDownloadModule implements IDownloadRunnableCallback {
    @Override // com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback
    public void handleFirstConnection(String str, IDownloadHeadHttpConnection iDownloadHeadHttpConnection, long j) {
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) {
    }

    private void resetDownloadInfo() throws JSONException {
        DownloadUtils.deleteAllDownloadFiles(this.mDownloadInfo);
        this.mCommonParams.mNeedCheckIfModified = false;
        this.mDownloadInfo.resetDataForEtagEndure("");
        this.mDownloadCache.updateDownloadInfo(this.mDownloadInfo);
    }

    @Override // com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback
    public boolean onProgress(long j) {
        return this.mStatusHandler.onProgress(j);
    }

    @Override // com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback
    public void onReceiveHeader(List<Pair<String, String>> list) {
        this.mStatusHandler.onReceiveHeader(list);
    }

    @Override // com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback
    public void onReceiveRequestLog(String str) {
        this.mStatusHandler.onReceiveRequestLog(str);
    }

    public void closeConnection(final IDownloadHttpConnection iDownloadHttpConnection) {
        if (iDownloadHttpConnection == null) {
            return;
        }
        DownloadComponentManager.submitIOTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IDownloadHttpConnection iDownloadHttpConnection2 = iDownloadHttpConnection;
                if (iDownloadHttpConnection2 == null) {
                    return;
                }
                try {
                    iDownloadHttpConnection2.end();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.BaseDownloadNetworkModule$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }, true);
    }

    private void setMaxAge(HttpResponse httpResponse) throws JSONException {
        if (!TextUtils.isEmpty(httpResponse.getCacheControl()) && httpResponse.getMaxAge() > 0) {
            this.mDownloadInfo.setCacheExpiredTime(System.currentTimeMillis() + (httpResponse.getMaxAge() * 1000));
        }
    }

    @Override // com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback
    public void onReceiveData(byte[] bArr, int i) {
        this.mStatusHandler.onReceiveData(bArr, i);
    }

    public void handleResponseCodeError(String str, Throwable th) throws JSONException, BaseException {
        resetDownloadInfo();
        throw new BaseException(1089, str, th);
    }

    public boolean hasRunNetworkProceed(IDownloadModuleChain iDownloadModuleChain, boolean z) {
        DownloadCommonParams downloadCommonParams = this.mCommonParams;
        if (downloadCommonParams.mHasRunNetworkModule) {
            iDownloadModuleChain.proceed();
            return true;
        }
        downloadCommonParams.mHasRunNetworkModule = z;
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback
    public void checkMaxBytes(long j, int i) {
        if (j > 0 && i > 0 && j > i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Current Bytes:");
            sb.append(j);
            sb.append("Limit bytes:");
            sb.append(i);
            throw new BaseException(1088, StringBuilderCache.release(sb));
        }
    }

    private void setHttpResponseStatus(IDownloadHttpConnection iDownloadHttpConnection, int i) {
        String responseHeaderField;
        if (iDownloadHttpConnection == null) {
            return;
        }
        try {
            this.mDownloadInfo.setHttpStatusCode(i);
            this.mDownloadInfo.setHttpStatusMessage(DownloadHttpUtils.httpCodeToMessage(i));
            List<String> accessHttpHeaderKeys = this.mDownloadInfo.getAccessHttpHeaderKeys();
            if (accessHttpHeaderKeys != null && !accessHttpHeaderKeys.isEmpty()) {
                HashMap map = new HashMap();
                for (String str : accessHttpHeaderKeys) {
                    if (str != null && (responseHeaderField = iDownloadHttpConnection.getResponseHeaderField(str)) != null) {
                        map.put(str, responseHeaderField);
                    }
                }
                if (!map.isEmpty()) {
                    this.mDownloadInfo.setHttpHeaders(map);
                }
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.BaseDownloadNetworkModule", "setHttpResponseStatus", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            } finally {
                this.mDownloadInfo.setHttpStatusCode(-1);
                this.mDownloadInfo.setHttpStatusMessage("");
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback
    public void onReceiveSegmentData(long j, byte[] bArr, int i) {
        this.mStatusHandler.onReceiveSegmentData(j, bArr, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.ss.android.socialbase.downloader.model.HttpHeader> buildRequestHeader(long r15, long r17, boolean r19) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule.buildRequestHeader(long, long, boolean):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0081 A[Catch: all -> 0x012b, TRY_ENTER, TryCatch #3 {all -> 0x012b, blocks: (B:20:0x0081, B:22:0x0089, B:23:0x008e, B:25:0x009c, B:26:0x00a4, B:27:0x00a9, B:35:0x00ba, B:38:0x00cb, B:37:0x00c2, B:39:0x00de, B:43:0x00e8, B:45:0x00ec, B:47:0x00f5, B:48:0x00fa, B:49:0x00ff, B:51:0x0102, B:56:0x0111, B:57:0x0116, B:59:0x0121, B:60:0x012a), top: B:74:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.socialbase.downloader.network.IDownloadHttpConnection sendRequest(java.lang.String r25, java.util.List<com.ss.android.socialbase.downloader.model.HttpHeader> r26, long r27) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule.sendRequest(java.lang.String, java.util.List, long):com.ss.android.socialbase.downloader.network.IDownloadHttpConnection");
    }

    public void handleResponseHeader(String str, long j, IDownloadHttpConnection iDownloadHttpConnection) {
        long endOffset;
        try {
            HttpResponse httpResponse = new HttpResponse(str, iDownloadHttpConnection);
            int i = httpResponse.responseCode;
            String contentType = httpResponse.getContentType();
            if (TextUtils.isEmpty(this.mDownloadInfo.getMimeType()) && !TextUtils.isEmpty(contentType)) {
                this.mDownloadInfo.setMimeType(contentType);
            }
            this.mDownloadInfo.setSupportPartial(httpResponse.acceptPartial());
            String etag = httpResponse.getEtag();
            if (!TextUtils.isEmpty(etag)) {
                this.mDownloadInfo.seteTag(etag);
            }
            String lastModified = httpResponse.getLastModified();
            if (!TextUtils.isEmpty(lastModified)) {
                this.mDownloadInfo.setLastModified(lastModified);
            }
            this.mDownloadInfo.setContentEncoding(httpResponse.getContentEncoding());
            if ("gzip".equalsIgnoreCase(this.mDownloadInfo.getContentEncoding())) {
                this.mDownloadInfo.setIgnoreDataVerify(true);
            }
            setMaxAge(httpResponse);
            if (Logger.debugScene(this.mDownloadInfo)) {
                DownloadInfo downloadInfo = this.mDownloadInfo;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ResponseCode=");
                sb.append(i);
                sb.append(" last_modified=");
                sb.append(lastModified);
                sb.append(" CACHE_CONTROL=");
                sb.append(httpResponse.getCacheControl());
                sb.append(" max-age=");
                sb.append(httpResponse.getMaxAge());
                sb.append(" isDeleteCacheIfCheckFailed=");
                sb.append(this.mDownloadInfo.isDeleteCacheIfCheckFailed());
                Logger.taskDebug("AbsDownloadNetworkModule", downloadInfo, "handleResponseHeader", StringBuilderCache.release(sb));
                DownloadInfo downloadInfo2 = this.mDownloadInfo;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" cur=");
                sb2.append(lastModified);
                sb2.append(" before=");
                sb2.append(this.mDownloadInfo.getLastModified());
                sb2.append(" cur=");
                sb2.append(httpResponse.getTotalLength());
                sb2.append(" before=");
                sb2.append(this.mDownloadInfo.getTotalBytes());
                Logger.taskDebug("AbsDownloadNetworkModule", downloadInfo2, "handleResponseHeader", StringBuilderCache.release(sb2));
            }
            if (iDownloadHttpConnection instanceof AbsDownloadHttpConnection) {
                String redirectPartialUrlResults = ((AbsDownloadHttpConnection) iDownloadHttpConnection).getRedirectPartialUrlResults();
                if (!TextUtils.isEmpty(redirectPartialUrlResults)) {
                    this.mDownloadInfo.setRedirectPartialUrlResults(redirectPartialUrlResults);
                }
            }
            if (!httpResponse.isChunked()) {
                String contentRange = httpResponse.getContentRange();
                if (Logger.debugScene(this.mDownloadInfo)) {
                    DownloadInfo downloadInfo3 = this.mDownloadInfo;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ContentRange:");
                    sb3.append(contentRange);
                    Logger.taskDebug("AbsDownloadNetworkModule", downloadInfo3, "handleResponseHeader", StringBuilderCache.release(sb3));
                }
                if (!TextUtils.isEmpty(contentRange)) {
                    endOffset = DownloadHelper.parseContentRangeOfInstanceLength(contentRange);
                    if (Logger.debugScene(this.mDownloadInfo)) {
                        DownloadInfo downloadInfo4 = this.mDownloadInfo;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("TotalLength:");
                        sb4.append(endOffset);
                        Logger.taskDebug("AbsDownloadNetworkModule", downloadInfo4, "handleResponseHeader", StringBuilderCache.release(sb4));
                    }
                } else {
                    endOffset = j + httpResponse.getContentLength();
                    if (Logger.debugScene(this.mDownloadInfo)) {
                        DownloadInfo downloadInfo5 = this.mDownloadInfo;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("TotalLength2:");
                        sb5.append(endOffset);
                        Logger.taskDebug("AbsDownloadNetworkModule", downloadInfo5, "handleResponseHeader", StringBuilderCache.release(sb5));
                    }
                }
            } else {
                this.mDownloadInfo.setXTotalBytes(httpResponse.getXContentLength());
                endOffset = -1;
            }
            if (this.mDownloadInfo.getStartOffset() > 0 || this.mDownloadInfo.getEndOffset() >= 0) {
                if (this.mDownloadInfo.getStartOffset() >= 0 && this.mDownloadInfo.getEndOffset() < endOffset && (this.mDownloadInfo.getEndOffset() < 0 || this.mDownloadInfo.getStartOffset() <= this.mDownloadInfo.getEndOffset())) {
                    if (this.mDownloadInfo.getEndOffset() < 0) {
                        endOffset -= this.mDownloadInfo.getStartOffset();
                    } else {
                        endOffset = (this.mDownloadInfo.getEndOffset() - this.mDownloadInfo.getStartOffset()) + 1;
                    }
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("startOffset = ");
                    sb6.append(this.mDownloadInfo.getStartOffset());
                    sb6.append(", endOffset = ");
                    sb6.append(this.mDownloadInfo.getEndOffset());
                    sb6.append(", totalLength = ");
                    sb6.append(endOffset);
                    throw new BaseException(1084, StringBuilderCache.release(sb6));
                }
            }
            if (!TextUtils.isEmpty(this.mDownloadInfo.getTaskKey()) && this.mDownloadInfo.getTotalBytes() > 0 && endOffset != this.mDownloadInfo.getTotalBytes()) {
                handleResponseCodeError("file totalLength changed", null);
            }
            if (checkTaskFinishByUser()) {
                return;
            }
            if (this.mDownloadInfo.getExpectFileLength() > 0 && this.mSetting.optInt("force_check_file_length") == 1 && this.mDownloadInfo.getExpectFileLength() != endOffset) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("expectFileLength = ");
                sb7.append(this.mDownloadInfo.getExpectFileLength());
                sb7.append(" , totalLength = ");
                sb7.append(endOffset);
                throw new BaseException(1070, StringBuilderCache.release(sb7));
            }
            if (!DownloadMimeTypeInterceptModule.checkGlobalIntercept(this.mDownloadInfo)) {
                this.mStatusHandler.onFirstConnectionSuccessed(endOffset, etag, this.mDownloadInfo.getName());
                return;
            }
            throw new BaseException(1083, "download global intercept");
        } catch (BaseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.co.mod.BaseDownloadNetworkModule", "handleResponseHeader", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
            throw e;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.BaseDownloadNetworkModule", "handleResponseHeader", "java/lang/Throwable", ProfileManager.VERSION);
            DownloadHelper.parseException(th, "handleResponseHeader");
        }
    }
}
