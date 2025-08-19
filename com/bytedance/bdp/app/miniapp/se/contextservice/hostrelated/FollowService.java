package com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated;

import X.InterfaceC488110IyM;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class FollowService extends ContextService<BdpAppContext> {
    public abstract Chain<NetResult<Boolean>> checkFollowState();

    public abstract void followOfficialAccount(InterfaceC488110IyM interfaceC488110IyM);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
