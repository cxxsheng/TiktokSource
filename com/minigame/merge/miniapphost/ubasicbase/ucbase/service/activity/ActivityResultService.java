package com.minigame.merge.miniapphost.ubasicbase.ucbase.service.activity;

import X.InterfaceC484190Is2;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class ActivityResultService extends ContextService<BdpAppContext> {
    public abstract void registerActivityResultHandler(InterfaceC484190Is2 interfaceC484190Is2);

    public abstract void unregisterActivityResultHandler(InterfaceC484190Is2 interfaceC484190Is2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityResultService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
