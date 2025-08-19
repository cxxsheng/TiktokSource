package com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp;

import android.net.Uri;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BdpBulletIpcProviderImpl implements BdpBulletIpcProvider {
    @Override // com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp.BdpBulletIpcProvider
    public void preload(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            BdpDynamicContainerService bdpDynamicContainerService = (BdpDynamicContainerService) BdpManager.getInst().getService(BdpDynamicContainerService.class);
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
            bdpDynamicContainerService.preload(uri, "default_bid");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ly.bdp26.imp30.bdp108", "pre", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpBulletIpcProviderImpl", e);
        }
    }
}
