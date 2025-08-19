package com.tt.miniapp.permission.contextservice;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.permission.MiniAppAuthUIManager;
import com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager;
import com.tt.miniapp.permission.contextservice.manager.MiniAppAuthEventManager;
import com.tt.miniapp.permission.contextservice.manager.MiniAppAuthManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class MiniAppAuthServiceImpl extends AuthorizationService {
    public static final Companion Companion = new Companion();
    public final BdpAppContext context;
    public final MiniAppAuthEventManager mAuthEventManager;
    public final MiniAppAuthManager mAuthManager;
    public final BaseAuthUIManager mAuthUIManager;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService
    public AuthorizeEventManager getAuthorizeEventManager() {
        return this.mAuthEventManager;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService
    public AuthorizeManager getAuthorizeManager() {
        return this.mAuthManager;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService
    public AuthorizeUIManager getAuthorizeUIManager() {
        return this.mAuthUIManager;
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        try {
            this.mAuthManager.onDestroyed();
            this.mAuthUIManager.onDestroyed();
            this.mAuthEventManager.onDestroyed();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.per.con8.min136", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniAppAuthServiceImpl", "destroy fail:", th);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppAuthServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mAuthManager = new MiniAppAuthManager(context);
        this.mAuthUIManager = new MiniAppAuthUIManager(context);
        this.mAuthEventManager = new MiniAppAuthEventManager(context);
    }
}
