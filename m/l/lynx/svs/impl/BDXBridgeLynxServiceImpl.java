package m.l.lynx.svs.impl;

import com.bytedance.ies.xbridge.api.IPlatformDataProcessor;
import com.bytedance.ies.xbridge.platform.lynx.LynxPlatformDataProcessor;
import m.l.lynx.svs.api.IBDXBridgeLynxService;

/* loaded from: classes26.dex */
public final class BDXBridgeLynxServiceImpl implements IBDXBridgeLynxService {
    public static volatile BDXBridgeLynxServiceImpl LIZ;

    public static BDXBridgeLynxServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (BDXBridgeLynxServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new BDXBridgeLynxServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // m.l.lynx.svs.api.IBDXBridgeLynxService
    public final IPlatformDataProcessor LIZ() {
        return new LynxPlatformDataProcessor();
    }
}
