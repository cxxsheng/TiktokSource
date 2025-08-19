package com.tt.miniapp.stability;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsStabilityCheckPolicy;
import com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StabilityCheckPolicyAPI extends AbsStabilityCheckPolicy {
    public final BdpAppContext context;

    public final BdpAppContext getContext() {
        return this.context;
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public String getHostSessionParam() {
        return ((IBdpScreenshotFeedbackService) BdpManager.getInst().getService(IBdpScreenshotFeedbackService.class)).getHostSessionParam(this.context.getUniqueId());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StabilityCheckPolicyAPI(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }
}
