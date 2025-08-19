package com.bytedance.bdp.appbase.service.protocol.permission;

import X.C0JCZ;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class SafeCheckService extends ContextService<BdpAppContext> {
    public static final C0JCZ Companion = new Object() { // from class: X.0JCZ
    };

    public abstract boolean isInJsbCheckBlockList(String str, SandboxJsonObject sandboxJsonObject);

    public abstract boolean isInJsbCheckBlockListOpt(String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeCheckService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
