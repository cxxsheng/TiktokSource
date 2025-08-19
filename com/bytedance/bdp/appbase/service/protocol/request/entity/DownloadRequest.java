package com.bytedance.bdp.appbase.service.protocol.request.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class DownloadRequest {

    public interface Callback {
        void onDownloadStateChange(RequestState requestState);

        void onDownloadStateFinish(RequestResult requestResult);
    }

    public static final class RequestState {
        public int downloadTaskId;
        public int progress;
        public long totalBytesExpectedToWrite;
        public long totalBytesWritten;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{downloadTaskId: ");
            sb.append(this.downloadTaskId);
            sb.append(", progress: ");
            sb.append(this.progress);
            sb.append(", totalBytesWritten: ");
            sb.append(this.totalBytesWritten);
            sb.append(", totalBytesExpectedToWrite: ");
            sb.append(this.totalBytesExpectedToWrite);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static final class RequestTask {
        public final boolean appendHostCookie;
        public final int downloadTaskId;
        public final String filePath;
        public final JSONObject header;
        public final String url;
        public final boolean useCloud;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{downloadTaskId: ");
            sb.append(this.downloadTaskId);
            sb.append(", url: ");
            sb.append(this.url);
            sb.append(", header: ");
            sb.append(this.header);
            sb.append(", filePath: ");
            sb.append(this.filePath);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public RequestTask(int i, String url, JSONObject jSONObject, String str, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.downloadTaskId = i;
            this.url = url;
            this.header = jSONObject;
            this.filePath = str;
            this.useCloud = z;
            this.appendHostCookie = z2;
        }
    }

    public static final class RequestResult {
        public int downloadTaskId;
        public Throwable failThrowable;
        public String filePath;
        public String message;
        public int statusCode;
        public boolean success;
        public String tempFilePath;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{success: ");
            sb.append(this.success);
            sb.append(", downloadTaskId: ");
            sb.append(this.downloadTaskId);
            sb.append(", statusCode: ");
            sb.append(this.statusCode);
            sb.append(", filePath: ");
            sb.append(this.filePath);
            sb.append(", tempFilePath: ");
            sb.append(this.tempFilePath);
            sb.append(", message: ");
            sb.append(this.message);
            sb.append(", failThrowable: ");
            sb.append(this.failThrowable);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }
}
