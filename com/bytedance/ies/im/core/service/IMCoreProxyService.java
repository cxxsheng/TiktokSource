package com.bytedance.ies.im.core.service;

import X.C1754660veX;
import X.C20433714qi;
import android.os.SystemClock;
import com.bytedance.ies.im.core.api.proxy.IIMCoreProxyService;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes37.dex */
public class IMCoreProxyService implements IIMCoreProxyService {
    public static final long LIZ = SystemClock.elapsedRealtime();
    public static final /* synthetic */ int LIZIZ = 0;

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreProxyService
    public final C1754660veX LIZ() {
        return (C1754660veX) ServiceProvider.LIZ.getValue();
    }

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreProxyService
    public final C20433714qi LIZIZ() {
        return (C20433714qi) ServiceProvider.LIZIZ.getValue();
    }

    public static IIMCoreProxyService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMCoreProxyService.class, false);
        if (serviceFromMap != null) {
            return (IIMCoreProxyService) serviceFromMap;
        }
        if (MonsterSingleTon.com_bytedance_ies_im_core_service_IMCoreProxyService == null) {
            synchronized (IIMCoreProxyService.class) {
                if (MonsterSingleTon.com_bytedance_ies_im_core_service_IMCoreProxyService == null) {
                    MonsterSingleTon.com_bytedance_ies_im_core_service_IMCoreProxyService = new IMCoreProxyService();
                }
            }
        }
        return (IMCoreProxyService) MonsterSingleTon.com_bytedance_ies_im_core_service_IMCoreProxyService;
    }
}
