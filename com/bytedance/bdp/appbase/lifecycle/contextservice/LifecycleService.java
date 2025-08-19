package com.bytedance.bdp.appbase.lifecycle.contextservice;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class LifecycleService extends ContextService<BdpAppContext> {
    public abstract void exitApp(boolean z, boolean z2, SimpleOperateListener simpleOperateListener);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifecycleService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
