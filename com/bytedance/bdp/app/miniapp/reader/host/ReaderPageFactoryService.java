package com.bytedance.bdp.app.miniapp.reader.host;

import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ReaderPageFactoryService extends ContextService<BdpAppContext> {
    public final BdpAppContext a;
    public final Lazy b;

    public final BdpAppContext getContext() {
        return this.a;
    }

    public final PageFactory getPageFactory() {
        return (PageFactory) this.b.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReaderPageFactoryService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS878S0100000_47(this, 38));
    }
}
