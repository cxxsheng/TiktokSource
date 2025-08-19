package com.bytedance.minigame.merge.appbase.service;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.util.TTCode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsAppInfoFinderCtxService extends ContextService<BdpAppContext> {
    public abstract void findAppInfo(String str, TTCode tTCode, IAppInfoFinderResult iAppInfoFinderResult);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsAppInfoFinderCtxService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
