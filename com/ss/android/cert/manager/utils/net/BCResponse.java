package com.ss.android.cert.manager.utils.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes21.dex */
public class BCResponse {
    public String body;
    public Object extraInfo;
    public List<BCHeader> headers;
    public String reason;
    public int status;
    public String url;

    public String getBody() {
        return this.body;
    }

    public Object getExtraInfo() {
        return this.extraInfo;
    }

    public List<BCHeader> getHeaders() {
        return this.headers;
    }

    public String getReason() {
        return this.reason;
    }

    public int getStatus() {
        return this.status;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isSuccessful() {
        int i = this.status;
        if (i >= 200 && i < 300) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BCResponse{url=");
        sb.append(this.url);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", reason=");
        sb.append(this.reason);
        sb.append(", headers='");
        sb.append(this.headers);
        sb.append("', body=");
        sb.append(this.body);
        sb.append(", extraInfo='");
        sb.append(this.extraInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setExtraInfo(Object obj) {
        this.extraInfo = obj;
    }

    public BCResponse(String str) {
        this.body = str;
    }

    public BCHeader getFirstHeader(String str) {
        List<BCHeader> list;
        if (str != null && (list = this.headers) != null) {
            for (BCHeader bCHeader : list) {
                if (str.equalsIgnoreCase(bCHeader.getName())) {
                    return bCHeader;
                }
            }
        }
        return null;
    }

    public List<BCHeader> headers(String str) {
        List<BCHeader> list;
        ArrayList arrayList = null;
        if (str != null && (list = this.headers) != null) {
            for (BCHeader bCHeader : list) {
                if (str.equalsIgnoreCase(bCHeader.getName())) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(bCHeader);
                }
            }
        }
        return arrayList;
    }

    public BCResponse(String str, int i, String str2, List<BCHeader> list, String str3) {
        if (str != null) {
            if (i >= 200) {
                if (str2 != null) {
                    if (list != null) {
                        this.url = str;
                        this.status = i;
                        this.reason = str2;
                        this.headers = Collections.unmodifiableList(new ArrayList(list));
                        this.body = str3;
                        return;
                    }
                    throw new IllegalArgumentException("headers == null");
                }
                throw new IllegalArgumentException("reason == null");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid status code: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        throw new IllegalArgumentException("url == null");
    }
}
