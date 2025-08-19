package com.bytedance.minigame.merge.appbase.service.protocol.canvas;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class CanvasServiceCn extends ContextService<BdpAppContext> {

    public interface CanvasCallback {
        void onFail(Exception exc);

        void onSuccess();
    }

    public abstract void createCanvasEnvSync(CanvasCallback canvasCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasServiceCn(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
