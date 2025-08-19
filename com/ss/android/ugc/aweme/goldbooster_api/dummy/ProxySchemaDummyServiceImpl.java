package com.ss.android.ugc.aweme.goldbooster_api.dummy;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IProxySchemaService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ProxySchemaDummyServiceImpl implements IProxySchemaService {
    public static volatile ProxySchemaDummyServiceImpl LIZ;

    public static ProxySchemaDummyServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ProxySchemaDummyServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ProxySchemaDummyServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IProxySchemaService
    public final String getProxySchema(String proxyId, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(proxyId, "proxyId");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.IProxySchemaService
    public final String replaceSchema(String origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        return "";
    }

    public static IProxySchemaService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProxySchemaService.class, false);
        if (serviceFromMap != null) {
            return (IProxySchemaService) serviceFromMap;
        }
        return LIZIZ();
    }
}
