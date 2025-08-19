package com.ss.android.ugc.aweme.services;

import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public class RetrofitService implements IRetrofitService {
    public static volatile RetrofitService singletonServiceImplInstanceOfSPI;

    public static RetrofitService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (RetrofitService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new RetrofitService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IRetrofitService
    public IRetrofit createNewRetrofit(String str) {
        return createNewRetrofit(str, null);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IRetrofitService
    public RuntimeException propagateCompatibleException(ExecutionException executionException) {
        throw ModelChecker.getCompatibleException(executionException);
    }

    public static IRetrofitService createIRetrofitServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRetrofitService.class, z);
        if (serviceFromMap != null) {
            return (IRetrofitService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IRetrofitService
    public IRetrofit createNewRetrofit(final String str, final List<Interceptor> list) {
        return new IRetrofit() { // from class: com.ss.android.ugc.aweme.services.RetrofitService.1
            public com.bytedance.ies.ugc.aweme.network.IRetrofit proxy;

            private com.bytedance.ies.ugc.aweme.network.IRetrofit getProxy() {
                if (this.proxy == null) {
                    IBuilder iBuilderCreateRetrofitBuilder = RetrofitFactoryExtKt.createRetrofitBuilder(str);
                    List<Interceptor> list2 = list;
                    if (list2 != null) {
                        iBuilderCreateRetrofitBuilder.addInterceptors(list2);
                    }
                    this.proxy = iBuilderCreateRetrofitBuilder.build();
                }
                return this.proxy;
            }

            @Override // com.ss.android.ugc.aweme.framework.services.IRetrofit
            public <T> T create(Class<T> cls) {
                return (T) getProxy().create(cls);
            }
        };
    }
}
