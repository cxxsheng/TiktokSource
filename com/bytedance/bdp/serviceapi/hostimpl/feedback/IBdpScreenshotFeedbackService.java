package com.bytedance.bdp.serviceapi.hostimpl.feedback;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IBdpScreenshotFeedbackService extends IBdpService {
    void checkRuntimeException(String str, VoucherParams voucherParams);

    boolean enableScreenshots(String str, int i);

    String getHostSessionParam(String str);

    NetFilterConfig getNetFilterConfig();

    Integer getPopupDetectionDuration();

    public static final class NetFilterConfig {
        public final JSONObject httpPath;
        public final JSONObject httpResponse;
        public final JSONObject httpStatusCode;

        public final JSONObject getHttpPath() {
            return this.httpPath;
        }

        public final JSONObject getHttpResponse() {
            return this.httpResponse;
        }

        public final JSONObject getHttpStatusCode() {
            return this.httpStatusCode;
        }

        public NetFilterConfig(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
            this.httpPath = jSONObject;
            this.httpResponse = jSONObject2;
            this.httpStatusCode = jSONObject3;
        }
    }

    /* loaded from: classes4.dex */
    public static final class VoucherParams {
        public final String content;
        public final Integer httpCode;
        public final String httpPath;
        public String pagePath;
        public String title;
        public final int type;
        public final String videoEvent;

        public final String getContent() {
            return this.content;
        }

        public final Integer getHttpCode() {
            return this.httpCode;
        }

        public final String getHttpPath() {
            return this.httpPath;
        }

        public final String getPagePath() {
            return this.pagePath;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getType() {
            return this.type;
        }

        public final String getVideoEvent() {
            return this.videoEvent;
        }

        public final void setPagePath(String str) {
            this.pagePath = str;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public VoucherParams(String str, int i, String str2, String str3, String str4, String str5, Integer num) {
            this.pagePath = str;
            this.type = i;
            this.title = str2;
            this.content = str3;
            this.videoEvent = str4;
            this.httpPath = str5;
            this.httpCode = num;
        }
    }
}
