package com.tt.miniapp.process.bridge;

import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.process.MainInnerFlavorIpcProvider;

/* loaded from: classes4.dex */
public class InnerHostProcessBridgeFlavor {
    public static MainInnerFlavorIpcProvider provider = (MainInnerFlavorIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MainInnerFlavorIpcProvider.class);

    public static BdpLocation getHostLocation() {
        BdpLocation hostLocation;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("InnerHostProcessBridgeFlavor", "getHostLocation start");
        }
        try {
            hostLocation = provider.getHostLocation();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.br.InnerHostProcessBridgeFlavor", "getHostLocation", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridgeFlavor", "getHostLocation ipc error");
            hostLocation = null;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("InnerHostProcessBridgeFlavor", "getHostLocation end");
        }
        return hostLocation;
    }
}
