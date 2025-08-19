package com.bytedance.ug.sdk.route;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes19.dex */
public final class LuckyRoute {
    public static final List<LuckyRouteInterceptor> LIZ = new ArrayList();
    public static final List<LuckyRouteInterceptor> LIZIZ = new ArrayList();
    public static final List<LuckyRouteInterceptor> LIZJ = new ArrayList();
    public static final Object LIZLLL = new Object();

    public static boolean registerInterceptor(LuckyRouteInterceptor luckyRouteInterceptor) {
        if (luckyRouteInterceptor == null) {
            return false;
        }
        synchronized (LIZLLL) {
            int interceptorType = luckyRouteInterceptor.getInterceptorType();
            if (interceptorType != 0) {
                if (interceptorType != 1) {
                    if (interceptorType != 2) {
                        return false;
                    }
                    ((ArrayList) LIZJ).add(luckyRouteInterceptor);
                } else {
                    ((ArrayList) LIZIZ).add(luckyRouteInterceptor);
                }
            } else {
                ((ArrayList) LIZ).add(luckyRouteInterceptor);
            }
            return true;
        }
    }

    public static boolean handle(LuckyRouteRequest luckyRouteRequest) {
        ArrayList arrayList;
        boolean zIntercept;
        if (luckyRouteRequest == null) {
            return false;
        }
        synchronized (LIZLLL) {
            arrayList = new ArrayList(LIZ);
        }
        arrayList.addAll(LIZIZ);
        arrayList.add(new LuckyOpenInterceptor());
        arrayList.addAll(LIZJ);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LuckyRouteInterceptor luckyRouteInterceptor = (LuckyRouteInterceptor) it.next();
            if (luckyRouteInterceptor.canIntercept(luckyRouteRequest)) {
                if (luckyRouteInterceptor.getInterceptorType() == 0 || luckyRouteInterceptor.getInterceptorType() == 2 || luckyRouteInterceptor.isMustBeAwakened() || (!luckyRouteRequest.LIZ && luckyRouteInterceptor.getInterceptorType() == 1)) {
                    zIntercept = luckyRouteInterceptor.intercept(luckyRouteRequest);
                } else {
                    zIntercept = false;
                }
                if (!luckyRouteRequest.LIZ) {
                    luckyRouteRequest.LIZ = zIntercept;
                }
            }
        }
        return luckyRouteRequest.LIZ;
    }
}
