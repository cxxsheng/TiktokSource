package com.ss.android.socialbase.downloader.model;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;

/* loaded from: classes35.dex */
public class HttpResponse {
    public final IDownloadHeadHttpConnection connection;
    public long contentLength;
    public final int responseCode;
    public long totalLength;
    public final String url;

    public boolean isChunked() {
        return DownloadHelper.isChunkedTask(this.connection);
    }

    public boolean isResponseDataFromBegin() {
        return DownloadHelper.isResponseDataFromBegin(this.responseCode);
    }

    public boolean acceptPartial() {
        return DownloadHelper.canAcceptPartial(this.responseCode, this.connection.getResponseHeaderField("Accept-Ranges"));
    }

    public String getCacheControl() {
        return DownloadUtils.getRespHeadFieldIgnoreCase(this.connection, "Cache-Control");
    }

    public String getContentEncoding() {
        return DownloadUtils.getRespHeadFieldIgnoreCase(this.connection, "Content-Encoding");
    }

    public String getContentRange() {
        return DownloadUtils.getRespHeadFieldIgnoreCase(this.connection, "Content-Range");
    }

    public String getContentType() {
        return this.connection.getResponseHeaderField("Content-Type");
    }

    public String getEtag() {
        return this.connection.getResponseHeaderField("Etag");
    }

    public long getMaxAge() {
        return DownloadHelper.parserMaxAge(getCacheControl());
    }

    public long getContentLength() {
        if (this.contentLength <= 0) {
            this.contentLength = DownloadUtils.getContentLength(this.connection);
        }
        return this.contentLength;
    }

    public String getLastModified() {
        String respHeadFieldIgnoreCase = DownloadUtils.getRespHeadFieldIgnoreCase(this.connection, "last-modified");
        if (TextUtils.isEmpty(respHeadFieldIgnoreCase)) {
            return DownloadUtils.getRespHeadFieldIgnoreCase(this.connection, "Last-Modified");
        }
        return respHeadFieldIgnoreCase;
    }

    public long getTotalLength() {
        if (this.totalLength <= 0) {
            if (!isChunked()) {
                String contentRange = getContentRange();
                if (!TextUtils.isEmpty(contentRange)) {
                    this.totalLength = DownloadHelper.parseContentRangeOfInstanceLength(contentRange);
                }
            } else {
                this.totalLength = -1L;
            }
        }
        return this.totalLength;
    }

    public long getXContentLength() {
        String respHeadFieldIgnoreCase = DownloadUtils.getRespHeadFieldIgnoreCase(this.connection, "X-Content-Length");
        if (!TextUtils.isEmpty(respHeadFieldIgnoreCase)) {
            try {
                return Long.parseLong(respHeadFieldIgnoreCase);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.HttpResponse", "getXContentLength", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return -1L;
            }
        }
        return -1L;
    }

    public HttpResponse(String str, IDownloadHeadHttpConnection iDownloadHeadHttpConnection) {
        this.url = str;
        this.responseCode = iDownloadHeadHttpConnection.getResponseCode();
        this.connection = iDownloadHeadHttpConnection;
    }

    public HttpResponse(String str, IDownloadHeadHttpConnection iDownloadHeadHttpConnection, int i) {
        this.url = str;
        this.responseCode = i;
        this.connection = iDownloadHeadHttpConnection;
    }
}
