package com.bytedance.minigame.merge.appbase.service.protocol.interaction;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class InteractionSdkService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public abstract void postEnterBackGroundEvent();

    public abstract void postEnterForegroundEvent();

    public abstract void registerDelegate(Object obj);

    public abstract void unRegisterDelegate();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractionSdkService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
    }
}
