package com.ss.android.ugc.aweme.miniapp.bdp.service.launch;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpplatform.service.platform.BdpPlatformServiceImpl;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptorClient;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpCustomPlatformServiceImpl extends BdpPlatformServiceImpl {
    @Override // com.bytedance.bdp.bdpplatform.service.platform.BdpPlatformServiceImpl, com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService
    public final void open(final String str, final BdpStartUpParam bdpStartUpParam, final BdpAppStatusListener bdpAppStatusListener) {
        if (TextUtils.isEmpty(str)) {
            BdpLogger.i("BdpCustomPlatformServiceImpl", "schema is null");
            return;
        }
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(str);
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpOpenInterceptorClient bdpOpenInterceptorClient = BdpOpenInterceptorClient.LIZ;
        Intrinsics.checkNotNull(hostApplication);
        Intrinsics.checkNotNull(schemaInfo);
        Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.launch.BdpCustomPlatformServiceImpl.open.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpCustomPlatformServiceImpl.super.open(str, bdpStartUpParam, bdpAppStatusListener);
            }
        };
        bdpOpenInterceptorClient.getClass();
        if (BdpOpenInterceptorClient.LIZ(hostApplication, schemaInfo, bdpStartUpParam, bdpAppStatusListener, runnable)) {
            return;
        }
        super.open(str, bdpStartUpParam, bdpAppStatusListener);
    }
}
