package com.ss.android.ugc.aweme.framework.services;

import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public interface IRetrofitService {
    IRetrofit createNewRetrofit(String str);

    IRetrofit createNewRetrofit(String str, List<Interceptor> list);

    RuntimeException propagateCompatibleException(ExecutionException executionException);
}
