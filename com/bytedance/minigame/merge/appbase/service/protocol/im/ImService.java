package com.bytedance.minigame.merge.appbase.service.protocol.im;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinChatGroupCallback;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class ImService extends ContextService<BdpAppContext> {
    public abstract List<Object> getRecentContactCache();

    public abstract boolean joinChatGroup(JoinChatGroupCallback joinChatGroupCallback);

    public abstract void loadRecentContact(Function1<? super List<? extends Object>, Unit> function1, Function1<? super String, Unit> function12);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
