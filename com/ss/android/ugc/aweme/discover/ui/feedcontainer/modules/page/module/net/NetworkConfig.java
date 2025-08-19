package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class NetworkConfig implements Serializable {

    @SerializedName("check_status_code")
    public final Boolean checkStatusCode;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("request_type")
    public final String requestTypeString;
    public ResponseType responseType;

    @SerializedName("stream_path")
    public final String streamPath;

    public final Boolean getCheckStatusCode() {
        return this.checkStatusCode;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getRequestTypeString() {
        return this.requestTypeString;
    }

    public final String getStreamPath() {
        return this.streamPath;
    }

    public NetworkConfig() {
        this("", null, Boolean.FALSE, null);
    }

    public final ResponseType getResponseType() {
        if (!TextUtils.isEmpty(this.requestTypeString)) {
            if (TextUtils.equals(this.requestTypeString, "stream")) {
                return ResponseType.CHUNK_STREAM;
            }
            return ResponseType.COMMON;
        }
        return this.responseType;
    }

    public final void setResponseType(ResponseType responseType) {
        Intrinsics.checkNotNullParameter(responseType, "<set-?>");
        this.responseType = responseType;
    }

    public NetworkConfig(String str, String str2, Boolean bool, String str3) {
        this.path = str;
        this.streamPath = str2;
        this.checkStatusCode = bool;
        this.requestTypeString = str3;
        this.responseType = ResponseType.COMMON;
    }
}
