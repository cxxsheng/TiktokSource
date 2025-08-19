package com.bytedance.ttnet.http;

import X.InterfaceC20147713lg;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.ttnet.http.HttpRequestInfo;

/* loaded from: classes36.dex */
public class HttpRequestInfo extends BaseHttpRequestInfo<RequestContext> {
    public int cdnVerifyValue = -1;
    public boolean reqTicketUnmatch;

    public static void injectCreate() {
        BaseHttpRequestInfo.setCreate(new InterfaceC20147713lg() { // from class: X.13lh
            @Override // X.InterfaceC20147713lg
            public final BaseHttpRequestInfo create() {
                return new HttpRequestInfo();
            }
        });
    }
}
