package com.tt.miniapp.preload;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.bdpbase.core.BdpTopApiOptAB;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpTopApiOptPreloader {
    public static final BdpTopApiOptPreloader INSTANCE = new BdpTopApiOptPreloader();

    @JvmStatic
    public static final void preloadAppContextOnCreate(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (BdpTopApiOptAB.getHostInfoSyncOpt()) {
            HostInfoService hostInfoService = (HostInfoService) appContext.getService(HostInfoService.class);
            hostInfoService.getRegularHostAppInfo();
            hostInfoService.getCacheVidsInfo();
        }
    }

    @JvmStatic
    public static final void preloadClassesBySchemaInfo(BdpAppContext bdpAppContext, SchemaInfo schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        String appId = schema.getAppId();
        if (BdpTopApiOptAB.getHostInfoSyncOpt()) {
            HostProcessBridge.getCacheUserInfo(appId);
        }
        if (bdpAppContext == null) {
            return;
        }
        if (BdpTopApiOptAB.checkAppInstallOpt()) {
            ((LaunchExternalAppService) bdpAppContext.getService(LaunchExternalAppService.class)).preload();
        }
        if (BdpTopApiOptAB.getSettingOpt()) {
            ((PreferenceService) bdpAppContext.getService(PreferenceService.class)).preload();
        }
    }
}
