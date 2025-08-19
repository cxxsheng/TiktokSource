package com.bytedance.caijing.sdk.infra.base.impl.ttnet;

import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes35.dex */
public class CJPayTTNetInterceptorManager {
    public static final List<Interceptor> LIZ = new ArrayList();
    public static boolean LIZIZ = false;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        ArrayList<? extends Object> tTNetInterceptors = ((CJHostService) CJServiceManager.INSTANCE.getServiceNonNull(CJHostService.class)).getTTNetInterceptors();
        for (int i = 0; i < tTNetInterceptors.size(); i++) {
            Object obj = tTNetInterceptors.get(i);
            if (obj instanceof Interceptor) {
                List<Interceptor> list = LIZ;
                if (!list.contains(obj)) {
                    list.add(obj);
                }
            }
        }
    }
}
