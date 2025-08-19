package com.bytedance.bdp.appbase;

import android.app.Application;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;

/* loaded from: classes3.dex */
public class BdpBaseApp {
    public static Application LIZ;

    public static Application getApplication() {
        if (LIZ == null) {
            LIZ = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        }
        return LIZ;
    }
}
