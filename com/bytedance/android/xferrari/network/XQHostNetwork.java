package com.bytedance.android.xferrari.network;

import X.C1827040xXH;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.List;
import java.util.Map;

/* loaded from: classes31.dex */
public abstract class XQHostNetwork {
    public final String baseUrl;

    public abstract XQCall<C1827040xXH> downloadFile(boolean z, int i, String str, List<XQNameValuePair> list, Object obj);

    public abstract XQCall<C1827040xXH> get(String str, List<XQNameValuePair> list);

    public abstract XQCall<C1827040xXH> get(String str, List<XQNameValuePair> list, List<XQNameValuePair> list2);

    public abstract Map<String, String> getCommonParams();

    public abstract XQCall<C1827040xXH> post(String str, List<XQNameValuePair> list, String str2, byte[] bArr);

    public abstract XQCall<C1827040xXH> uploadFile(String str, List<XQNameValuePair> list, TypedOutput typedOutput);

    public XQHostNetwork(String str) {
        this.baseUrl = str;
    }
}
