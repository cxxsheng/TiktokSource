package com.bytedance.bdp.appbase.service.protocol.ui.component;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class InputComponentService extends ContextService<BdpAppContext> {
    public abstract void setInputValue(String str, int i, String str2, ResultCallback resultCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputComponentService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
