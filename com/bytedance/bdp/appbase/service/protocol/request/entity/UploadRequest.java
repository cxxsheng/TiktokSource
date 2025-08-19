package com.bytedance.bdp.appbase.service.protocol.request.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class UploadRequest {

    public interface Callback {
        void onUploadFinish(RequestResult requestResult);

        void onUploadStateChange(RequestState requestState);
    }

    public static final class RequestState {
        public int progress;
        public long totalBytesExpectedToSend;
        public long totalBytesSent;
        public int uploadTaskId;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{uploadTaskId: ");
            sb.append(this.uploadTaskId);
            sb.append(", progress: ");
            sb.append(this.progress);
            sb.append(", totalBytesSent: ");
            sb.append(this.totalBytesSent);
            sb.append(", totalBytesExpectedToSend: ");
            sb.append(this.totalBytesExpectedToSend);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static final class RequestResult {
        public String data;
        public Throwable failThrowable;
        public String message;
        public int statusCode;
        public boolean success;
        public int uploadTaskId;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{success: ");
            sb.append(this.success);
            sb.append(", uploadTaskId: ");
            sb.append(this.uploadTaskId);
            sb.append(", statusCode: ");
            sb.append(this.statusCode);
            sb.append(", data: ");
            sb.append(this.data);
            sb.append(", message: ");
            sb.append(this.message);
            sb.append(", failThrowable: ");
            sb.append(this.failThrowable);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static final class RequestTask {
        public final boolean appendHostCookie;
        public final String filePath;
        public final JSONObject formData;
        public JSONObject header;
        public final boolean isDeveloperRequest;
        public final String name;
        public int uploadTaskId;
        public String url;
        public final boolean useCloud;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{uploadTaskId: ");
            sb.append(this.uploadTaskId);
            sb.append(", url: ");
            sb.append(this.url);
            sb.append(", header: ");
            sb.append(this.header);
            sb.append(", filePath: ");
            sb.append(this.filePath);
            sb.append(", name: ");
            sb.append(this.name);
            sb.append(", formData: ");
            sb.append(this.formData);
            sb.append(", useCloud: ");
            sb.append(this.useCloud);
            sb.append(", isDeveloperRequest: ");
            sb.append(this.isDeveloperRequest);
            sb.append("}}");
            return StringBuilderCache.release(sb);
        }

        public RequestTask(int i, String url, JSONObject jSONObject, String str, String name, JSONObject jSONObject2, boolean z, boolean z2, boolean z3) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(name, "name");
            this.uploadTaskId = i;
            this.url = url;
            this.header = jSONObject;
            this.filePath = str;
            this.name = name;
            this.formData = jSONObject2;
            this.useCloud = z;
            this.isDeveloperRequest = z2;
            this.appendHostCookie = z3;
        }
    }
}
