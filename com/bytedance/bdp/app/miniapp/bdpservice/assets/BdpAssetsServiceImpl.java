package com.bytedance.bdp.app.miniapp.bdpservice.assets;

import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes4.dex */
public class BdpAssetsServiceImpl implements BdpAssetsService {
    @Override // com.bytedance.bdp.app.miniapp.bdpservice.assets.BdpAssetsService
    public InputStream visitAssetsFile(String str) {
        try {
            return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getAssets().open(str);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bdp26.ass7.bdp118", "vis2assfi", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
