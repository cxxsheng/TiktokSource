package com.bytedance.bdp.app.interactgame.biz.control;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class InteractControlService extends ContextService<BdpAppContext> {
    public abstract void onCertificateComplete();

    public abstract void start(String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractControlService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
