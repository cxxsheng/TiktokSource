package com.ss.android.ugc.aweme.live.livehostimpl.network;

import X.C937420aOP;
import X.InterfaceC1420540mxd;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;

/* loaded from: classes35.dex */
public class ExceptionInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) throws Exception {
        try {
            return chain.proceed(chain.request());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.n.exc18", "int", "java/lang/Exception", ProfileManager.VERSION);
            ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).e("[ExceptionInterceptor]", "intercept ", e);
            if (e instanceof CronetIOException) {
                CronetIOException cronetIOException = (CronetIOException) e;
                throw new NetworkErrorException(cronetIOException.getStatusCode(), cronetIOException.getMessage());
            }
            throw e;
        }
    }
}
