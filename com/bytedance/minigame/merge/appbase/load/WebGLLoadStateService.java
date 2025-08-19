package com.bytedance.minigame.merge.appbase.load;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class WebGLLoadStateService extends ContextService<BdpAppContext> {
    public abstract void loadProgress(int i);

    public abstract void onDomReady();

    public abstract void onGameLoadCompleted();

    public abstract void onLoadResult(String str, String str2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebGLLoadStateService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
