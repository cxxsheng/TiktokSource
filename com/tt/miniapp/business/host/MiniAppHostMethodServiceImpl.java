package com.tt.miniapp.business.host;

import com.bytedance.bdp.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppHostMethodServiceImpl extends CommonHostMethodCtxServiceImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppHostMethodServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.tt.miniapp.business.host.CommonHostMethodCtxServiceImpl, com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public boolean canInvokeHostMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        boolean zCanUseHostMethod = ((ApiPermissionManager) getAppContext().getService(ApiPermissionManager.class)).canUseHostMethod(methodName);
        if (!((BdpHostMethodService) BdpManager.getInst().getService(BdpHostMethodService.class)).shouldCheckPermissionBeforeCallHostMethod()) {
            return true;
        }
        return zCanUseHostMethod;
    }
}
