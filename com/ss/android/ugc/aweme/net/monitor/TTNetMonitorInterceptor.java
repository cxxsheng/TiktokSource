package com.ss.android.ugc.aweme.net.monitor;

import X.C01EK;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TTNetMonitorInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        NetWorkMonitorManager netWorkMonitorManager = NetWorkMonitorManager.instance;
        InterceptContext<Request, SsResponse<?>> interceptContextLJIILJJIL = netWorkMonitorManager.LJIILJJIL(new InterceptContext<>(request, 62));
        if (interceptContextLJIILJJIL.getAction() == InterceptActionEnum.INTERCEPT && interceptContextLJIILJJIL.getResponse() != null) {
            SsResponse<?> response = interceptContextLJIILJJIL.getResponse();
            Intrinsics.checkNotNull(response);
            return response;
        }
        InterceptActionEnum action = interceptContextLJIILJJIL.getAction();
        InterceptActionEnum interceptActionEnum = InterceptActionEnum.EXCEPTION;
        if (action == interceptActionEnum && interceptContextLJIILJJIL.getException() != null) {
            RuntimeException exception = interceptContextLJIILJJIL.getException();
            Intrinsics.checkNotNull(exception);
            throw exception;
        }
        if (C01EK.LIZ()) {
            Request request2 = interceptContextLJIILJJIL.getRequest();
            Intrinsics.checkNotNull(request2);
            interceptContextLJIILJJIL.LIZJ(chain.proceedWithoutHook(request2));
        } else {
            Request request3 = interceptContextLJIILJJIL.getRequest();
            Intrinsics.checkNotNull(request3);
            interceptContextLJIILJJIL.LIZJ(chain.proceed(request3));
        }
        InterceptContext<Request, SsResponse<?>> interceptContextLJIIJ = netWorkMonitorManager.LJIIJ(interceptContextLJIILJJIL);
        if (interceptContextLJIIJ.getAction() == interceptActionEnum && interceptContextLJIIJ.getException() != null) {
            RuntimeException exception2 = interceptContextLJIIJ.getException();
            Intrinsics.checkNotNull(exception2);
            throw exception2;
        }
        SsResponse<?> response2 = interceptContextLJIIJ.getResponse();
        Intrinsics.checkNotNull(response2);
        return response2;
    }
}
