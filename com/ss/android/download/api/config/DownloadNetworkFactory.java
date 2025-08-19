package com.ss.android.download.api.config;

import java.util.Map;

/* loaded from: classes35.dex */
public interface DownloadNetworkFactory {

    public interface CompressType {
    }

    public interface ContentType {
    }

    void execute(String str, String str2, Map<String, Object> map, IHttpCallback iHttpCallback);

    void postBody(String str, byte[] bArr, String str2, int i, IHttpCallback iHttpCallback);
}
