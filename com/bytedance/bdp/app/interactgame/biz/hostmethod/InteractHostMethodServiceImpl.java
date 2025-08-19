package com.bytedance.bdp.app.interactgame.biz.hostmethod;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.business.host.CommonHostMethodCtxServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class InteractHostMethodServiceImpl extends CommonHostMethodCtxServiceImpl {
    @Override // com.tt.miniapp.business.host.CommonHostMethodCtxServiceImpl, com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public boolean canInvokeHostMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractHostMethodServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
