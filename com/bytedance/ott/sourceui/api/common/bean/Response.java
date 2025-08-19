package com.bytedance.ott.sourceui.api.common.bean;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes3.dex */
public final class Response {
    public final String body;
    public final int code;
    public final Map<String, String> headers;
    public final String msg;

    public final String getBody() {
        return this.body;
    }

    public final int getCode() {
        return this.code;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final boolean isSuccess() {
        int i = this.code;
        if (200 <= i && 299 >= i) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response{headers=");
        sb.append(this.headers);
        sb.append(", body='");
        sb.append(this.body);
        sb.append('\'');
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", msg='");
        sb.append(this.msg);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Response(String str, int i, String str2, Map<String, String> map) {
        this.body = str;
        this.code = i;
        this.msg = str2;
        this.headers = map;
    }
}
