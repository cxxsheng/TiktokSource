package com.bytedance.bdp.appbase.service.protocol.api;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class CpApiStateService extends ContextService<BdpAppContext> {

    public enum CpApiStateType {
        DEFAULT,
        EXECUTING
    }

    public abstract void changeCpApiState(String str, CpApiStateType cpApiStateType);

    public abstract CpApiStateType getCpApiState(String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpApiStateService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
