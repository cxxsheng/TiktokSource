package com.bytedance.minigame.merge.appbase.service.protocol.ui;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class EProjectViewService extends ContextService<BdpAppContext> {
    public abstract void onProfileCardClose(String str);

    public abstract void onProfileCardError(String str);

    public abstract void onProfileCardOpen(String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EProjectViewService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
