package com.ss.android.ugc.aweme.teen.api;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.teen.host.service.net.TeenRetrofitFactory;
import com.ss.android.ugc.aweme.teen.host.service.net.TeenRetrofitFactoryServiceImpl;
import com.ss.android.ugc.aweme.teen.host.service.net.interceptor.TeenApiMonitorInterceptor;

/* loaded from: classes22.dex */
public interface ITeenRetrofitFactoryService {

    public static final class ApiMonitorIntercept implements Interceptor {
        public static final ApiMonitorIntercept b = new ApiMonitorIntercept();
        public final /* synthetic */ Interceptor a = TeenRetrofitFactoryServiceImpl.LIZJ().LIZ();

        @Override // com.bytedance.retrofit2.intercept.Interceptor
        public final SsResponse intercept(Interceptor.Chain chain) {
            return this.a.intercept(chain);
        }
    }

    TeenApiMonitorInterceptor LIZ();

    TeenRetrofitFactory LIZIZ();
}
