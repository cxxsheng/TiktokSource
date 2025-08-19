package com.bytedance.router.interceptor;

import java.util.List;

/* loaded from: classes20.dex */
public interface IBizRouteInterceptorProvider {
    List<IInterceptor> getBizInterceptorList();

    String name();
}
