package com.ss.android.ecom.pigeon.imcloudproxy;

import java.util.Map;

/* loaded from: classes12.dex */
public interface IMProxyAttachment {
    String getDisplayType();

    Map<String, String> getExt();

    String getHash();

    long getLength();

    String getLocalPath();

    String getMimeType();

    String getMsgUuid();

    int getStatus();

    String getType();

    int getUploadProgress();

    String getUri();

    String getVid();

    void setCoverUri(String str);

    void setDisplayType(String str);

    void setExt(Map<String, String> map);

    void setHash(String str);

    void setLength(long j);

    void setLocalPath(String str);

    void setMimeType(String str);

    void setMsgUuid(String str);

    void setStatus(int i);

    void setType(String str);

    void setUploadProgress(int i);

    void setUri(String str);

    void setVid(String str);
}
