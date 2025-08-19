package com.bytedance.bdp.appbase.auth.contextservice;

import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AuthorizationService extends ContextService<BdpAppContext> {
    public final BdpAppContext context;
    public final Lazy mDefaultAuthEventManager$delegate;

    public abstract AuthorizeManager getAuthorizeManager();

    public abstract AuthorizeUIManager getAuthorizeUIManager();

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public AuthorizeEventManager getAuthorizeEventManager() {
        return getMDefaultAuthEventManager();
    }

    private final AuthorizeEventManager getMDefaultAuthEventManager() {
        return (AuthorizeEventManager) this.mDefaultAuthEventManager$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mDefaultAuthEventManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 228));
    }
}
