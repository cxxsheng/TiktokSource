package com.bytedance.bdp.app.miniapp.se.contextservice.ui;

import X.C489490J1k;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class InteractionBarService extends ContextService<BdpAppContext> {
    public static final C489490J1k Companion = new Object() { // from class: X.0J1k
    };

    public abstract void hideInteractionBar(ResultCallback resultCallback);

    public abstract void showInteractionBar(ResultCallback resultCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractionBarService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
