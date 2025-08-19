package com.bytedance.minigame.merge.appbase.screen;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class UserScreenService extends ContextService<BdpAppContext> {
    public abstract void operateUserScreenAbility(boolean z, boolean z2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserScreenService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
