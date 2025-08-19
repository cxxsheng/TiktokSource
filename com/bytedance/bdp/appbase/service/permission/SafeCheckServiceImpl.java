package com.bytedance.bdp.appbase.service.permission;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.permission.SafeCheckService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SafeCheckServiceImpl extends SafeCheckService {
    @Override // com.bytedance.bdp.appbase.service.protocol.permission.SafeCheckService
    public boolean isInJsbCheckBlockList(String str, SandboxJsonObject invokeParams) {
        Intrinsics.checkNotNullParameter(invokeParams, "invokeParams");
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.permission.SafeCheckService
    public boolean isInJsbCheckBlockListOpt(String str) {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeCheckServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
