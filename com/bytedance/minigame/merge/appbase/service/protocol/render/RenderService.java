package com.bytedance.minigame.merge.appbase.service.protocol.render;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class RenderService extends ContextService<BdpAppContext> {
    public abstract boolean isRenderInBrowser();

    public abstract boolean useTextureViewCanvas();

    public abstract boolean useWebLivePlayer();

    public abstract boolean useWebVideo();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RenderService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
