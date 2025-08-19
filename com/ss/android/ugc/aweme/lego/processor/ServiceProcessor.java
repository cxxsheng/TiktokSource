package com.ss.android.ugc.aweme.lego.processor;

import android.content.Context;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoService;
import com.ss.android.ugc.aweme.lego.common.LegoInterceptor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ServiceProcessor implements IProcessor {
    public static Context context;
    public static final ServiceProcessor INSTANCE = new ServiceProcessor();
    public static final Map<String, LegoService> services = new ConcurrentHashMap();
    public static final Map<String, LegoService> serviceProviders = new ConcurrentHashMap();

    @Override // com.ss.android.ugc.aweme.lego.processor.IProcessor
    public void init(Context context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        context = context2;
    }

    public final boolean hasService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return services.containsKey(name);
    }

    public final <T> T getService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        T t2 = (T) services.get(name);
        if (t2 == null) {
            return (T) initService(name);
        }
        return t2;
    }

    public final LegoService initService(String name) {
        LegoService legoService;
        Intrinsics.checkNotNullParameter(name, "name");
        LegoService legoService2 = serviceProviders.get(name);
        Intrinsics.checkNotNull(legoService2);
        LegoService legoService3 = legoService2;
        synchronized (legoService3) {
            Map<String, LegoService> map = services;
            if (!map.containsKey(name)) {
                Lego lego = Lego.INSTANCE;
                LegoInterceptor legoInterceptor$lego_release = lego.getLegoInterceptor$lego_release();
                if (legoInterceptor$lego_release != null) {
                    legoInterceptor$lego_release.begin(legoService3);
                }
                Context context2 = context;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                legoService3.init(context2);
                LegoInterceptor legoInterceptor$lego_release2 = lego.getLegoInterceptor$lego_release();
                if (legoInterceptor$lego_release2 != null) {
                    legoInterceptor$lego_release2.end(legoService3);
                }
                map.put(name, legoService3);
            }
            LegoService legoService4 = map.get(name);
            Intrinsics.checkNotNull(legoService4);
            legoService = legoService4;
        }
        return legoService;
    }

    public final boolean addProvider(String name, LegoService service) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(service, "service");
        Map<String, LegoService> map = serviceProviders;
        if (!map.containsKey(name)) {
            map.put(name, service);
            return true;
        }
        return false;
    }
}
